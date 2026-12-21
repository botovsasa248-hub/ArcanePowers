package com.arcanepowers.spell;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.CompoundNBT;

public class SpellCooldowns {

    private static final String DATA_KEY = "ArcanePowers";
    private static final String COOLDOWN_KEY = "Cooldowns";

    // Проверяем, можно ли использовать заклинание
    public static boolean canUse(
        PlayerEntity player,
        SpellType spell
    ) {
        return SpellProgress.isUnlocked(player, spell)
            && getRemainingTicks(player, spell) <= 0;
    }

    // Запускаем перезарядку
    public static void startCooldown(
        PlayerEntity player,
        SpellType spell
    ) {
        CompoundNBT root = player.getPersistentData();

        CompoundNBT data = root.getCompound(DATA_KEY);
        CompoundNBT cooldowns = data.getCompound(COOLDOWN_KEY);

        long endTime = player.world.getGameTime()
            + spell.getCooldown();

        cooldowns.putLong(spell.name(), endTime);

        data.put(COOLDOWN_KEY, cooldowns);
        root.put(DATA_KEY, data);
    }

    // Получаем оставшееся время перезарядки
    public static int getRemainingTicks(
        PlayerEntity player,
        SpellType spell
    ) {
        CompoundNBT data = player.getPersistentData()
            .getCompound(DATA_KEY);

        CompoundNBT cooldowns = data.getCompound(COOLDOWN_KEY);

        long endTime = cooldowns.getLong(spell.name());
        long currentTime = player.world.getGameTime();

        return (int) Math.max(0, endTime - currentTime);
    }

    // Получаем оставшееся время в секундах
    public static int getRemainingSeconds(
        PlayerEntity player,
        SpellType spell
    ) {
        int ticks = getRemainingTicks(player, spell);

        return (ticks + 19) / 20;
    }
}
