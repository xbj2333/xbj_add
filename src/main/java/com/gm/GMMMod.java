package com.gm;

import com.gm.gmmmod.Tags;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;
import zone.rong.mixinbooter.IEarlyMixinLoader;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Mod(
        modid = Tags.MOD_ID,
        name = Tags.MOD_NAME,
        version = Tags.VERSION,
        guiFactory = "com.gm.GMMConfig$GuiFactory"
)
@IFMLLoadingPlugin.MCVersion("1.12.2")
public class GMMMod implements IEarlyMixinLoader, IFMLLoadingPlugin {

    @Mod.Instance
    public static GMMMod instance;

    @Override
    public List<String> getMixinConfigs() {
        return Arrays.asList("mixins.gmmmod.json");
    }

    @Override
    public String[] getASMTransformerClass() {
        return new String[0];
    }

    @Override
    public String getModContainerClass() {
        return null;
    }

    @Override
    public String getSetupClass() {
        return null;
    }

    @Override
    public void injectData(Map<String, Object> data) {
    }

    @Override
    public String getAccessTransformerClass() {
        return null;
    }

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        GMMConfig.init(event.getSuggestedConfigurationFile());
    }
}
