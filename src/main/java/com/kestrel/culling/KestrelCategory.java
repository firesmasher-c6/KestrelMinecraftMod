package com.kestrel.culling;

import com.kestrel.config.KestrelConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;

public enum KestrelCategory {
    PLAYER("Players"),
    HOSTILE("Hostile Mobs"),
    PASSIVE("Passive Mobs"),
    ITEM("Dropped Items"),
    XP("XP Orbs"),
    PROJECTILE("Projectiles"),
    DECOR("Armor Stands & Frames"),
    MISC("Other Entities");

    public final String label;

    KestrelCategory(String label) {
        this.label = label;
    }

    public static KestrelCategory of(Entity e) {
        if (e instanceof Player) return PLAYER;
        if (e instanceof ItemEntity) return ITEM;
        if (e instanceof ExperienceOrb) return XP;
        if (e instanceof Projectile) return PROJECTILE;
        if (e instanceof ArmorStand || e instanceof HangingEntity) return DECOR;
        if (e instanceof LivingEntity) {
            return e.getType().getCategory() == MobCategory.MONSTER ? HOSTILE : PASSIVE;
        }
        return MISC;
    }

    public KestrelConfig.Cat cfg(KestrelConfig c) {
        return switch (this) {
            case PLAYER -> c.players;
            case HOSTILE -> c.hostiles;
            case PASSIVE -> c.passives;
            case ITEM -> c.items;
            case XP -> c.xpOrbs;
            case PROJECTILE -> c.projectiles;
            case DECOR -> c.decor;
            case MISC -> c.misc;
        };
    }
}
