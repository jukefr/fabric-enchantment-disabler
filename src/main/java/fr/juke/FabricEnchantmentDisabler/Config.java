package fr.juke.FabricEnchantmentDisabler;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.*;
import java.util.List;

public class Config {
    public static Config INSTANCE = new Config();
    public int configVersion = 1;
    public boolean debugAllAvailableEnchantments = false;
    public boolean debugAllAvailableItems = false;
    public List<String> disabledEnchantments = List.of(
            "enchantment.minecraft.mending",
            "enchantment.minecraft.unbreaking",
            "enchantment.minecraft.efficiency"
    );
    public List<String> disableOnItems = List.of(
            "item.minecraft.netherite_sword",
            "item.minecraft.netherite_pickaxe",
            "item.minecraft.netherite_axe",
            "item.minecraft.netherite_shovel",
            "item.minecraft.netherite_hoe",
            "item.minecraft.netherite_helmet",
            "item.minecraft.netherite_chestplate",
            "item.minecraft.netherite_leggings",
            "item.minecraft.netherite_boots",

            "item.minecraft.diamond_sword",
            "item.minecraft.diamond_pickaxe",
            "item.minecraft.diamond_axe",
            "item.minecraft.diamond_shovel",
            "item.minecraft.diamond_hoe",
            "item.minecraft.diamond_helmet",
            "item.minecraft.diamond_chestplate",
            "item.minecraft.diamond_leggings",
            "item.minecraft.diamond_boots",

            "item.minecraft.golden_sword",
            "item.minecraft.golden_pickaxe",
            "item.minecraft.golden_axe",
            "item.minecraft.golden_shovel",
            "item.minecraft.golden_hoe",
            "item.minecraft.golden_helmet",
            "item.minecraft.golden_chestplate",
            "item.minecraft.golden_leggings",
            "item.minecraft.golden_boots",

            "item.minecraft.iron_sword",
            "item.minecraft.iron_pickaxe",
            "item.minecraft.iron_axe",
            "item.minecraft.iron_shovel",
            "item.minecraft.iron_hoe",
            "item.minecraft.iron_helmet",
            "item.minecraft.iron_chestplate",
            "item.minecraft.iron_leggings",
            "item.minecraft.iron_boots",

            "item.minecraft.leather_helmet",
            "item.minecraft.leather_chestplate",
            "item.minecraft.leather_leggings",
            "item.minecraft.leather_boots",

            "item.minecraft.chainmail_helmet",
            "item.minecraft.chainmail_chestplate",
            "item.minecraft.chainmail_leggings",
            "item.minecraft.chainmail_boots",

            "item.minecraft.stone_sword",
            "item.minecraft.stone_pickaxe",
            "item.minecraft.stone_axe",
            "item.minecraft.stone_shovel",
            "item.minecraft.stone_hoe",

            "item.minecraft.wooden_sword",
            "item.minecraft.wooden_pickaxe",
            "item.minecraft.wooden_axe",
            "item.minecraft.wooden_shovel",
            "item.minecraft.wooden_hoe",

            "item.minecraft.turtle_helmet",
            "item.minecraft.elytra",
            "item.minecraft.shield",
            "item.minecraft.bow",
            "item.minecraft.crossbow",
            "item.minecraft.trident",
            "item.minecraft.fishing_rod",
            "item.minecraft.shears",
            "item.minecraft.carrot_on_a_stick",
            "item.minecraft.warped_fungus_on_a_stick",
            "item.minecraft.flint_and_steel"
    );

    public void save() throws IOException {
        Gson gson = new GsonBuilder().setLenient().setPrettyPrinting().create();
        File config = new File(FabricLoader.getInstance().getConfigDir().toString(), "fabric-enchantment-disabler.jsonc");
        try (FileWriter file = new FileWriter(config)) {
            file.write("// Fabric Enchant Disabler Config\n\n");
            file.write("// To see all enchantment, set debugAllAvailableEnchantments to true and check the server console on start\n");
            file.write("// To see all items, set debugAllAvailableItems to true and check the server console on start (theres alot)\n");
            file.write("// This is a JSONC file, which means you can use comments (like the one you are reading)\n\n");
            file.write(gson.toJson(this));
        }
    }

    public void load() throws IOException {
        File config1 = new File(FabricLoader.getInstance().getConfigDir().toString(), "fabric-enchantment-disabler.jsonc");
        if (!config1.exists()) {
            this.save();
            return;
        }
        if (config1.isDirectory()) {
            if (config1.delete()) {
                this.save();
                return;
            }
        }
        try (FileReader reader = new FileReader(config1)) {
            Gson gson = new GsonBuilder().setLenient().setPrettyPrinting().create();
            Config config = gson.fromJson(reader, Config.class);

            // set properties
            this.debugAllAvailableEnchantments = config.debugAllAvailableEnchantments;
            this.debugAllAvailableItems = config.debugAllAvailableItems;
            this.disabledEnchantments = config.disabledEnchantments;
            this.disableOnItems = config.disableOnItems;

            // overwrite on version change (TODO: maybe don't lol)
            if (config.configVersion != this.configVersion) {
                this.save();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
