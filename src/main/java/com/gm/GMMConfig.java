package com.gm;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.client.IModGuiFactory;
import net.minecraftforge.fml.client.config.GuiConfig;
import net.minecraftforge.fml.client.config.IConfigElement;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.io.File;
import java.util.*;

import static net.minecraftforge.common.config.Configuration.CATEGORY_GENERAL;

@Mod.EventBusSubscriber
public class GMMConfig {

    public static Configuration config;
    public static boolean TileEntityUpdate = true;
    public static Set<String> TElist = new HashSet<>();

    public static void init(File configFile) {
        if (config == null) {
            config = new Configuration(configFile);
            loadConfig();
        }
    }

    private static void loadConfig() {
        config.addCustomCategoryComment(CATEGORY_GENERAL,
                "设置喵，不知道以后会往里面塞啥喵\n" +
                        "==========================================\n" +
                        " 版本: " + com.gm.gmmmod.Tags.VERSION + "\n" +
                        " 警告: 使用此模组即视为同意作者不为使用模组可能造成的损失担责喵\n" +
                        "==========================================");

        TileEntityUpdate = config.getBoolean(
                "禁止方块实体随tick更新，T为白名单模式",
                CATEGORY_GENERAL,
                true,
                "禁止方块实体随tick更新\ntrue为白名单模式(默认)\nfalse为黑名单模式\n白名单内的不会被禁止更新"
        );

        String[] list = config.getStringList(
                "匹配名单",
                CATEGORY_GENERAL,
                new String[] {
                },
                "匹配名单，根据完整类名进行匹配\n若不会请无视该项"
        );

        TElist.clear();
        TElist.addAll(Arrays.asList(list));

        if (config.hasChanged()) {
            config.save();
        }
    }

    @SubscribeEvent
    public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals(com.gm.gmmmod.Tags.MOD_ID)) {
            loadConfig();
            if (config.hasChanged()) {
                config.save();
            }
        }
    }

    public static class GuiFactory implements IModGuiFactory {

        @Override
        public void initialize(Minecraft minecraftInstance) {
        }

        @Override
        public boolean hasConfigGui() {
            return true;
        }

        @Override
        public GuiScreen createConfigGui(GuiScreen parentScreen) {
            return new ConfigGui(parentScreen);
        }

        @Override
        public Set<RuntimeOptionCategoryElement> runtimeGuiCategories() {
            return null;
        }
    }

    public static class ConfigGui extends GuiConfig {

        public ConfigGui(GuiScreen parentScreen) {
            super(
                    parentScreen,
                    getConfigElements(),
                    com.gm.gmmmod.Tags.MOD_ID,
                    false,
                    false,
                    "看什么看！捅死你喵！"
            );
        }

        private static List<IConfigElement> getConfigElements() {
            List<IConfigElement> list = new ArrayList<>();
            list.add(new ConfigElement(
                    GMMConfig.config.getCategory(CATEGORY_GENERAL)
                            .get("禁止方块实体随tick更新，T为白名单模式")
            ));
            list.add(new ConfigElement(
                    GMMConfig.config.getCategory(CATEGORY_GENERAL)
                            .get("匹配名单")
            ));
            return list;
        }
    }
}
