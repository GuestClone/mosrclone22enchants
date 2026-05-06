package rclone22.modsrc22.mosrclone22enchants.main;

import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import org.apache.logging.log4j.Logger;
import rclone22.modsrc22.mosrclone22enchants.api.ModChecker;
import rclone22.modsrc22.mosrclone22enchants.main.proxy.CommonProxy;
import rclone22.modsrc22.mosrclone22enchants.main.registry.RegistryInitsHandler;
import rclone22.modsrc22.mosrclone22enchants.main.registry.RegistryPreInitHandler;
import rclone22.modsrc22.mosrclone22enchants.main.registryutils.ClassRegister;
import rclone22.modsrc22.mosrclone22enchants.modded.tconstruct.modifier.ModifierInits;


@Mod
        (
        modid = Constant.MODID,
        name = Constant.MOD_NAME,
        version = Constant.MOD_VERSION,
                dependencies = "required-after:mixinbooter@[10.6,);"
)
@Mod.EventBusSubscriber(modid=Constant.MODID)
public class Main
{

    @Mod.Instance(Constant.MODID)
    public static Main instance;

    @SidedProxy(modId = Constant.MODID, clientSide = Constant.CLIENT_PROXY, serverSide = Constant.SERVER_PROXY )
    public static CommonProxy proxy;

    private static Logger logger;


    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {

        RegistryPreInitHandler.preInitHandler();

        ConfigManager.sync(Constant.MODID, Config.Type.INSTANCE);

        ClassRegister.registerObjectsis(this, new Main(), event);

        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event)
    {

        RegistryInitsHandler.otherClassedEvent();

        ClassRegister.registerObjectsis(this, new Main(), event);

        ConfigManager.sync(Constant.MODID, Config.Type.INSTANCE);

        proxy.init(event);

        if (ModChecker.isMantleAndTConstructModLoaded()) {
            ModifierInits.init();
        }

    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event)
    {

        ConfigManager.sync(Constant.MODID, Config.Type.INSTANCE);

        ClassRegister.registerObjectsis(this, new Main(), event);

        proxy.postInit(event);
    }

    @Mod.EventHandler
    public void onServerStarting(FMLServerStartingEvent event) {

    }


}
