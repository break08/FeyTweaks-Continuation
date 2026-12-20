package ru.feytox.feytweaks.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import ru.feytox.feytweaks.SignTextPosition;

@Environment(EnvType.CLIENT)
public class FeytweaksClient implements ClientModInitializer {

    public static final String MOD_ID = "feytweaks";

    public static Frustum frustum_;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category CATEGORY = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "feytweaks_category")
        );
        KeyMapping openConfigKey = KeyMappingHelper.registerKeyMapping(new KeyMapping("key." + MOD_ID + ".openConfigKey",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openConfigKey.consumeClick()) {
                client.setScreen(FTConfig.getScreen(client.screen, MOD_ID));
            }
        });
    }

    @Nullable
    public static BlockPos getSignPos(SignText signText) {
        if (!(signText instanceof SignTextPosition signTextPosition)) return null;
        return signTextPosition.ft_getSignPosition();
    }

    public static boolean isOnScreen(BeaconBlockEntity beaconBlockEntity) {
        BlockPos blockPos = beaconBlockEntity.getBlockPos();
        AABB box = new AABB(blockPos.getX() - 1.0, blockPos.getY() - 1.0, blockPos.getZ() - 1.0, blockPos.getX() + 1.0, 319 - blockPos.getY(), blockPos.getZ() + 1.0);
        if (frustum_ == null) return true;
        return frustum_.isVisible(box);
    }

    public static boolean isOnScreen(BlockEntity blockEntity) {
        return isOnScreen(blockEntity.getBlockPos());
    }

    public static boolean isOnScreen(BlockPos blockPos) {
        AABB box = new AABB(blockPos.getX() - 1.0, blockPos.getY() - 1.0, blockPos.getZ() - 1.0, blockPos.getX() + 1.0, blockPos.getY() + 1.0, blockPos.getZ() + 1.0);
        if (frustum_ == null) return true;
        return frustum_.isVisible(box);
    }

    public static boolean shouldRenderText(SignText signText) {
        BlockPos signPos = FeytweaksClient.getSignPos(signText);
        LocalPlayer player = Minecraft.getInstance().player;
        if (signPos == null || player == null) return true;

        return FTConfig.toggleMod && FTConfig.hideTexts
                && signPos.distSqr(Minecraft.getInstance().player.getOnPos()) > Math.pow(FTConfig.textDistance, 2);
    }

    public static boolean shouldRenderBeam(BeaconBlockEntity beaconBlockEntity) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) return true;

        BlockPos pos = beaconBlockEntity.getBlockPos();
        return FTConfig.toggleMod && FTConfig.hideBeam
                && squared2dDistanceTo(Vec3.atCenterOf(pos), player.position()) > Math.pow(FTConfig.beamDistance, 2);
    }

    private static double squared2dDistanceTo(Vec3 pos1, Vec3 pos2) {
        double dx = pos1.x - pos2.x;
        double dz = pos1.z - pos2.z;
        return dx * dx + dz * dz;
    }
}
