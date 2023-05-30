package de.louis.mendinglessnetherite;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.EnchantmentScreenHandler;
import org.spongepowered.asm.mixin.Unique;

import java.util.ArrayList;
import java.util.List;

public class MendinglessNetherite implements ModInitializer {

    static List<Item> netheriteItems = new ArrayList<>();


    @Override
    public void onInitialize() {
        netheriteItems.add(Items.NETHERITE_SWORD);
        netheriteItems.add(Items.NETHERITE_HOE);
        netheriteItems.add(Items.NETHERITE_AXE);
        netheriteItems.add(Items.NETHERITE_PICKAXE);
        netheriteItems.add(Items.NETHERITE_SHOVEL);
        netheriteItems.add(Items.NETHERITE_SCRAP);
        netheriteItems.add(Items.NETHERITE_HELMET);
        netheriteItems.add(Items.NETHERITE_CHESTPLATE);
        netheriteItems.add(Items.NETHERITE_LEGGINGS);
        netheriteItems.add(Items.NETHERITE_BOOTS);
        netheriteItems.add(Items.NETHERITE_INGOT);
        netheriteItems.add(Items.NETHERITE_BLOCK);
        netheriteItems.add(Items.ANCIENT_DEBRIS);
        netheriteItems.add(Items.DIAMOND_SWORD);
        netheriteItems.add(Items.DIAMOND_HOE);
        netheriteItems.add(Items.DIAMOND_AXE);
        netheriteItems.add(Items.DIAMOND_PICKAXE);
        netheriteItems.add(Items.DIAMOND_SHOVEL);
        netheriteItems.add(Items.DIAMOND_HELMET);
        netheriteItems.add(Items.DIAMOND_CHESTPLATE);
        netheriteItems.add(Items.DIAMOND_LEGGINGS);
        netheriteItems.add(Items.DIAMOND_BOOTS);
        netheriteItems.add(Items.GOLDEN_SWORD);
        netheriteItems.add(Items.GOLDEN_HOE);
        netheriteItems.add(Items.GOLDEN_AXE);
        netheriteItems.add(Items.GOLDEN_PICKAXE);
        netheriteItems.add(Items.GOLDEN_SHOVEL);
        netheriteItems.add(Items.GOLDEN_HELMET);
        netheriteItems.add(Items.GOLDEN_CHESTPLATE);
        netheriteItems.add(Items.GOLDEN_LEGGINGS);
        netheriteItems.add(Items.GOLDEN_BOOTS);
        netheriteItems.add(Items.IRON_SWORD);
        netheriteItems.add(Items.IRON_HOE);
        netheriteItems.add(Items.IRON_AXE);
        netheriteItems.add(Items.IRON_PICKAXE);
        netheriteItems.add(Items.IRON_SHOVEL);
        netheriteItems.add(Items.IRON_HELMET);
        netheriteItems.add(Items.IRON_CHESTPLATE);
        netheriteItems.add(Items.IRON_LEGGINGS);
        netheriteItems.add(Items.IRON_BOOTS);
        netheriteItems.add(Items.LEATHER_HELMET);
        netheriteItems.add(Items.LEATHER_CHESTPLATE);
        netheriteItems.add(Items.LEATHER_LEGGINGS);
        netheriteItems.add(Items.LEATHER_BOOTS);
        netheriteItems.add(Items.CHAINMAIL_HELMET);
        netheriteItems.add(Items.CHAINMAIL_CHESTPLATE);
        netheriteItems.add(Items.CHAINMAIL_LEGGINGS);
        netheriteItems.add(Items.CHAINMAIL_BOOTS);
        netheriteItems.add(Items.ELYTRA);
        netheriteItems.add(Items.WOODEN_SWORD);
        netheriteItems.add(Items.WOODEN_HOE);
        netheriteItems.add(Items.WOODEN_AXE);
        netheriteItems.add(Items.WOODEN_PICKAXE);
        netheriteItems.add(Items.WOODEN_SHOVEL);
        netheriteItems.add(Items.STONE_SWORD);
        netheriteItems.add(Items.STONE_HOE);
        netheriteItems.add(Items.STONE_AXE);
        netheriteItems.add(Items.STONE_PICKAXE);
        netheriteItems.add(Items.STONE_SHOVEL);
        netheriteItems.add(Items.BOW);
        netheriteItems.add(Items.CROSSBOW);
        netheriteItems.add(Items.SHIELD);
        netheriteItems.add(Items.TRIDENT);
        netheriteItems.add(Items.FISHING_ROD);
        netheriteItems.add(Items.SHEARS);
        netheriteItems.add(Items.CARROT_ON_A_STICK);
        netheriteItems.add(Items.WARPED_FUNGUS_ON_A_STICK);
        netheriteItems.add(Items.FLINT_AND_STEEL);
        netheriteItems.add(Items.TURTLE_HELMET);
    }

    public static boolean isNetherite(ItemStack stack) {
        return isNetherite(stack.getItem());
    }

    public static boolean isNetherite(Item item) {
        return netheriteItems.contains(item);
    }
}
