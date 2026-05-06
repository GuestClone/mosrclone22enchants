package rclone22.modsrc22.mosrclone22enchants.main.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import rclone22.modsrc22.mosrclone22enchants.main.Constant;


import java.util.ArrayList;
import java.util.List;

public class EnchantInit
{


    public static final List<Enchantment> ENCHANTMENTS = new ArrayList<>();

    public static final Enchantment ENCH_ITEM_UNBREAKABLE = register(new EnchantUnbreakable(
            Enchantment.Rarity.VERY_RARE, EnumEnchantmentType.ALL, EnchUtil.ALL,
            Constant.MODID, "ench_item_unbreakable"
    ));

    public static final Enchantment ENCH_MAX_HARV_LVL = register(new EnchantMaxHarvestLvl(
            Enchantment.Rarity.VERY_RARE, EnumEnchantmentType.ALL, EnchUtil.ALL,
            Constant.MODID, "ench_max_harv_lvl"
    ));

    public static final Enchantment ENCH_INVUL_ITEM = register(new EnchantInvulnerableItem(
            Enchantment.Rarity.VERY_RARE, EnumEnchantmentType.ALL, EnchUtil.ALL,
            Constant.MODID, "ench_invul_item"
    ));



    private static <T extends Enchantment> T register(T enchantment) {
        ENCHANTMENTS.add(enchantment);
        return enchantment;
    }



}
