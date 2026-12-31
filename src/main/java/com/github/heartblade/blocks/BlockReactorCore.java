package com.github.heartblade.blocks;

import com.github.heartblade.creativetab.HbTabs;
import com.github.heartblade.heartblade;
import com.github.heartblade.init.HbBlades;
import com.github.heartblade.init.HbSEs;
import com.github.heartblade.named.item.ItemHbSlashBlade;
import com.github.heartblade.utils.BladeUtils;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.ability.StylishRankManager;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import mods.flammpfeil.slashblade.util.SlashBladeEvent;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Enchantments;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.tools.nsc.interpreter.Power;

import java.util.Map;
import java.util.Objects;

public class BlockReactorCore extends Block {
    public BlockReactorCore() {
        super(Material.GROUND);
        this.setLightLevel(1.0F);
        this.setHarvestLevel("pickaxe", 0);
        this.setHardness(50F);
        this.setCreativeTab(HbTabs.Hb_Item);
        this.setTranslationKey("wonder_reactor");
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean canSpawnInBlock() {
        return false;
    }

    private boolean shrineAccepted(BlockPos pos, World world) {
        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();

        return world.getBlockState(new BlockPos(x, y - 1, z)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x, y - 1, z + 1)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x, y - 1, z - 1)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x + 1, y - 1, z)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x - 1, y - 1, z)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x - 1, y - 1, z - 1)) == Blocks.GOLD_BLOCK.getDefaultState()
                && world.getBlockState(new BlockPos(x + 1, y - 1, z + 1)) == Blocks.GOLD_BLOCK.getDefaultState()
                && world.getBlockState(new BlockPos(x + 1, y - 1, z - 1)) == Blocks.GOLD_BLOCK.getDefaultState()
                && world.getBlockState(new BlockPos(x - 1, y - 1, z + 1)) == Blocks.GOLD_BLOCK.getDefaultState()

                && world.getBlockState(new BlockPos(x - 1, y, z - 1)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x + 1, y, z + 1)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x + 1, y, z - 1)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x - 1, y, z + 1)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x + 1, y, z)) == Blocks.AIR.getDefaultState()
                && world.getBlockState(new BlockPos(x - 1, y, z)) == Blocks.AIR.getDefaultState()
                && world.getBlockState(new BlockPos(x, y, z + 1)) == Blocks.AIR.getDefaultState()
                && world.getBlockState(new BlockPos(x, y, z - 1)) == Blocks.AIR.getDefaultState()

                && world.getBlockState(new BlockPos(x, y + 1, z)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x, y + 1, z + 1)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x, y + 1, z - 1)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x + 1, y + 1, z)) == Blocks.COBBLESTONE.getDefaultState()
                && world.getBlockState(new BlockPos(x - 1, y + 1, z)) == Blocks.COBBLESTONE.getDefaultState();

    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {

        ItemStack itemStack = player.getHeldItemMainhand();
        ItemStack itemStack_a = player.getHeldItemOffhand();
        NBTTagCompound tag = ItemSlashBlade.getItemTagCompound(itemStack);

        int level_power = EnchantmentHelper.getEnchantmentLevel(Enchantments.POWER, itemStack_a);

        if(this.shrineAccepted(pos, world)) {
            if(itemStack.getItem() == HbBlades.HB_BLADE) {
                if(itemStack_a.getItem() == SlashBlade.proudSoul) {
                    if (player.experienceLevel >= 5) {
                    player.addExperienceLevel(-5);
                       if (level_power >= 1) {
                           if (Objects.requireNonNull(SpecialEffects.isEffective(player, player.getHeldItemMainhand(), HbSEs.VergilShadow)) == SpecialEffects.State.Effective) {
                               upgradeEnchantmentLevel(itemStack, Enchantments.POWER, 1);
                               world.addWeatherEffect(new EntityLightningBolt(world, pos.getX(), pos.getY(), pos.getZ(), false));
                               itemStack_a.shrink(1);
                           }
                       }else{
                           ItemSlashBlade.RepairCount.tryAdd(tag, +1, false);
                           player.playSound(SoundEvents.BLOCK_ANVIL_BREAK, 1.0F, 2.0F);
                           itemStack_a.shrink(1);
                       }
                    }
                }
            }
        }
        return super.onBlockActivated(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }

    public static void upgradeEnchantmentLevel(ItemStack stack, Enchantment enchantment, int increment)
    {
        // 1. 获取当前附魔映射表 (Map<Enchantment, Integer>)
        Map<Enchantment, Integer> enchantments = EnchantmentHelper.getEnchantments(stack);
        // 2. 获取当前等级，若不存在则为 0
        int currentLevel = enchantments.getOrDefault(enchantment, 0);
        // 3. 计算新等级
        int newLevel = currentLevel + increment;
        // 可选：设置最大等级限制，防止无限叠加导致崩溃或异常
        if (newLevel > 255) newLevel = 255;
        // 4. 更新映射表
        enchantments.put(enchantment, newLevel);
        // 5. 将更新后的映射表写回 ItemStack 的 NBT
        // setEnchantments 会自动处理 NBT 的写入和格式化
        EnchantmentHelper.setEnchantments(enchantments, stack);
    }
}
