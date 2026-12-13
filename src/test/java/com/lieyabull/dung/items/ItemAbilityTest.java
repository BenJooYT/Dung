package com.lieyabull.dung.items;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/** Pure tests for the item-ability registry: catalog coverage and per-ability metadata. */
class ItemAbilityTest {

    private static final Set<String> MAGIC_ABILITIES = Set.of(
            "Arcane Bolt", "Chain Lightning", "Fireball", "Life Drain", "Lightning");

    @Test
    void everyWeaponAbilityResolves() {
        for (GiveCatalog.WeaponBase base : GiveCatalog.WEAPONS) {
            assertNotNull(ItemAbility.byId(base.ability()),
                    "weapon " + base.id() + " uses unregistered ability " + base.ability());
        }
    }

    @Test
    void idsAreUnique() {
        Set<String> ids = new HashSet<>();
        for (ItemAbility ability : ItemAbility.values()) {
            assertTrue(ids.add(ability.id()), "duplicate ability id: " + ability.id());
        }
    }

    @Test
    void costsAndCooldownsAreSane() {
        for (ItemAbility ability : ItemAbility.values()) {
            assertTrue(ability.manaCost() >= 0, ability.id());
            assertTrue(ability.cooldownMs() > 0, ability.id());
        }
    }

    @Test
    void magicClassificationMatchesDesign() {
        for (ItemAbility ability : ItemAbility.values()) {
            assertEquals(MAGIC_ABILITIES.contains(ability.id()), ability.magic(),
                    "wrong magic flag for " + ability.id());
        }
    }

    @Test
    void localizationKeysArePresent() {
        for (ItemAbility ability : ItemAbility.values()) {
            assertNotNull(ability.langKey());
            assertNotNull(ability.usageKey());
            assertFalse(ability.langKey().isBlank());
            assertFalse(ability.usageKey().isBlank());
        }
    }

    @Test
    void unknownAbilityResolvesToNull() {
        assertNull(ItemAbility.byId("Nope"));
        assertNull(ItemAbility.byId(null));
    }
}
