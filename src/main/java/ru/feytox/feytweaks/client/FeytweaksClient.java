package ru.feytox.feytweaks.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import ru.feytox.feytweaks.SignTextPosition;
import ru.feytox.feytweaks.mixin.accessors.WorldRendererAccessor;

@Mod(value = FeytweaksClient.MOD_ID, dist = Dist.CLIENT)
public class FeytweaksClient {

    public static final String MOD_ID = "feytweaks";

    public static final KeyMapping openConfigKey = new KeyMapping(
            "key." + MOD_ID + ".openConfigKey",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_UNKNOWN,
            "feytweaks.midnightconfig.title");

    public FeytweaksClient(IEventBus eventBus, ModContainer container) {
        eventBus.addListener(this::registerKey);
        NeoForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void clientTick(ClientTickEvent.Post event){
        while (openConfigKey.consumeClick()) {
            Minecraft.getInstance().setScreen(FTConfig.getScreen(Minecraft.getInstance().screen, MOD_ID));
        }
    }

    private void registerKey(RegisterKeyMappingsEvent event){
        event.register(openConfigKey);
    }

    @Nullable
    public static BlockPos getSignPos(SignText signText) {
        if (!(signText instanceof SignTextPosition signTextPosition)) return null;
        return signTextPosition.ft_getSignPosition();
    }

    public static boolean isOnScreen(BeaconBlockEntity beaconBlockEntity) {
        Frustum frustum = ((WorldRendererAccessor) Minecraft.getInstance().levelRenderer).getFrustum();
        BlockPos blockPos = beaconBlockEntity.getBlockPos();
        AABB box = new AABB(blockPos.getX() - 1.0, blockPos.getY() - 1.0, blockPos.getZ() - 1.0, blockPos.getX() + 1.0, 319 - blockPos.getY(), blockPos.getZ() + 1.0);
        return frustum.isVisible(box);
    }

    public static boolean isOnScreen(BlockEntity blockEntity) {
        return isOnScreen(blockEntity.getBlockPos());
    }

    public static boolean isOnScreen(BlockPos blockPos) {
        Frustum frustum = ((WorldRendererAccessor) Minecraft.getInstance().levelRenderer).getFrustum();
        AABB box = new AABB(blockPos.getX() - 1.0, blockPos.getY() - 1.0, blockPos.getZ() - 1.0, blockPos.getX() + 1.0, blockPos.getY() + 1.0, blockPos.getZ() + 1.0);
        return frustum.isVisible(box);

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
