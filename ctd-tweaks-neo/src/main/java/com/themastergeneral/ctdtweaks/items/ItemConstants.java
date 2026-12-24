package com.themastergeneral.ctdtweaks.items;

import com.themastergeneral.ctdcore.item.CTDDurabilityItem;
import com.themastergeneral.ctdtweaks.items.curios.artifacts.CobbleGenItem;
import com.themastergeneral.ctdcore.item.CTDConsumableItem;
import com.themastergeneral.ctdcore.item.CTDFuelItem;
import com.themastergeneral.ctdtweaks.items.curios.artifacts.RepairCharmItem;
import com.themastergeneral.ctdtweaks.items.tools.BitShearer;
import com.themastergeneral.ctdtweaks.items.tools.SmiteTool;
import net.minecraft.world.item.Item;

public class ItemConstants {

    /** Food Items */
    public static CTDConsumableItem steamed_carrot = new CTDConsumableItem(4, 0.7F);
    public static CTDConsumableItem roasted_beetroot = new CTDConsumableItem(3, 0.65F);
    public static CTDConsumableItem dough_ball = new CTDConsumableItem(2, 0.2F);
    public static CTDConsumableItem toasted_bread = new CTDConsumableItem(5, 0.7F);

    /** Juices & Drinks */
    public static CTDConsumableItem apple_juice = new CTDConsumableItem(4, 0.8F);
    public static CTDConsumableItem carrot_juice = new CTDConsumableItem(3, 1F);
    public static CTDConsumableItem purpur_drink = new CTDConsumableItem(4, 0.6F);
    public static CTDConsumableItem sweetberry_juice = new CTDConsumableItem(2, 0.4F);
    public static CTDConsumableItem glowberry_juice = new CTDConsumableItem(3, 0.8F);
    public static CTDConsumableItem melon_juice = new CTDConsumableItem(3, 0.6F);
    public static CTDConsumableItem beetroot_juice = new CTDConsumableItem(3, 0.8F);

    /** Food Bits */
    public static CTDConsumableItem player_bit = new CTDConsumableItem(4, 0.2F);
    public static CTDConsumableItem villager_bit = new CTDConsumableItem(2, 0.05F);

    /** Raw Food Bits */
    public static CTDConsumableItem raw_player_bit = new CTDConsumableItem(1, 0.05F);
    public static CTDConsumableItem raw_villager_bit = new CTDConsumableItem(1, 0.05F);

    /** Fuel Items */
    public static CTDFuelItem nugget_coal = new CTDFuelItem(200);
    public static CTDFuelItem nugget_charcoal = new CTDFuelItem(200);
    public static CTDFuelItem coal_wither = new CTDFuelItem(60000);

    /** Misc materials & ingredients */
    public static GlowingItem enchanted_gold_ingot = new GlowingItem();
    public static GlowingItem enchanted_gold_nugget = new GlowingItem();
    public static CTDDurabilityItem combat_core = new CTDDurabilityItem(new Item.Properties(), 1024);
    public static CTDDurabilityItem juicer = new CTDDurabilityItem(new Item.Properties(), 196);

    /** Tools / Weapons */
    public static SmiteTool smite_tool = new SmiteTool(196);
    public static BitShearer bit_shearer = new BitShearer(384);
    public static CTDDurabilityItem enchanted_gold_wrench = new CTDDurabilityItem(new Item.Properties(), 384);


    /** Curios Items */
    //Artifacts
    public static CobbleGenItem pocket_cobble_generator = new CobbleGenItem();
    public static RepairCharmItem repair_charm = new RepairCharmItem();
}
