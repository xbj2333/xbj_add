package com.gm.mixins;

import com.gm.GMMConfig;
import net.minecraft.util.ITickable;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = World.class, remap = true)
public class MixinWorldServer {

    @Redirect(
            method = "updateEntities",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/util/ITickable;update()V"
            ),
            require = 1
    )
    private void onUpdateTE(ITickable tileEntity) {
        boolean listed = GMMConfig.TElist.contains(tileEntity.getClass().getName());
        if (GMMConfig.TileEntityUpdate ? listed : !listed) {
            tileEntity.update();
        }
    }
}
