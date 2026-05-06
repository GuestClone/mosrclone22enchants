package rclone22.modsrc22.mosrclone22enchants.mixins;

import zone.rong.mixinbooter.IEarlyMixinLoader;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class EarlyMixins implements IEarlyMixinLoader {
    @Override
    public List<String> getMixinConfigs() {
        return Collections.singletonList(
                "mixins.mosrclone22enchants.minecraft.json"
        );
    }
}
