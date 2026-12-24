package com.themastergeneral.ctdtweaks;

import com.themastergeneral.ctdcore.helpers.ModUtils;
import com.themastergeneral.ctdtweaks.items.ItemConstants;
import com.themastergeneral.ctdtweaks.registries.ItemRegistry;import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.themastergeneral.ctdtweaks.CTDTweaks.MODID;

public class CTDTweaksTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CTDTWEAKS_TAB = CREATIVE_MODE_TABS.register("ctdtweaks_tab", () -> CreativeModeTab.builder()
            .icon(() -> ItemConstants.enchanted_gold_ingot.getDefaultInstance())
            .title(ModUtils.displayTranslation("itemgroup.ctdtweaks.tab"))
            .displayItems((parameters, ev) -> {

                ev.accept(ItemConstants.combat_core);
                ev.accept(ItemConstants.bit_shearer);
                ev.accept(ItemConstants.enchanted_gold_wrench);

                ev.accept(ItemConstants.pocket_cobble_generator);
                ev.accept(ItemConstants.smite_tool);
                ev.accept(ItemConstants.repair_charm);
                ev.accept(ItemConstants.juicer);

                ev.accept(ItemConstants.enchanted_gold_ingot);
                ev.accept(ItemConstants.enchanted_gold_nugget);
                ev.accept(ItemConstants.coal_wither);
                ev.accept(ItemConstants.nugget_charcoal);
                ev.accept(ItemConstants.nugget_coal);

                ev.accept(ItemConstants.steamed_carrot);
                ev.accept(ItemConstants.roasted_beetroot);
                ev.accept(ItemConstants.toasted_bread);
                ev.accept(ItemConstants.player_bit);
                ev.accept(ItemConstants.villager_bit);

                ev.accept(ItemConstants.apple_juice);
                ev.accept(ItemConstants.carrot_juice);
                ev.accept(ItemConstants.purpur_drink);
                ev.accept(ItemConstants.melon_juice);
                ev.accept(ItemConstants.beetroot_juice);
                ev.accept(ItemConstants.sweetberry_juice);
                ev.accept(ItemConstants.glowberry_juice);

                ev.accept(ItemConstants.dough_ball);
                ev.accept(ItemRegistry.raw_player_bit.get());
                ev.accept(ItemRegistry.raw_villager_bit.get());

            }).build());
}
