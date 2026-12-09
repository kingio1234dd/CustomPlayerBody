package dev.custombody.client;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;

/**
 * Creates two small, skin-textured torso volume pieces.
 * Their transforms are updated from BodyConfig on each player-model animation pass.
 */
public final class BodyModelGeometry {
    public static final String LEFT_PART = "custom_player_body_left";
    public static final String RIGHT_PART = "custom_player_body_right";

    private BodyModelGeometry() {
    }

    public static ModelPart createParts() {
        MeshDefinition mesh = new MeshDefinition();
        var root = mesh.getRoot();

        root.addOrReplaceChild(
                "left",
                CubeListBuilder.create().texOffs(16, 20)
                        .addBox(-1.9F, -1.7F, -2.0F, 3.8F, 3.5F, 3.0F),
                PartPose.offset(-2.2F, -8.0F, 0.0F)
        );

        root.addOrReplaceChild(
                "right",
                CubeListBuilder.create().texOffs(16, 20)
                        .addBox(-1.9F, -1.7F, -2.0F, 3.8F, 3.5F, 3.0F),
                PartPose.offset(2.2F, -8.0F, 0.0F)
        );

        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }
}
