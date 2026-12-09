package com.infranova.one.core.common.validation

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ValidatorsTest {
    private val validators = Validators()

    @Test
    fun emailValidation() {
        assertTrue(validators.isEmail("user@example.com"))
        assertFalse(validators.isEmail("user@"))
        assertFalse(validators.isEmail("userexample.com"))
    }

    @Test
    fun passwordValidation() {
        assertTrue(validators.isStrongPassword("passw0rd1"))
        assertFalse(validators.isStrongPassword("short1"))
        assertFalse(validators.isStrongPassword("onlyletters"))
    }

    @Test
    fun phoneValidation() {
        assertTrue(validators.isPhone("+91 98765 43210"))
        assertFalse(validators.isPhone("12ab"))
    }
}
