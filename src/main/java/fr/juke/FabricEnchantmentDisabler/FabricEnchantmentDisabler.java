package fr.juke.FabricEnchantmentDisabler;

import net.fabricmc.api.ModInitializer;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.registry.Registry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FabricEnchantmentDisabler implements ModInitializer {
    public static final Logger LOGGER = LogManager.getLogger(FabricEnchantmentDisabler.class);
    public static List<Enchantment> disabledEnchantments = new ArrayList<>();
    public static List<Item> applyToItems = new ArrayList<>();

    public static boolean hasDisabledEnchantments(ItemStack stack) {
        return hasDisabledEnchantments(stack.getItem());
    }

    public static boolean hasDisabledEnchantments(Item item) {
        return applyToItems.contains(item);
    }

    @Override
    public void onInitialize() {

        try {
            Config.INSTANCE.load();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // log the enchantment ids if debugAllAvailableEnchantments is true
        if (Config.INSTANCE.debugAllAvailableEnchantments) {
            Registry.ENCHANTMENT.getIndexedEntries().forEach(
                    (entry) -> {
                        var entryValue = entry.value();
                        var rawId = Registry.ENCHANTMENT.getRawId(entryValue);
                        LOGGER.info("Enchantment: " + entryValue.getTranslationKey() + " (id: " + rawId + ")");
                    }
            );
        }

        // log the item ids if debugAllAvailableItems is true
        if (Config.INSTANCE.debugAllAvailableItems) {
            Registry.ITEM.getIndexedEntries().forEach(
                    (entry) -> {
                        var entryValue = entry.value();
                        var rawId = Registry.ITEM.getRawId(entryValue);
                        LOGGER.info("Item: " + entryValue.getTranslationKey() + " (id: " + rawId + ")");
                    }
            );
        }

        // match and add the disabled enchantments to the list
        Config.INSTANCE.disabledEnchantments.forEach(
                (name) -> {
                    Registry.ENCHANTMENT.getIndexedEntries().forEach(
                            (entry) -> {
                                var entryValue = entry.value();
                                if (Objects.equals(name, entryValue.getTranslationKey())) {
                                    disabledEnchantments.add(entryValue);
                                    LOGGER.info("Disabled Enchantment: " + entryValue.getTranslationKey());
                                }
                            }
                    );
                }
        );

        // iterate over the disabled items and add them to the list
        Config.INSTANCE.disableOnItems.forEach(
                (itemName) -> {
                    Registry.ITEM.getIndexedEntries().forEach(
                            (entry) -> {
                                var entryValue = entry.value();
                                if (Objects.equals(itemName, entryValue.getTranslationKey())) {
                                    applyToItems.add(entryValue);
                                    LOGGER.info("Disabled on Item: " + entryValue.getTranslationKey());
                                }
                            }
                    );
                }
        );
    }
}
