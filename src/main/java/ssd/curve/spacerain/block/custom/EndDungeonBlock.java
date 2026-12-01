package ssd.curve.spacerain.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class EndDungeonBlock extends NethDungeonBlock{
    public EndDungeonBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public int getmax() {
        return 25;
    }

    @Override
    public int getmin() {
        return 10;
    }

    @Override
    public void spawnMob(BlockPos pos, Level level) {
        Entity entity = EntityType.ENDERMITE.create(level);
        entity.moveTo(pos, 0, 0);
        level.addFreshEntity(entity);
    }
}
