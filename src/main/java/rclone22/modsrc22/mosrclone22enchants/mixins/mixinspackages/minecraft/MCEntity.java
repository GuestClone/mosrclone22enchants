package rclone22.modsrc22.mosrclone22enchants.mixins.mixinspackages.minecraft;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraftforge.common.MinecraftForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import rclone22.modsrc22.mosrclone22enchants.api.customevents.EntityUpdateEvent;


@Mixin(value = Entity.class, remap = false)
public class MCEntity {

    @Unique
    private Entity r22hbmmixin$this = (Entity) (Object) this;


    @Inject(method = "onUpdate", at = @At("HEAD"), remap = false)
    public void onUpdate(CallbackInfo ci)
    {

    }

    @Inject(method = "onEntityUpdate", at = @At("HEAD"), remap = false, cancellable = true)
    public void onEntityUpdate(CallbackInfo ci)
    {
        if (!r22hbmmixin$this.world.isRemote)
        {
            EntityUpdateEvent event = new EntityUpdateEvent(r22hbmmixin$this);
            boolean canceled = MinecraftForge.EVENT_BUS.post(event);

            if (canceled) {
                ci.cancel();
            }


        }
    }



}
