package com.infranova.one.core.security

import org.koin.core.module.Module
import org.koin.dsl.module
import java.io.File
import java.security.SecureRandom
import java.util.Base64
import java.util.Properties
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

private const val IV_BYTES = 12

/**
 * AES-GCM encrypted file. NOTE: the key sits next to the data, so this only protects against
 * casual reading. Before shipping desktop with real tokens, move the key into the OS credential
 * store (Windows DPAPI, macOS Keychain, Linux Secret Service).
 */
private class FileSecureStorage(
    private val dir: File,
) : SecureStorage {
    private val dataFile = File(dir, "secure.properties")
    private val keyFile = File(dir, "secure.key")

    private fun key(): SecretKeySpec {
        if (!keyFile.exists()) {
            dir.mkdirs()
            keyFile.writeBytes(ByteArray(32).also(SecureRandom()::nextBytes))
            keyFile.setReadable(false, false)
            keyFile.setReadable(true, true)
        }
        return SecretKeySpec(keyFile.readBytes(), "AES")
    }

    private fun load() = Properties().apply { if (dataFile.exists()) dataFile.inputStream().use(::load) }

    private fun store(properties: Properties) {
        dir.mkdirs()
        dataFile.outputStream().use { properties.store(it, null) }
    }

    @Synchronized
    private fun read(name: String): String? {
        val stored = load().getProperty(name) ?: return null
        return runCatching {
            val bytes = Base64.getDecoder().decode(stored)
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.DECRYPT_MODE, key(), GCMParameterSpec(128, bytes, 0, IV_BYTES))
            cipher.doFinal(bytes, IV_BYTES, bytes.size - IV_BYTES).decodeToString()
        }.getOrNull()
    }

    @Synchronized
    private fun write(
        name: String,
        value: String?,
    ) {
        val properties = load()
        if (value == null) {
            properties.remove(name)
        } else {
            val cipher = Cipher.getInstance("AES/GCM/NoPadding").apply { init(Cipher.ENCRYPT_MODE, key()) }
            val bytes = cipher.iv + cipher.doFinal(value.encodeToByteArray())
            properties.setProperty(name, Base64.getEncoder().encodeToString(bytes))
        }
        store(properties)
    }

    override suspend fun get(key: String): String? = read(key)

    override suspend fun put(
        key: String,
        value: String,
    ) = write(key, value)

    override suspend fun remove(key: String) = write(key, null)
}

actual val securityModule: Module =
    module {
        single<SecureStorage> { FileSecureStorage(File(System.getProperty("user.home"), ".infranova-one")) }
    }
