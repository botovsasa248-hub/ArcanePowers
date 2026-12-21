package com.arcanepowers.events;

import com.arcanepowers.spell.SpellProgress;
import com.arcanepowers.spell.SpellType;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.text.StringTextComponent;

import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.UUID;

@Mod.EventBusSubscriber(modid = "arcane_powers")
public class SpellUnlockEvents {

    @SubscribeEvent
    public static void onPlayerFall(LivingFallEvent event) {

        if (!(event.getEntityLiving() instanceof PlayerEntity)) {
            return;
        }

        PlayerEntity player = (PlayerEntity) event.getEntityLiving();

        if (player.world.isRemote) {
            return;
        }

        if (event.getDistance() >= 8.0F) {

            boolean unlocked = SpellProgress.unlock(
                player,
                SpellType.FLIGHT
            );

            if (unlocked) {

                event.setDamageMultiplier(0.0F);

                player.sendMessage(
                    new StringTextComponent(
                        "§b✦ ПРОБУЖДЕНИЕ! §fТы получил заклинание ПОЛЁТ!"
                    ),
                    UUID.randomUUID()
                );
            }
        }
    }
}
