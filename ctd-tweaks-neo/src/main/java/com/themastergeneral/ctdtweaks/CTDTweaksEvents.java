package com.themastergeneral.ctdtweaks;

import com.themastergeneral.ctdcore.helpers.CTDConstants;
import com.themastergeneral.ctdcore.helpers.EntityHelper;
import com.themastergeneral.ctdcore.helpers.ModUtils;
import com.themastergeneral.ctdtweaks.registries.ItemRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;
import org.apache.http.util.EntityUtils;

public class CTDTweaksEvents {
    @SubscribeEvent
    public static void onUseItemOnBlock(UseItemOnBlockEvent event) {

        if (event.getUsePhase() != UseItemOnBlockEvent.UsePhase.ITEM_BEFORE_BLOCK) return;

        UseOnContext context = event.getUseOnContext();
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();

        if (player == null) return;

        BlockState state = level.getBlockState(pos);
        if (stack.is(Items.GOLD_INGOT) && state.is(Blocks.BOOKSHELF)) {
            if (!level.isClientSide) {
                if (!player.getCooldowns().isOnCooldown(stack.getItem())) {
                    if (player.experienceLevel < 1) {
                        player.displayClientMessage(
                                ModUtils.displayTranslation("ctdtweaks.enchantedgold.no_xp"), true
                        );
                        return;
                    }
                    player.giveExperienceLevels(-1);
                    stack.shrink(1);
                    player.getInventory().add(
                            new ItemStack(ItemRegistry.enchanted_gold_ingot.get())
                    );
                    player.getCooldowns().addCooldown(stack.getItem(), 100);
                }
            }
            event.cancelWithResult(ItemInteractionResult.SUCCESS);
        }
    }

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (EntityHelper.isMasterGeneral(player)) {
            player.sendSystemMessage(ModUtils.displayString("Greetings and welcome, master..."));
        }
        if (player.getStringUUID().equals(CTDConstants.sunnyUUID)) {
            player.sendSystemMessage(ModUtils.displayString("REEEEEEEEEEEEEEEEEEEEEEEEEEEEEEE ITS SUNNI BOI " +
                    "REEEEEEEEE. WHEN MC? WHEN PZ? WYA WYD WYW WYA WYA WANNA PLAY?"));
        }
    }
}
