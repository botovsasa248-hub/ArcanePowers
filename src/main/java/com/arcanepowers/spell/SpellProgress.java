package com.arcanepowers.spell;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.CompoundNBT;

public class SpellProgress {

    private static final String DATA_KEY = "ArcanePowers";

    // Проверяем, открыто ли заклинание
    public static boolean isUnlocked(
        PlayerEntity player,
        SpellType spell
    ) {
        CompoundNBT data = player.getPersistentData()
            .getCompound(DATA_KEY);

        return data.getBoolean(spell.name());
    }

    // Открываем заклинание
    public static boolean unlock(
        PlayerEntity player,
        SpellType spell
    ) {
        if (isUnlocked(player, spell)) {
            return false;
        }

        CompoundNBT root = player.getPersistentData();
        CompoundNBT data = root.getCompound(DATA_KEY);

        data.putBoolean(spell.name(), true);

        root.put(DATA_KEY, data);

        return true;
    }

    // Считаем количество открытых заклинаний
    public static int getUnlockedCount(PlayerEntity player) {
        int count = 0;

        for (SpellType spell : SpellType.values()) {
            if (isUnlocked(player, spell)) {
                count++;
            }
        }

        return count;
    }
}
