package rclone22.modsrc22.mosrclone22enchants.main;

import net.minecraftforge.common.ForgeVersion;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid=Constant.MODID)
public class Constant {


    public static final String MODID = "mosrclone22enchants";

    public static final String MOD_VERSION = "1.0.0-1.12.2";

    public static final String API_VERSION = MOD_VERSION+".01";

    public static final String MOD_NAME = "Mo's RClone22's Enchants";

    public static final String MC_VERSION = ForgeVersion.mcVersion;

    public static final String FORGE_VERSION = "14.23.5.2860";

    public static final String MOD_OWNER = "rclone22";

    ///  mosrclone22enchantsAPI
    public static final String API_TEXT = MODID+"API";

    public static final String CLIENT_PROXY = "rclone22.modsrc22.mosrclone22enchants.main.proxy.ClientProxy";

    public static final String SERVER_PROXY = "rclone22.modsrc22.mosrclone22enchants.main.proxy.ServerProxy";

}
