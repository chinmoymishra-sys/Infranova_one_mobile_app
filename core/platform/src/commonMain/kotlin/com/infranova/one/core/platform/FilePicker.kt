package com.infranova.one.core.platform

class PickedFile(
    val name: String,
    val bytes: ByteArray,
)

/** Stub. Implement per platform when a feature needs file access. */
interface FilePicker {
    suspend fun pick(mimeTypes: List<String>): PickedFile?
}

class UnavailableFilePicker : FilePicker {
    override suspend fun pick(mimeTypes: List<String>): PickedFile? = null
}
