package fr.juke.FabricEnchantmentDisabler.mixin;

import fr.juke.FabricEnchantmentDisabler.FabricEnchantmentDisabler;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.ForgingScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.ScreenHandlerType;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.Map;

@Debug(export = true)
@Mixin(AnvilScreenHandler.class)
public abstract class AnvilScreenHandlerMixin extends ForgingScreenHandler {
    public AnvilScreenHandlerMixin(@Nullable ScreenHandlerType<?> type, int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) {
        super(type, syncId, playerInventory, context);
    }

    @ModifyArg(
            method = "updateResult",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/enchantment/EnchantmentHelper;set(Ljava/util/Map;Lnet/minecraft/item/ItemStack;)V"),
            index = 0
    )
    public Map ona(Map value) {
        if (FabricEnchantmentDisabler.hasDisabledEnchantments(this.input.getStack(0)) || FabricEnchantmentDisabler.hasDisabledEnchantments(this.input.getStack(1))) {
            FabricEnchantmentDisabler.disabledEnchantments.forEach(
                    value::remove
            );
        }
        return value;
    }
}
