package com.lieyabull.dung.items;

/**
 * Pure registry for weapon abilities: mana cost, cooldown, magic classification and the
 * localization keys for the chat shout and the lore usage line. Keeping these in one place
 * stops the cost table, the magic switch, the lore usage switch and the HUD label switch from
 * drifting when a new weapon base is added.
 *
 * <p>The {@code id} strings are verbatim the values stored in an item's {@code dung.ability}
 * tag, so existing gear keeps resolving.</p>
 */
public enum ItemAbility {
    RUSH("Rush", 5, 1000, false, "ability.rush", "gear.use.rush"),
    SLASH("Slash", 12, 2500, false, "ability.slash", "gear.use.slash"),
    CLEAVE("Cleave", 15, 3000, false, "ability.cleave", "gear.use.cleave"),
    SMASH("Smash", 18, 3500, false, "ability.smash", "gear.use.smash"),
    BLADE_STORM("Blade Storm", 25, 4500, false, "ability.bladeStorm", "gear.use.bladeStorm"),
    ARCANE_BOLT("Arcane Bolt", 20, 3500, true, "ability.arcaneBolt", "gear.use.arcaneBolt"),
    RAVAGE("Ravage", 40, 8000, false, "ability.ravage", "gear.use.ravage"),
    CHAIN_LIGHTNING("Chain Lightning", 35, 5000, true, "ability.chainLightning", "gear.use.chainLightning"),
    FIREBALL("Fireball", 25, 3000, true, "ability.fireball", "gear.use.fireball"),
    LIFE_DRAIN("Life Drain", 20, 3000, true, "ability.lifeDrain", "gear.use.lifeDrain"),
    LIGHTNING("Lightning", 30, 6000, true, "ability.lightning", "gear.use.lightning"),

    RAIL_THROW("Rail Throw", 30, 6000, false, "ability.railThrow", "gear.use.railThrow"),
    EXECUTE("Execute", 30, 6000, false, "ability.execute", "gear.use.execute"),
    PIERCING_SHOT("Piercing Shot", 24, 3500, false, "ability.piercingShot", "gear.use.piercingShot"),
    RALLY("Rally", 30, 8000, false, "ability.rally", "gear.use.rally"),
    GLACIAL_SLAM("Glacial Slam", 26, 4000, false, "ability.glacialSlam", "gear.use.glacialSlam");

    public static final String DEFAULT_USAGE_KEY = "gear.use.default";

    private final String id;
    private final int manaCost;
    private final long cooldownMs;
    private final boolean magic;
    private final String langKey;
    private final String usageKey;

    ItemAbility(String id, int manaCost, long cooldownMs, boolean magic,
                String langKey, String usageKey) {
        this.id = id;
        this.manaCost = manaCost;
        this.cooldownMs = cooldownMs;
        this.magic = magic;
        this.langKey = langKey;
        this.usageKey = usageKey;
    }

    public String id() {
        return id;
    }

    public int manaCost() {
        return manaCost;
    }

    public long cooldownMs() {
        return cooldownMs;
    }

    /** True when the ability scales with magic damage instead of melee damage. */
    public boolean magic() {
        return magic;
    }

    /** Localization key for the chat shout / HUD cooldown label. */
    public String langKey() {
        return langKey;
    }

    /** Localization key for the lore usage line. */
    public String usageKey() {
        return usageKey;
    }

    /** Resolve an item's ability id, or null when it is not a registered item ability. */
    public static ItemAbility byId(String id) {
        if (id == null) return null;
        for (ItemAbility a : values()) {
            if (a.id.equals(id)) return a;
        }
        return null;
    }
}
