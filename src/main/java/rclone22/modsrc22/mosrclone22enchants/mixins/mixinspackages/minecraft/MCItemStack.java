package rclone22.modsrc22.mosrclone22enchants.mixins.mixinspackages.minecraft;

import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import rclone22.modsrc22.mosrclone22enchants.api.NBTItemUtil;

import java.util.Collections;
import java.util.List;


@Mixin(value = ItemStack.class, remap = false)
public abstract class MCItemStack
{

    @Unique
    ItemStack r22hbmmixin$this = (ItemStack) (Object) this;



    @Inject(method = "isItemStackDamageable", at = @At("HEAD"), cancellable = true, remap = false)
    public void isItemStackDamageable(CallbackInfoReturnable<Boolean> cir) {
        if (NBTItemUtil.getBooleanNbtTagString(r22hbmmixin$this, "Unbreakable")) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isItemDamaged", at = @At("HEAD"), cancellable = true, remap = false)
    public void isItemDamaged(CallbackInfoReturnable<Boolean> cir)
    {
        if (NBTItemUtil.getBooleanNbtTagString(r22hbmmixin$this, "Unbreakable")) {
            cir.setReturnValue(false);
        }
    }



}
