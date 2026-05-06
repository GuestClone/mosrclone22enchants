package rclone22.modsrc22.mosrclone22enchants.modded.tconstruct.modifier;

import rclone22.modsrc22.mosrclone22enchants.api.ModChecker;
import slimeknights.tconstruct.library.modifiers.Modifier;

public class ModifierInits {

    public static Modifier INVULNERABLE_TOOL_MOD;

    public static void init() {
        if (ModChecker.isMantleAndTConstructModLoaded()) {
            INVULNERABLE_TOOL_MOD = new InvulnerableToolModifier();
        }
    }


}
