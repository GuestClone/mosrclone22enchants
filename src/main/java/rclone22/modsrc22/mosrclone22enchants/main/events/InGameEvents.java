package rclone22.modsrc22.mosrclone22enchants.main.events;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.event.entity.item.ItemExpireEvent;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import rclone22.modsrc22.mosrclone22enchants.api.customevents.EntityUpdateEvent;
import rclone22.modsrc22.mosrclone22enchants.api.enchant.IEnchantmentUnbreakable;
import rclone22.modsrc22.mosrclone22enchants.api.enchant.IInvulnerableItemMod;

import java.util.List;
import java.util.Map;

public class InGameEvents {

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void EntityUpdateEvent(EntityUpdateEvent event)
    {
        Entity entity = event.getEntity();

        if (!entity.world.isRemote)
        {

            if (entity instanceof EntityLivingBase)
            {
                EntityLivingBase entityLivingBase = (EntityLivingBase) entity;

                // ItemEvents.onAddNbtTick(entityLivingBase);

            }

        }

    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void EntityLivingBaseUpdateEvent(LivingEvent.LivingUpdateEvent event)
    {
        EntityLivingBase entity = event.getEntityLiving();
        if (!entity.world.isRemote)
        {
                ItemEvents.onAddNbtTick(entity);



        }

    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void PlayerCheckHarvest(PlayerEvent.HarvestCheck event)
    {
        EntityPlayer player = event.getEntityPlayer();
        if (!player.world.isRemote)
        {
            for (ItemStack stack : ItemEvents.collectAllPlayerItems(player)) {
                if (stack.isEmpty()) continue;

                if (ItemEvents.updateMaxHarvLvlEnchantment(stack)) {
                    event.setCanHarvest(true);
                }

            }

            ItemEvents.playerDoChanges(player);
        }

    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void itemThrown(ItemTossEvent event)
    {
        ItemEvents.EntityItemsUpdate(event.getEntityItem());
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void itemExpire(ItemExpireEvent event)
    {
        EntityItem entityItem = event.getEntityItem();
        ItemStack stack = entityItem.getItem();

        ItemEvents.EntityItemsUpdate(entityItem);

        if (IInvulnerableItemMod.updateInvulnerableItemMod(stack)) {
            event.setExtraLife(Integer.MAX_VALUE);
            event.setCanceled(true);
        }

    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onExplosionDetonate(ExplosionEvent.Detonate event) {
        List<Entity> affectedEntities = event.getAffectedEntities();


        affectedEntities.removeIf(entity -> {
            if (entity instanceof EntityItem) {
                EntityItem entityItemI = (EntityItem) entity;
                ItemStack stack = entityItemI.getItem();

                return IInvulnerableItemMod.updateInvulnerableItemMod(stack);
            }

            return false;
        });



    }

}
