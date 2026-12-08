package com.iamkaf.mochila.mixin;

import com.iamkaf.mochila.item.backpack.BackpackUtils;
import net.minecraft.client.Minecraft;
//? if >=26.4 {
/*import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.jspecify.annotations.Nullable;
*///?} else {
import net.minecraft.world.inventory.Slot;
//?}
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin<T extends AbstractContainerMenu> extends Screen implements MenuAccess<T> {
    protected AbstractContainerScreenMixin(Component title) {
        super(title);
    }

    // 26.4 passes the clicked slot's widget instead of the slot.
    //? if >=26.4 {
    /*@Inject(method = "slotClicked(Lnet/minecraft/client/gui/components/inventory/SlotWidget;IILnet/minecraft/world/inventory/ContainerInput;)V", at = @At("HEAD"), cancellable = true)
    protected void mochila$slotClicked(@Nullable SlotWidget slot, int slotId, int mouseButton, ContainerInput type,
            CallbackInfo ci) {
    *///?} else {
    @Inject(method = "slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V", at = @At("HEAD"), cancellable = true)
    protected void mochila$slotClicked(Slot slot, int slotId, int mouseButton, ContainerInput type,
            CallbackInfo ci) {
    //?}
        LocalPlayer player = Minecraft.getInstance().player;
        assert player != null;
        // TODO: this won't work until I have a real registered menu
//        if (player.hasContainerOpen() && player.containerMenu instanceof BackpackMenu) {
        if (player.containerMenu != player.inventoryMenu) {
            boolean illegalBackpackMovementDetected = mochila$checkForBlacklist(mouseButton, type);
            if (illegalBackpackMovementDetected) {
                ci.cancel();
            }
        }
    }

    @Unique
    private boolean mochila$checkForBlacklist(int button, ContainerInput type) {
        if (type.equals(ContainerInput.SWAP)) {
            assert Minecraft.getInstance().player != null;
            if (mochila$swapSourceIsBlacklisted(Minecraft.getInstance().player, button)) {
                return true;
            }
        }
        return false;
    }

    @Unique
    private boolean mochila$swapSourceIsBlacklisted(LocalPlayer player, int button) {
        if (button == 40) {
            return BackpackUtils.isBlacklistedItem(player.getOffhandItem().getItem());
        }
        if (button >= 0 && button < 9) {
            return BackpackUtils.isBlacklistedItem(player.getInventory().getItem(button).getItem());
        }
        return false;
    }
}
