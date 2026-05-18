package com.gm.mixins;

import com.gm.GMMConfig;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(value = World.class, remap = true)
public class MixinWorldServer {

    @Inject(
            method = "updateEntities",
            at = @At("HEAD")
    )
    private void onUpdateTE(CallbackInfo ci) {

        World world = (World)(Object)this;
        List<TileEntity> tickableList = world.tickableTileEntities;

        if (tickableList == null || tickableList.isEmpty() || (!GMMConfig.TileEntityUpdate && GMMConfig.TElist.isEmpty())) {
            return;
        }

        if (GMMConfig.TileEntityUpdate && GMMConfig.TElist.isEmpty()) {
            tickableList.clear();
            return;
        }
        if (GMMConfig.TileEntityUpdate) {
            List<TileEntity> list = new ArrayList<>();
            for (TileEntity te : tickableList) {
                if (te != null) {
                    String className = te.getClass().getName();
                    if (!GMMConfig.TElist.contains(className)) {
                        list.add(te);
                    }
                }
            }
            tickableList.removeAll(list);
            return;
        }
        if (!GMMConfig.TElist.isEmpty()) {
            List<TileEntity> list = new ArrayList<>();
            for (TileEntity te : tickableList) {
                if (te != null) {
                    String className = te.getClass().getName();
                    if (GMMConfig.TElist.contains(className)) {
                        list.add(te);
                    }
                }
            }
            tickableList.removeAll(list);
        }
    }
}
