package com.github.heartblade.named;

import com.github.heartblade.HbConfig;
import com.github.heartblade.HbRecipeBlade;
import com.github.heartblade.heartblade;
import com.github.heartblade.init.HbBlades;
import com.github.heartblade.init.HbSEs;
import com.github.heartblade.named.item.ItemHbSlashBlade;
import com.github.heartblade.utils.BladeUtils;
import com.google.common.collect.Lists;
import com.helion.saligia.item.ItemAvaritiaFragment;
import com.helion.saligia.item.ItemGulaFragment;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.named.event.LoadEvent;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;

import java.util.List;

public class desireblade {
    @ObjectHolder("saligia:avaritia") static Item AVARITIA;
    @ObjectHolder("saligia:gula") static Item GULA;
    String name = "heartblade.named.desireblade";
    String materialNameX = "heartblade.named.wonderblade";
    @SubscribeEvent
    public void init(LoadEvent.InitEvent event) {
        ItemStack customblade = new ItemStack(HbBlades.HB_BLADE, 1, 0);
        NBTTagCompound tag = new NBTTagCompound();
        customblade.setTagCompound(tag);

        ItemHbSlashBlade.CurrentItemName.set(tag, name);
        ItemHbSlashBlade.CustomMaxDamage.set(tag, 66);
        ItemHbSlashBlade.IsDefaultBewitched.set(tag, true);
        ItemHbSlashBlade.isHbBlade.set(tag, true);
        ItemSlashBlade.TextureName.set(tag, "named/heartblade/desireblade");
        ItemSlashBlade.ModelName.set(tag, "named/heartblade/desireblade");
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        ItemSlashBlade.SummonedSwordColor.set(tag, 16740039);
        ItemSlashBlade.KillCount.set(tag, 1000);
        ItemSlashBlade.ProudSoul.set(tag, 10000);
        customblade.addEnchantment(Enchantments.UNBREAKING, 6);
        ItemSlashBlade.BaseAttackModifier.set(tag, HbConfig.desireblade_baseAttackModifier);
        SpecialEffects.addEffect(customblade, HbSEs.Eternal);
        SpecialEffects.addEffect(customblade, HbSEs.Yearn);
        BladeUtils.registerCustomItemStack(name, customblade);
        BladeUtils.HbNamedBlades.add(name);

        ItemStack finalblade = BladeUtils.findItemStack(heartblade.MODID, name, 1);
        ItemStack materialBladeX = BladeUtils.findItemStack(heartblade.MODID, materialNameX, 1);
        ItemStack Soul = BladeUtils.findItemStack("flammpfeil.slashblade", "ingot_bladesoul", 1);
        ItemStack avaritia = null;
        ItemStack gula = null;
        ItemStack materialBladeM = null;

        NBTTagCompound displayTagX = new NBTTagCompound();
        materialBladeX.setTagInfo("display", displayTagX);
        NBTTagList loreListX = new NBTTagList();
        loreListX.appendTag(new NBTTagString("§r"));
        loreListX.appendTag(new NBTTagString("§7“用于合成奇迹武器的重要部件。”"));
        loreListX.appendTag(new NBTTagString("§6该刀合成时不会继承奇迹部件X的属性"));
        loreListX.appendTag(new NBTTagString("§6而是继承另一个材料刀"));
        displayTagX.setTag("Lore", loreListX);

        if (Loader.isModLoaded("saligia")) {
            avaritia = AVARITIA.getDefaultInstance();
            gula = GULA.getDefaultInstance();
            materialBladeM = SlashBlade.findItemStack("flammpfeil.slashblade", "slashbladenamed", 1);
            NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(materialBladeM);
            ItemHbSlashBlade.CurrentItemName.set(reqTag, "flammpfeil.slashblade.named.asmodeus");
            ItemSlashBlade.TextureName.set(reqTag, "named/asmodeus/asmodeus");
            ItemSlashBlade.ModelName.set(reqTag, "named/asmodeus/asmodeus");
        } else {
            avaritia = new ItemStack(Items.GOLD_INGOT);
            gula = new ItemStack(Items.ROTTEN_FLESH);
            materialBladeM = BladeUtils.findItemStack("flammpfeil.slashblade", "flammpfeil.slashblade.named.doutanuki", 1);
        }
        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(materialBladeM);
        ItemSlashBlade.ProudSoul.set(reqTag, 1000);
        ItemSlashBlade.RepairCount.set(reqTag, 13);
        materialBladeM.addEnchantment(Enchantments.UNBREAKING, 3);

        IRecipe recipe = new HbRecipeBlade(new ResourceLocation(heartblade.MODID, "desireblade"),
                finalblade,materialBladeM,
                new Object[]{
                        "123",
                        "1MX",
                        "454",
                        '1', Soul,
                        '2', avaritia,
                        '3', gula,
                        'M', materialBladeM,
                        'X', materialBladeX,
                        '4', new ItemStack(Items.BLAZE_ROD),
                        '5', new ItemStack(Items.BED)
                });
        SlashBlade.addRecipe("justiceGun", recipe);
    }
}
