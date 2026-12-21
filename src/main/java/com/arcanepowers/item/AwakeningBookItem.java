package com.arcanepowers.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;

public class AwakeningBookItem extends Item {

    public AwakeningBookItem(Properties properties) {
        super(properties);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(
        World world,
        PlayerEntity player,
        Hand hand
    ) {
        ItemStack stack = player.getHeldItem(hand);

        if (world.isRemote) {
            DistExecutor.safeRunWhenOn(
                Dist.CLIENT,
                () -> com.arcanepowers.client.ClientBookOpener::open
            );
        }

        return ActionResult.resultSuccess(stack);
    }
}
