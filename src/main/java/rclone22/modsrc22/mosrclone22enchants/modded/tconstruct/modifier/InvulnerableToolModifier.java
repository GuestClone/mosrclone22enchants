package rclone22.modsrc22.mosrclone22enchants.modded.tconstruct.modifier;

import com.google.common.collect.ImmutableList;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import rclone22.modsrc22.mosrclone22enchants.modded.tconstruct.IInvulnerableModTC;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.modifiers.*;
import slimeknights.tconstruct.tools.TinkerTools;
import slimeknights.tconstruct.tools.modifiers.ModFortify;

import java.util.List;

public class InvulnerableToolModifier extends ModifierTrait implements IInvulnerableModTC {

    public InvulnerableToolModifier() {
        super("invulnerabletoolmod", 14540253);
        addAspects(new ModifierAspect.SingleAspect(this), new ModifierAspect.DataAspect(this), ModifierAspect.freeModifier);
    }

    @Override
    public boolean isHidden() {
        return false;
    }

    @Override
    public void applyEffect(NBTTagCompound nbtTagCompound, NBTTagCompound nbtTagCompound1) {
    }

    @Override
    public boolean makesInvulnerable(ItemStack stack) {
        return true;
    }

}
