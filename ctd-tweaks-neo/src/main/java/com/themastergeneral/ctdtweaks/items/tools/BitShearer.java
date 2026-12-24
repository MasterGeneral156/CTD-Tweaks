package com.themastergeneral.ctdtweaks.items.tools;

import com.themastergeneral.ctdcore.item.CTDDurabilityItem;
import com.themastergeneral.ctdtweaks.items.ItemConstants;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.Villager;import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class BitShearer extends CTDDurabilityItem {
    public BitShearer(int durability) {
        super(new Properties().setNoRepair().stacksTo(1), durability);
    }

    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker instanceof Player pAttacker)
        {
            if (!pAttacker.getCooldowns().isOnCooldown(this.asItem())) {
                if (target instanceof Player) {
                    pAttacker.addItem(new ItemStack(ItemConstants.raw_player_bit));
                    stack.setDamageValue(stack.getDamageValue() + 1);
                    pAttacker.getCooldowns().addCooldown(this.asItem(), 100);
                }

                if (target instanceof Villager) {
                    pAttacker.addItem(new ItemStack(ItemConstants.raw_villager_bit));
                    stack.setDamageValue(stack.getDamageValue() + 1);
                    pAttacker.getCooldowns().addCooldown(this.asItem(), 100);
                }
            }

        }
        return true;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
