package rclone22.modsrc22.mosrclone22enchants.main.events;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.InventoryEnderChest;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;
import rclone22.modsrc22.mosrclone22enchants.api.NBTItemUtil;
import rclone22.modsrc22.mosrclone22enchants.api.enchant.IEnchantmentMaxHarvLvl;
import rclone22.modsrc22.mosrclone22enchants.api.enchant.IEnchantmentUnbreakable;
import rclone22.modsrc22.mosrclone22enchants.api.enchant.IInvulnerableItemMod;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class ItemEvents {

    public static void onAddNbtTick(EntityLivingBase entity) {
        if (!entity.world.isRemote) {
            if (entity instanceof EntityPlayer) {
                EntityPlayer entityPlayer = (EntityPlayer) entity;

                boolean modified = false;

                for (ItemStack stack : collectAllPlayerItems(entityPlayer)) {
                    if (stack.isEmpty()) continue;

                    if
                    (
                            updateUnbreakableEnchantment(stack)
                            || NBTItemUtil.getBooleanNbtTagString(stack, "Unbreakable")
                            || IInvulnerableItemMod.updateInvulnerableItemMod(stack)
                    )
                    {
                        doItemStackNoDamage(stack, entity);
                        modified = true;
                    }

                }


                if (modified) {
                    playerDoChanges(entityPlayer);
                }

                playerDoChanges(entityPlayer);




            }
        }
    }

    public static List<ItemStack> collectAllPlayerItems(EntityPlayer player) {

        List<ItemStack> items = new ArrayList<>();


        items.add(player.getHeldItemMainhand());
        items.add(player.getHeldItemOffhand());
        items.addAll(player.inventory.armorInventory);
        items.addAll(player.inventory.mainInventory);
        items.addAll(player.inventory.offHandInventory);

        InventoryEnderChest enderChest = player.getInventoryEnderChest();
        for (int i = 0; i < enderChest.getSizeInventory(); i++) {
            items.add(enderChest.getStackInSlot(i));
        }



        return items;
    }

    private static NBTTagCompound ensureNBT(ItemStack stack) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) {
            tag = new NBTTagCompound();
            stack.setTagCompound(tag);
        }
        return tag;
    }

    public static void doItemStackNoDamage(ItemStack stack)
    {
        stack.setItemDamage(0);
        stack.getItem().setMaxDamage(stack.getMaxDamage());
    }

    public static void EntityItemsUpdate(EntityItem entity)
    {
        ItemStack stack = entity.getItem();

        if (IInvulnerableItemMod.updateInvulnerableItemMod(stack)) {
            entity.setNoDespawn();
            entity.setFire(0);
            entity.extinguish();
            entity.lifespan = Integer.MAX_VALUE;
            entity.isDead = false;
        }

        if (IInvulnerableItemMod.updateInvulnerableItemMod(stack)) {
            entity.setEntityInvulnerable(true);
        } else if (!IInvulnerableItemMod.updateInvulnerableItemMod(stack))
        {
            entity.setEntityInvulnerable(false);
        }

    }

    public static void doItemStackNoDamage(ItemStack stack, EntityLivingBase entity)
    {
        doItemStackNoDamage(stack);
        stack.damageItem(0, entity);
            if (entity instanceof EntityPlayer) {
                EntityPlayer entityPlayer = (EntityPlayer) entity;
                stack.damageItem(0, entityPlayer);
            }
    }

    public static void playerDoChanges(EntityPlayer player)
    {
        player.inventoryContainer.detectAndSendChanges();
        player.inventory.markDirty();
    }

    public static boolean updateUnbreakableEnchantment(ItemStack stack) {
        boolean modified = false;

        Map<Enchantment, Integer> enchantments = EnchantmentHelper.getEnchantments(stack);
        if (!enchantments.isEmpty()) {
            for (Map.Entry<Enchantment, Integer> entry : enchantments.entrySet()) {
                Enchantment enchant = entry.getKey();

                if (enchant instanceof IEnchantmentUnbreakable) {
                    IEnchantmentUnbreakable unbreakable = (IEnchantmentUnbreakable) enchant;
                    if (unbreakable.isEnchMakeItemUnbreable(stack)) {
                        modified = true;
                    }
                }
            }
        }



        return modified;
    }

    public static boolean updateMaxHarvLvlEnchantment(ItemStack stack) {
        boolean modified = false;

        Map<Enchantment, Integer> enchantments = EnchantmentHelper.getEnchantments(stack);
        if (!enchantments.isEmpty()) {
            for (Map.Entry<Enchantment, Integer> entry : enchantments.entrySet()) {
                Enchantment enchant = entry.getKey();

                if (enchant instanceof IEnchantmentMaxHarvLvl) {
                    IEnchantmentMaxHarvLvl maxHarvLvl = (IEnchantmentMaxHarvLvl) enchant;
                    if (maxHarvLvl.isEnchMaxHarvestLvl(stack)) {
                        modified = true;
                    }
                }
            }
        }



        return modified;
    }

}
