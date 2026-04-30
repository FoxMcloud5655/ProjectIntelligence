package com.brandon3055.projectintelligence.client;

import static com.brandon3055.projectintelligence.ProjectIntelligence.MODID;

import java.util.function.Supplier;

import com.brandon3055.brandonscore.client.BCGuiTextures;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;

/**
 * Created by brandon3055 on 14/12/20
 * This all goes through BCGuiTextures which means these are also registered to the BC GUI Texture sheet.
 * This means i can use these sprites anywhere i the BCGuiTextures can be used without having to worry about texture sheets.
 */
public class PISprites {

    public static ResourceLocation LOCATION_GUI_ATLAS = BCGuiTextures.LOCATION_GUI_ATLAS;
    public static final RenderType GUI_TEX_TYPE = BCGuiTextures.GUI_TYPE;

    public static void initialize(ColorHandlerEvent.Block event) {
        register(MODID, "icon/download");
    }


    //region register

    public static void registerThemed(String modid, String location) {
        BCGuiTextures.registerThemed(modid, location);
    }

    public static void register(String modid, String location) {
        BCGuiTextures.register(modid, location);
    }

    public static void register(ResourceLocation location) {
        BCGuiTextures.register(location);
    }

    //endregion
    public static RenderMaterial getThemed(String modid, String location) {
        return BCGuiTextures.getThemed(modid, location);
    }

    public static RenderMaterial getThemed(String location) {
        return BCGuiTextures.getThemed(MODID, location);
    }

    public static RenderMaterial get(String modid, String location) {
        return BCGuiTextures.get(modid, location);
    }

    public static RenderMaterial get(String location) {
        return BCGuiTextures.get(MODID, location);
    }

    public static TextureAtlasSprite getSprite(String location) {
        return get(location).sprite();
    }

    public static TextureAtlasSprite getSprite(String modid, String location) {
        return get(modid, location).sprite();
    }

    public static Supplier<RenderMaterial> themedGetter(String modid, String location) {
        return BCGuiTextures.themedGetter(modid, location);
    }

    public static Supplier<RenderMaterial> themedGetter(String location) {
        return BCGuiTextures.themedGetter(MODID, location);
    }

    public static Supplier<RenderMaterial> getter(String modid, String location) {
        return BCGuiTextures.getter(modid, location);
    }

    public static Supplier<RenderMaterial> getter(String location) {
        return BCGuiTextures.getter(MODID, location);
    }

    public static IVertexBuilder builder(IRenderTypeBuffer getter, MatrixStack mStack) {
        return new TransformingVertexBuilder(getter.getBuffer(BCGuiTextures.GUI_TYPE), mStack);
    }

    public static IVertexBuilder builder(IRenderTypeBuffer getter) {
        return getter.getBuffer(BCGuiTextures.GUI_TYPE);
    }
}