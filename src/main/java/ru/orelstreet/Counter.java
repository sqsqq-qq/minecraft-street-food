package ru.orelstreet;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;

final class Counter extends Block {
    Counter() {
        super(Properties.of().strength(2).sound(SoundType.METAL).lightLevel(s->6));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> b) {
        b.add(BlockStateProperties.HORIZONTAL_FACING);
    }
    @Override public BlockState getStateForPlacement(BlockPlaceContext c) {
        return defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING,c.getHorizontalDirection().getOpposite());
    }
    @Override protected BlockState rotate(BlockState s,Rotation r) {
        return s.setValue(BlockStateProperties.HORIZONTAL_FACING,r.rotate(s.getValue(BlockStateProperties.HORIZONTAL_FACING)));
    }
    @Override protected BlockState mirror(BlockState s,Mirror m) {
        return rotate(s,m.getRotation(s.getValue(BlockStateProperties.HORIZONTAL_FACING)));
    }
    @Override protected InteractionResult useWithoutItem(BlockState s,Level level,BlockPos pos,Player p,BlockHitResult hit) {
        if(!level.isClientSide) p.displayClientMessage(Component.translatable("orelstreet.help"),true);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
    @Override protected ItemInteractionResult useItemOn(ItemStack meat,BlockState s,Level level,BlockPos pos,
            Player p,InteractionHand hand,BlockHitResult hit) {
        boolean french=meat.is(Items.COOKED_CHICKEN);
        if(!french && !meat.is(Items.COOKED_PORKCHOP)) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if(level.isClientSide || p.isSpectator()) return ItemInteractionResult.SUCCESS;
        var inv=p.getInventory();
        if(!p.getAbilities().instabuild) {
            ItemStack bread=ItemStack.EMPTY;
            for(int i=0;i<inv.getContainerSize();i++) {
                if(inv.getItem(i).is(Items.BREAD)) {bread=inv.getItem(i);break;}
            }
            if(bread.isEmpty()) {
                p.displayClientMessage(Component.translatable("orelstreet.missing"),true);
                return ItemInteractionResult.CONSUME;
            }
            bread.shrink(1);
            meat.shrink(1);
            inv.setChanged();
        }
        inv.placeItemBackInInventory(new ItemStack((french?OrelStreet.FRENCH:OrelStreet.DANISH).get()));
        level.playSound(null,pos,SoundEvents.FIRE_EXTINGUISH,SoundSource.BLOCKS,0.28f,1.65f);
        return ItemInteractionResult.CONSUME;
    }
}
