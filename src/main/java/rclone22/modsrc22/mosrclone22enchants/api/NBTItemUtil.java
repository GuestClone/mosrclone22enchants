package rclone22.modsrc22.mosrclone22enchants.api;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class NBTItemUtil
{



    public static boolean getBooleanNbtTagString(ItemStack stack, String nbtBoolean) {
        if (stack == null || stack.isEmpty() || !stack.hasTagCompound()) {
            return false;
        }

        NBTTagCompound tag = stack.getTagCompound();
        return tag != null && tag.getBoolean(nbtBoolean);
    }

}

