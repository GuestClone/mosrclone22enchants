package rclone22.modsrc22.mosrclone22enchants.mixins.mixinspackages.minecraft;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EntityPlayer.class, remap = false)
public class MCEntityPlayer {

    @Unique
    EntityPlayer r22hbmmixin$this = (EntityPlayer) (Object) this;

    @Inject(method = "onUpdate", at = @At("HEAD"), remap = false)
    public void onUpdate(CallbackInfo ci)
    {
        if (r22hbmmixin$this.ticksExisted % 100 == 0) {
            ((EntityPlayer)(Object)this).sendMessage(new TextComponentString("Mixin is working!"));
        }
    }


}
