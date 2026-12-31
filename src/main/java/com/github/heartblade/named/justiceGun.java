package com.github.heartblade.named;

import com.github.heartblade.HbConfig;
import com.github.heartblade.HbRecipeBlade;
import com.github.heartblade.heartblade;
import com.github.heartblade.init.HbBlades;
import com.github.heartblade.init.HbSEs;
import com.github.heartblade.named.item.ItemHbSlashBlade;
import com.github.heartblade.utils.BladeUtils;
import com.helion.saligia.se.SELoader;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.named.event.LoadEvent;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import net.minecraft.init.Blocks;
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

public class justiceGun {
    @ObjectHolder("saligia:ira") static Item IRA;
    String name = "heartblade.named.justiceGun";
    String materialNameX = "heartblade.named.wonderblade";
    @SubscribeEvent
    public void init(LoadEvent.InitEvent event) {
        ItemStack customblade = new ItemStack(HbBlades.HB_BLADE, 1, 0);
        NBTTagCompound tag = new NBTTagCompound();
        customblade.setTagCompound(tag);

        ItemHbSlashBlade.CurrentItemName.set(tag, name);
        ItemHbSlashBlade.CustomMaxDamage.set(tag, 210);
        ItemHbSlashBlade.IsDefaultBewitched.set(tag, true);
        ItemHbSlashBlade.isHbBlade.set(tag, true);
        ItemSlashBlade.TextureName.set(tag, "named/heartblade/justiceGun");
        ItemSlashBlade.ModelName.set(tag, "named/heartblade/justiceGun");
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        ItemSlashBlade.SummonedSwordColor.set(tag, 16711680);
        ItemSlashBlade.KillCount.set(tag, 1000);
        ItemSlashBlade.ProudSoul.set(tag, 10000);
        customblade.addEnchantment(Enchantments.UNBREAKING, 7);
        ItemSlashBlade.BaseAttackModifier.set(tag, HbConfig.justicegun_baseAttackModifier);
        SpecialEffects.addEffect(customblade, HbSEs.Eternal);
        SpecialEffects.addEffect(customblade, HbSEs.Physical);
        SpecialEffects.addEffect(customblade, HbSEs.Cherry);
        BladeUtils.registerCustomItemStack(name, customblade);
        BladeUtils.HbNamedBlades.add(name);
        NBTTagCompound displayTag = new NBTTagCompound();
        customblade.setTagInfo("display", displayTag);
        NBTTagList loreList = new NBTTagList();
        loreList.appendTag(new NBTTagString("§r"));
        loreList.appendTag(new NBTTagString("§7苦力怕的拥抱将不再是无法承受之物"));
        displayTag.setTag("Lore", loreList);

        ItemStack finalblade = BladeUtils.findItemStack(heartblade.MODID, name, 1);
        ItemStack materialBladeX = BladeUtils.findItemStack(heartblade.MODID, materialNameX, 1);
        ItemStack tinySoul = BladeUtils.findItemStack("flammpfeil.slashblade", "tiny_bladesoul", 1);
        ItemStack ira = null;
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
            ira = IRA.getDefaultInstance();
            materialBladeM = SlashBlade.findItemStack("flammpfeil.slashblade", "slashbladenamed", 1);
            NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(materialBladeM);
            ItemHbSlashBlade.CurrentItemName.set(reqTag, "flammpfeil.slashblade.named.samael");
            ItemSlashBlade.TextureName.set(reqTag, "named/samael/samael");
            ItemSlashBlade.ModelName.set(reqTag, "named/samael/samael");
            SpecialEffects.addEffect(materialBladeM, SELoader.SEira);
        } else {
            ira = new ItemStack(Items.BLAZE_POWDER);
            materialBladeM = BladeUtils.findItemStack("flammpfeil.slashblade", "flammpfeil.slashblade.named.doutanuki", 1);
        }
        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(materialBladeM);
        ItemSlashBlade.ProudSoul.set(reqTag, 4200);
        ItemSlashBlade.RepairCount.set(reqTag, 13);
        materialBladeM.addEnchantment(Enchantments.UNBREAKING, 3);

        IRecipe recipe = new HbRecipeBlade(new ResourceLocation(heartblade.MODID, "justiceGun"),
                finalblade,materialBladeM,
                new Object[]{
                        "112",
                        "3MX",
                        "145",
                        '1', tinySoul,
                        '2', ira,
                        '3', new ItemStack(Blocks.DISPENSER),
                        'M', materialBladeM,
                        'X', materialBladeX,
                        '4', new ItemStack(Items.GUNPOWDER),
                        '5', new ItemStack(Items.IRON_INGOT)
                });
        SlashBlade.addRecipe("justiceGun", recipe);
    }
}
