package rclone22.modsrc22.mosrclone22enchants.api.enchant;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import rclone22.modsrc22.mosrclone22enchants.api.ModChecker;
import rclone22.modsrc22.mosrclone22enchants.modded.tconstruct.IInvulnerableModTC;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.utils.TagUtil;

import java.util.Map;

public class IInvulnerableItemMod {

    public interface IInvulnerableItem
    {
        boolean isMakeItemInvulnerable(ItemStack stack);
    }

    public interface IEnchantmentInvulnerableItem
    {
        boolean isEnchMakeItemInvulnerable(ItemStack stack);
    }

    public static boolean updateInvulnerableItemMod(ItemStack stack) {
        boolean modified = false;

        Map<Enchantment, Integer> enchantments = EnchantmentHelper.getEnchantments(stack);
        if (!enchantments.isEmpty()) {
            for (Map.Entry<Enchantment, Integer> entry : enchantments.entrySet()) {
                Enchantment enchant = entry.getKey();

                if (enchant instanceof IEnchantmentInvulnerableItem) {
                    IEnchantmentInvulnerableItem invul = (IEnchantmentInvulnerableItem) enchant;
                    if (invul.isEnchMakeItemInvulnerable(stack)) {
                        modified = true;
                    }
                }
            }
        }

        Item item = stack.getItem();
        if (item instanceof IInvulnerableItem) {
            IInvulnerableItem invulItem = (IInvulnerableItem) item;
            if (invulItem.isMakeItemInvulnerable(stack)) {
                modified = true;
            }
        }


        if (ModChecker.isMantleAndTConstructModLoaded()) {
            /// Traits
            NBTTagList traits = TagUtil.getTraitsTagList(stack);
            for (int i = 0; i < traits.tagCount(); i++) {
                String id = traits.getStringTagAt(i);
                ITrait trait = TinkerRegistry.getTrait(id);

                if (trait instanceof IInvulnerableModTC) {
                    if (((IInvulnerableModTC) trait).makesInvulnerable(stack)) {
                        modified = true;
                    }
                }
            }

            /// Modifiers
            NBTTagList modifiers = TagUtil.getBaseModifiersTagList(stack);
            for (int i = 0; i < modifiers.tagCount(); i++) {
                String id = modifiers.getStringTagAt(i);
                IModifier mod = TinkerRegistry.getModifier(id);

                if (mod instanceof IInvulnerableModTC) {
                    if (((IInvulnerableModTC) mod).makesInvulnerable(stack)) {
                        modified = true;
                    }
                }
            }
        }

        return modified;
    }

}
