package com.infranova.one.shared

import com.infranova.one.core.navigation.ProfileRoute
import com.infranova.one.core.navigation.SettingsRoute
import com.infranova.one.shared.navigation.DeepLinks
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DeepLinksTest {
    @Test
    fun resolvesKnownLinks() {
        assertEquals(SettingsRoute, DeepLinks.resolve("infranovaone://settings"))
        assertEquals(ProfileRoute("42"), DeepLinks.resolve("infranovaone://profile/42"))
    }

    @Test
    fun rejectsUnknownOrMalformedLinks() {
        assertNull(DeepLinks.resolve("https://example.com/settings"))
        assertNull(DeepLinks.resolve("infranovaone://profile/../secret"))
        assertNull(DeepLinks.resolve("infranovaone://unknown"))
    }
}
