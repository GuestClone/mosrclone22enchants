package rclone22.modsrc22.mosrclone22enchants.main.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import rclone22.modsrc22.mosrclone22enchants.api.enchant.IInvulnerableItemMod;

import javax.annotation.Nullable;

public class EnchantInvulnerableItem extends Enchantment implements IInvulnerableItemMod.IEnchantmentInvulnerableItem {

    public EnchantInvulnerableItem(Rarity rarityIn, EnumEnchantmentType typeIn, EntityEquipmentSlot[] slots, String modid, String name) {
        super(rarityIn, typeIn, slots);
        this.setRegistryName(modid, name);
        this.setName(name);
    }

    @Override
    public boolean canApply(ItemStack stack) {
        return stack.getItem() instanceof Item;
    }

    @Override
    public boolean isTreasureEnchantment() {
        return true;
    }

    @Override
    public boolean canApplyAtEnchantingTable(@Nullable ItemStack stack)
    {
        return false;
    }

    @Override
    public boolean isEnchMakeItemInvulnerable(ItemStack stack) {
        return true;
    }
}
