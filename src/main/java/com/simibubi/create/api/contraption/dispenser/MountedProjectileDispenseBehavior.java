package com.simibubi.create.api.contraption.dispenser;

import java.util.Optional;

import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.ShootProjectileDispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/** Source .7 offset, registered power/uncertainty and contraption velocity. */
public abstract class MountedProjectileDispenseBehavior extends DefaultMountedDispenseBehavior {
    @Override protected ItemStack execute(ItemStack stack,MovementContext context,BlockPos pos,Vec3 facing) {
        var projectile=getProjectile(context.world,pos.getX()+facing.x*.7+.5,pos.getY()+facing.y*.7+.5,pos.getZ()+facing.z*.7+.5,stack.copy(),MountedDispenseBehavior.getClosestFacingDirection(facing));
        if(projectile==null)return stack;
        var velocity=facing.scale(getPower()).add(context.motion);
        projectile.shoot(velocity.x,velocity.y,velocity.z,(float)velocity.length(),getUncertainty());
        if(context.world.addFreshEntity(projectile)){
            projectile.applyOnProjectileSpawned((ServerLevel)context.world,stack);
            stack.shrink(1);
        }
        return stack;
    }
    /** 26.4 keeps the launch sound in the dispense behaviour, and reads its volume and pitch from providers. */
    @Override protected void playSound(LevelAccessor level,BlockPos pos) {
        var dispenseSound=getDispenseSound();
        if(dispenseSound.isEmpty()){super.playSound(level,pos);return;}
        var sound=dispenseSound.get();var random=level.getRandom();
        level.playSound(null,pos,sound.sound(),SoundSource.BLOCKS,sound.volume().sample(random),sound.pitch().sample(random));
    }
    /** The launch sound vanilla plays for a projectile dispense when the behaviour names none. */
    protected Optional<ShootProjectileDispenseBehavior.DispenseSound> getDispenseSound() {
        return Optional.of(new ShootProjectileDispenseBehavior.DispenseSound(SoundEvents.DISPENSER_LAUNCH,1,1.2f));
    }
    protected abstract @Nullable Projectile getProjectile(Level level,double x,double y,double z,ItemStack stack,Direction facing);
    protected float getUncertainty() { return 6; }
    protected float getPower() { return 1.1f; }
    public static MountedDispenseBehavior of(ShootProjectileDispenseBehavior original) {
        return new MountedProjectileDispenseBehavior(){
            // The projectile of a 26.4 dispense comes from the item itself, not from the behaviour.
            @Override protected Projectile getProjectile(Level level,double x,double y,double z,ItemStack stack,Direction facing) {
                return stack.getItem() instanceof ProjectileItem projectileItem?projectileItem.asProjectile(level,new Vec3(x,y,z),stack,facing):null;
            }
            @Override protected float getUncertainty() { return original.uncertainty(); }
            @Override protected float getPower() { return original.power(); }
            @Override protected Optional<ShootProjectileDispenseBehavior.DispenseSound> getDispenseSound() { return original.sound(); }
        };
    }
}
