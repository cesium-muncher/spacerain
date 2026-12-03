package ssd.curve.spacerain.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class NethDungeonBlock extends Block {

    public NethDungeonBlock(Properties pProperties) {
        super(pProperties);
    }


    public int getmin() {
        return 3;
    }
    public int getmax() {
        return 6;
    }

    @Override
    public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, boolean willHarvest, FluidState fluid) {
        for (int i=1; i <= qrn(getmin(), getmax()); i++) {
            int num1 = qrn(1, 2);
            int num2 = qrn(0, 3);
            int num3 = qrn(1, 9);

            int x = pos.getX();
            int z = pos.getY();

            if (num1 == 1) {
                x = num2*2 - 3;
                z = num3 - 5;
            }
            if (num1 == 2) {
                z = num2*2 - 3;
                x = num3 - 5;
            }

            // garbage way of ignoring the pillars for spawning

            spawnMob(new BlockPos(pos.getX()+x, pos.getY()-1, pos.getZ()+z), level);


        }


        return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
    }

    public void spawnMob(BlockPos pos, Level level) {
        Entity entity = EntityType.WITHER_SKELETON.create(level);
        entity.moveTo(pos, 0, 0);
        level.addFreshEntity(entity);
    }

    public int qrn(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }
    public void appendHoverText(ItemStack pStack, @Nullable BlockGetter pLevel, List<Component> pTooltip, TooltipFlag pFlag) {
        pTooltip.add(Component.literal("Unobtainable"));
        super.appendHoverText(pStack, pLevel, pTooltip, pFlag);
    }
}
