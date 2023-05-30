package fr.juke.mendingless;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.util.ArrayList;
import java.util.List;

public class Mendingless implements ModInitializer {

    static List<Item> mendinglessItems = new ArrayList<>();


    @Override
    public void onInitialize() {
        mendinglessItems.add(Items.NETHERITE_SWORD);
        mendinglessItems.add(Items.NETHERITE_HOE);
        mendinglessItems.add(Items.NETHERITE_AXE);
        mendinglessItems.add(Items.NETHERITE_PICKAXE);
        mendinglessItems.add(Items.NETHERITE_SHOVEL);
        mendinglessItems.add(Items.NETHERITE_SCRAP);
        mendinglessItems.add(Items.NETHERITE_HELMET);
        mendinglessItems.add(Items.NETHERITE_CHESTPLATE);
        mendinglessItems.add(Items.NETHERITE_LEGGINGS);
        mendinglessItems.add(Items.NETHERITE_BOOTS);
        mendinglessItems.add(Items.NETHERITE_INGOT);
        mendinglessItems.add(Items.NETHERITE_BLOCK);
        mendinglessItems.add(Items.ANCIENT_DEBRIS);
        mendinglessItems.add(Items.DIAMOND_SWORD);
        mendinglessItems.add(Items.DIAMOND_HOE);
        mendinglessItems.add(Items.DIAMOND_AXE);
        mendinglessItems.add(Items.DIAMOND_PICKAXE);
        mendinglessItems.add(Items.DIAMOND_SHOVEL);
        mendinglessItems.add(Items.DIAMOND_HELMET);
        mendinglessItems.add(Items.DIAMOND_CHESTPLATE);
        mendinglessItems.add(Items.DIAMOND_LEGGINGS);
        mendinglessItems.add(Items.DIAMOND_BOOTS);
        mendinglessItems.add(Items.GOLDEN_SWORD);
        mendinglessItems.add(Items.GOLDEN_HOE);
        mendinglessItems.add(Items.GOLDEN_AXE);
        mendinglessItems.add(Items.GOLDEN_PICKAXE);
        mendinglessItems.add(Items.GOLDEN_SHOVEL);
        mendinglessItems.add(Items.GOLDEN_HELMET);
        mendinglessItems.add(Items.GOLDEN_CHESTPLATE);
        mendinglessItems.add(Items.GOLDEN_LEGGINGS);
        mendinglessItems.add(Items.GOLDEN_BOOTS);
        mendinglessItems.add(Items.IRON_SWORD);
        mendinglessItems.add(Items.IRON_HOE);
        mendinglessItems.add(Items.IRON_AXE);
        mendinglessItems.add(Items.IRON_PICKAXE);
        mendinglessItems.add(Items.IRON_SHOVEL);
        mendinglessItems.add(Items.IRON_HELMET);
        mendinglessItems.add(Items.IRON_CHESTPLATE);
        mendinglessItems.add(Items.IRON_LEGGINGS);
        mendinglessItems.add(Items.IRON_BOOTS);
        mendinglessItems.add(Items.LEATHER_HELMET);
        mendinglessItems.add(Items.LEATHER_CHESTPLATE);
        mendinglessItems.add(Items.LEATHER_LEGGINGS);
        mendinglessItems.add(Items.LEATHER_BOOTS);
        mendinglessItems.add(Items.CHAINMAIL_HELMET);
        mendinglessItems.add(Items.CHAINMAIL_CHESTPLATE);
        mendinglessItems.add(Items.CHAINMAIL_LEGGINGS);
        mendinglessItems.add(Items.CHAINMAIL_BOOTS);
        mendinglessItems.add(Items.ELYTRA);
        mendinglessItems.add(Items.WOODEN_SWORD);
        mendinglessItems.add(Items.WOODEN_HOE);
        mendinglessItems.add(Items.WOODEN_AXE);
        mendinglessItems.add(Items.WOODEN_PICKAXE);
        mendinglessItems.add(Items.WOODEN_SHOVEL);
        mendinglessItems.add(Items.STONE_SWORD);
        mendinglessItems.add(Items.STONE_HOE);
        mendinglessItems.add(Items.STONE_AXE);
        mendinglessItems.add(Items.STONE_PICKAXE);
        mendinglessItems.add(Items.STONE_SHOVEL);
        mendinglessItems.add(Items.BOW);
        mendinglessItems.add(Items.CROSSBOW);
        mendinglessItems.add(Items.SHIELD);
        mendinglessItems.add(Items.TRIDENT);
        mendinglessItems.add(Items.FISHING_ROD);
        mendinglessItems.add(Items.SHEARS);
        mendinglessItems.add(Items.CARROT_ON_A_STICK);
        mendinglessItems.add(Items.WARPED_FUNGUS_ON_A_STICK);
        mendinglessItems.add(Items.FLINT_AND_STEEL);
        mendinglessItems.add(Items.TURTLE_HELMET);
    }

    public static boolean isMendingless(ItemStack stack) {
        return isMendingless(stack.getItem());
    }

    public static boolean isMendingless(Item item) {
        return mendinglessItems.contains(item);
    }
}
