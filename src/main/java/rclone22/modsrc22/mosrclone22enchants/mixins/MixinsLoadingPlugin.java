package rclone22.modsrc22.mosrclone22enchants.mixins;

import com.google.common.eventbus.EventBus;
import net.minecraftforge.fml.common.DummyModContainer;
import net.minecraftforge.fml.common.LoadController;
import net.minecraftforge.fml.common.ModMetadata;
import net.minecraftforge.fml.relauncher.IFMLCallHook;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;
import org.spongepowered.asm.launch.MixinBootstrap;
import org.spongepowered.asm.mixin.Mixins;
import zone.rong.mixinbooter.IEarlyMixinLoader;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@IFMLLoadingPlugin.Name("mosrclone22enchants-Core-Mixins")
@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.SortingIndex(Integer.MIN_VALUE)
public class MixinsLoadingPlugin implements IFMLLoadingPlugin, IFMLCallHook {

    public MixinsLoadingPlugin()
    {

    }

    @Override
    public String[] getASMTransformerClass() {
        return new String[0];
    }

    @Override
    public String getModContainerClass() {
        return "rclone22.modsrc22.mosrclone22enchants.mixins.MixinsLoadingPlugin$MixinsLoadingContainer";
    }

    @Override
    public String getSetupClass() {
        return "rclone22.modsrc22.mosrclone22enchants.mixins.MixinsLoadingPlugin";
    }

    @Override
    public void injectData(Map<String, Object> data) {

    }

    @Override
    public String getAccessTransformerClass() {
        return null;
    }

    @Override
    public Void call() throws Exception {
        return null;
    }




    public static class MixinsLoadingContainer extends DummyModContainer
    {

        /**
         E
         **/
        public MixinsLoadingContainer() {
            super(new ModMetadata());
            ModMetadata meta = this.getMetadata();
            meta.modId = "mosrclone22enchants_core";
            meta.version = "1.0-1.12.2";
            meta.name = "mosrclone22enchants - Core & Mixins";
            meta.description = "CoreMod of mosrclone22enchants, contains mixins and is a CoreMod";
            meta.authorList = Arrays.asList("RCloneBm22/R2234bmgofan22_clone/RClone22");
        }

        @Override
        public boolean registerBus(EventBus bus, LoadController controller) {
            bus.register(this);
            return true;
        }

    }

}
