package com.professorassistant.app.core.feature.registry

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FeatureRegistryTest {
    @Test
    fun unfinishedFeaturesStartComingSoon() {
        assertTrue(FeatureRegistry.all.isNotEmpty())
        assertTrue(
            FeatureRegistry.all.all {
                if (it.id == "privacy.permission_center") {
                    it.availability == FeatureAvailability.BETA &&
                        it.implementationStatus == ImplementationStatus.IN_PROGRESS &&
                        it.isUsable
                } else {
                    it.availability == FeatureAvailability.COMING_SOON &&
                        it.implementationStatus == ImplementationStatus.NOT_STARTED &&
                        !it.isUsable
                }
            },
        )
    }

    @Test
    fun featureIdsAreUnique() {
        val ids = FeatureRegistry.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun registryCoversAllMandatoryCategories() {
        val categories = FeatureRegistry.all.map { it.category }.toSet()
        assertEquals(FeatureCategory.entries.toSet(), categories)
    }

    @Test
    fun registryLookupUsesUniqueFeatureId() {
        val feature = FeatureRegistry.find("core.text_chat")
        assertEquals("Text Chat", feature?.displayName)
    }

    @Test
    fun noPhaseZeroFeatureIsMarkedAvailable() {
        assertFalse(FeatureRegistry.all.any { it.availability == FeatureAvailability.AVAILABLE })
    }
}
