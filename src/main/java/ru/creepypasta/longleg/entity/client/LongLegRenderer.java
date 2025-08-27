package ru.creepypasta.longleg.entity.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import ru.creepypasta.longleg.LongLegMod;
import ru.creepypasta.longleg.entity.custom.LongLegEntity;

public class LongLegRenderer extends MobRenderer<LongLegEntity, LongLegModel> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(LongLegMod.MODID, "textures/entity/long_leg.png");

    public LongLegRenderer(EntityRendererProvider.Context context) {
        super(context, new LongLegModel(context.bakeLayer(ModelLayerLocations.LONG_LEG)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(LongLegEntity entity) {
        return TEXTURE;
    }
}
