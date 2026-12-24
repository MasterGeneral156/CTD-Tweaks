package com.themastergeneral.ctdtweaks.registries;

import com.themastergeneral.ctdtweaks.items.ItemConstants;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.themastergeneral.ctdtweaks.CTDTweaks.MODID;

public class ItemRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    /** Food Items */
    public static final Supplier<Item> steamed_carrot = ITEMS.register("steamed_carrot", () -> ItemConstants.steamed_carrot);
    public static final Supplier<Item> roasted_beetroot = ITEMS.register("roasted_beetroot", () -> ItemConstants.roasted_beetroot);
    public static final Supplier<Item> dough_ball = ITEMS.register("dough_ball", () -> ItemConstants.dough_ball);
    public static final Supplier<Item> toasted_bread = ITEMS.register("toasted_bread", () -> ItemConstants.toasted_bread);


    /** Drinks / Juices */
    public static final Supplier<Item> apple_juice = ITEMS.register("apple_juice", () -> ItemConstants.apple_juice);
    public static final Supplier<Item> carrot_juice = ITEMS.register("carrot_juice", () -> ItemConstants.carrot_juice);
    public static final Supplier<Item> purpur_drink = ITEMS.register("purpur_drink", () -> ItemConstants.purpur_drink);
    public static final Supplier<Item> sweetberry_juice = ITEMS.register("sweetberry_juice", () -> ItemConstants.sweetberry_juice);
    public static final Supplier<Item> glowberry_juice = ITEMS.register("glowberry_juice", () -> ItemConstants.glowberry_juice);
    public static final Supplier<Item> beetroot_juice = ITEMS.register("beetroot_juice", () -> ItemConstants.beetroot_juice);
    public static final Supplier<Item> melon_juice = ITEMS.register("melon_juice", () -> ItemConstants.melon_juice);

    /** Bits */
    public static final Supplier<Item> player_bit = ITEMS.register("player_bit", () -> ItemConstants.player_bit);
    public static final Supplier<Item> villager_bit = ITEMS.register("villager_bit", () -> ItemConstants.villager_bit);

    /** Raw Bits */
    public static final Supplier<Item> raw_player_bit = ITEMS.register("raw_player_bit", () -> ItemConstants.raw_player_bit);
    public static final Supplier<Item> raw_villager_bit = ITEMS.register("raw_villager_bit", () -> ItemConstants.raw_villager_bit);


    /** Fuel Items */
    public static final Supplier<Item> nugget_charcoal = ITEMS.register("nugget_charcoal", () -> ItemConstants.nugget_charcoal);
    public static final Supplier<Item> nugget_coal = ITEMS.register("nugget_coal", () -> ItemConstants.nugget_coal);
    public static final Supplier<Item> coal_wither = ITEMS.register("coal_wither", () -> ItemConstants.coal_wither);

    /** Misc materials & ingredients */
    public static final Supplier<Item> enchanted_gold_ingot = ITEMS.register("enchanted_gold_ingot", () -> ItemConstants.enchanted_gold_ingot);
    public static final Supplier<Item> enchanted_gold_nugget = ITEMS.register("enchanted_gold_nugget", () -> ItemConstants.enchanted_gold_nugget);
    public static final Supplier<Item> combat_core = ITEMS.register("combat_core", () -> ItemConstants.combat_core);

    /** Tools / Weapons */
    public static final Supplier<Item> smite_tool = ITEMS.register("smite_tool", () -> ItemConstants.smite_tool);
    public static final Supplier<Item> bit_shearer = ITEMS.register("bit_shearer", () -> ItemConstants.bit_shearer);
    public static final Supplier<Item> juicer = ITEMS.register("juicer", () -> ItemConstants.juicer);
    public static final Supplier<Item> enchanted_gold_wrench = ITEMS.register("enchanted_gold_wrench", () -> ItemConstants.enchanted_gold_wrench);


    /** Curios Items */
    //Artifacts
    public static final Supplier<Item> pocket_cobble_generator = ITEMS.register("pocket_cobble_generator", () -> ItemConstants.pocket_cobble_generator);
    public static final Supplier<Item> repair_charm = ITEMS.register("repair_charm", () -> ItemConstants.repair_charm);
}
