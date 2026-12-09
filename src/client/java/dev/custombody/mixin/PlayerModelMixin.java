package dev.custombody.mixin;

import java.util.Map;

import dev.custombody.client.BodyConfig;
import dev.custombody.client.BodyModelGeometry;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerModel.class)
public abstract class PlayerModelMixin {
    @Unique
    private static final String CUSTOM_PLAYER_BODY_LEFT = BodyModelGeometry.LEFT_PART;

    @Unique
    private static final String CUSTOM_PLAYER_BODY_RIGHT = BodyModelGeometry.RIGHT_PART;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void customPlayerBody$addGeometry(ModelPart root, boolean slim, CallbackInfo ci) {
        PlayerModel model = (PlayerModel) (Object) this;
        ModelPart additions = BodyModelGeometry.createParts();
        Map<String, ModelPart> children =
                ((ModelPartAccessor) (Object) model.body).customPlayerBody$getChildren();

        children.put(CUSTOM_PLAYER_BODY_LEFT, additions.getChild("left"));
        children.put(CUSTOM_PLAYER_BODY_RIGHT, additions.getChild("right"));
    }

    @Inject(method = "setupAnim", at = @At("TAIL"))
    private void customPlayerBody$applySettings(AvatarRenderState state, CallbackInfo ci) {
        PlayerModel model = (PlayerModel) (Object) this;
        ModelPart left = model.body.getChild(CUSTOM_PLAYER_BODY_LEFT);
        ModelPart right = model.body.getChild(CUSTOM_PLAYER_BODY_RIGHT);

        boolean hasChestArmor = !state.chestEquipment.isEmpty();
        boolean visible = BodyConfig.enabled
                && BodyConfig.thirdPerson
                && (BodyConfig.showWithArmor || !hasChestArmor);

        updatePart(left, true, visible, BodyConfig.leftScale);
        updatePart(right, false, visible, BodyConfig.rightScale);
    }

    @Unique
    private static void updatePart(ModelPart part, boolean left, boolean visible, float sideScale) {
        part.visible = visible;
        float size = BodyConfig.overallScale * sideScale;
        part.x = (left ? -2.2F : 2.2F)
                + (left ? -1.0F : 1.0F) * (BodyConfig.separation - 1.0F) * 1.3F;
        part.y = -8.0F - BodyConfig.verticalOffset;
        part.z = 0.0F;
        part.xScale = size * BodyConfig.width;
        part.yScale = size;
        part.zScale = size * BodyConfig.depth;
    }
}
