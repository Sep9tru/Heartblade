package com.github.heartblade.init;

import com.github.heartblade.named.*;
import mods.flammpfeil.slashblade.SlashBlade;
import com.github.heartblade.creativetab.HbTabs;
import com.github.heartblade.named.item.ItemHbSlashBlade;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HbBlades {
    public static final Item HB_BLADE = new ItemHbSlashBlade(Item.ToolMaterial.IRON, 4.0f,"hbSlashBlade")
            .setCreativeTab(HbTabs.Hb_Item);

    public HbBlades(){
        loadBlade();
    }

    public void loadBlade(){
        loadBlade(new wonderblade());
        loadBlade(new nobleblade());
        loadBlade(new xiaochaoblade());
        loadBlade(new ziminblade());
        loadBlade(new matongcblade());
        loadBlade(new dguoblade());
        loadBlade(new yunxingheblade());
        loadBlade(new iceblade());
        loadBlade(new xiaohuangOrArui());
        loadBlade(new katana_blades());
        loadBlade(new YamatoPower());
        loadBlade(new justiceGun());
        loadBlade(new desireblade());
    }

    public void loadBlade(Object blade) {
        SlashBlade.InitEventBus.register(blade);
    }

}
