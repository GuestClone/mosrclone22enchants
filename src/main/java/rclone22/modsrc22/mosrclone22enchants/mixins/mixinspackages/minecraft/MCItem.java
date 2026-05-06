package rclone22.modsrc22.mosrclone22enchants.mixins.mixinspackages.minecraft;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import rclone22.modsrc22.mosrclone22enchants.api.NBTItemUtil;


@Mixin(value = Item.class, remap = false)
public abstract class MCItem
{
    @Unique
    Item r22hbmmixin$this = (Item) (Object) this;

    @Unique
    ItemStack rclone22modlib$stack;

    @Shadow
    private java.util.Map<String, Integer> toolClasses = new java.util.HashMap<String, Integer>();




    @Inject(method = "isEnchantable", at = @At("HEAD"), cancellable = true, remap = false)
    public void isEnchantable(ItemStack stack, CallbackInfoReturnable<Boolean> cir)
    {
        cir.setReturnValue(true);
    }

    @ModifyVariable(method = "setDamage", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    public int setDamage(int damage, ItemStack stack)
    {
        if (NBTItemUtil.getBooleanNbtTagString(stack, "Unbreakable")) {
            return 0;
        }
        return damage;
    }



}
