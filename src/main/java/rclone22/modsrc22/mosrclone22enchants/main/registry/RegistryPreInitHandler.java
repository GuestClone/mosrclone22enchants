package rclone22.modsrc22.mosrclone22enchants.main.registry;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionType;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import rclone22.modsrc22.mosrclone22enchants.main.Constant;
import rclone22.modsrc22.mosrclone22enchants.main.enchantment.EnchantInit;
import rclone22.modsrc22.mosrclone22enchants.main.registryutils.ClassRegister;


public class RegistryPreInitHandler
{

    public static void preInitHandler()
    {
        ClassRegister.registEventClassByString(
                new String[]{"minecraft"},
                "rclone22.modsrc22.mosrclone22enchants.main.registry.RegistryPreInitHandler"

        );



    }




    @SubscribeEvent
    public static void registerEnchant(RegistryEvent.Register<Enchantment> event) {
        IForgeRegistry<Enchantment> register = event.getRegistry();

        register.registerAll(
                EnchantInit.ENCHANTMENTS.toArray(new Enchantment[0])
        );


    }

    @SubscribeEvent
    public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals(Constant.MODID)) {
            ConfigManager.sync(Constant.MODID, Config.Type.INSTANCE);
        }
    }


}
