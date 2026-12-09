package dzwdz.chat_heads.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuTexture;
import dzwdz.chat_heads.ChatHeads;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.SkinTextureDownloader;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.core.ClientAsset;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.function.Supplier;

import static dzwdz.chat_heads.ChatHeads.extractBlendedHead;
import static dzwdz.chat_heads.ChatHeads.getBlendedHeadLocation;

// extract blended head and register as separate texture
// note that this won't work with OfflineSkins / SkinChanger since they use their own skin loading methods
@Mixin(SkinTextureDownloader.class)
public abstract class SkinTextureDownloaderMixin {
    @ModifyArg(method = "registerTextureInManager", at = @At(value = "INVOKE", target = "Ljava/util/concurrent/CompletableFuture;supplyAsync(Ljava/util/function/Supplier;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;"))
    private static Supplier<?> chatheads$registerBlendedHeadTexture(Supplier<?> supplier, @Local(argsOnly = true) ClientAsset.Texture textureId, @Local(argsOnly = true) NativeImage image) {
        return () -> {
            // runs on Render thread
            var textureLocation = textureId.texturePath();

            if (textureLocation.getPath().startsWith("skins/")) {
                var textureManager = Minecraft.getInstance().getTextureManager();
                var blendedHeadLocation = getBlendedHeadLocation(textureLocation);

                // release old texture
                if (ChatHeads.blendedHeadTextures.contains(textureLocation)) {
                    textureManager.release(blendedHeadLocation);
                }

                var blendedHead = extractBlendedHead(image);

                // create texture (logic follows MapTextureManager)
                var device = RenderSystem.getDevice();
                var texture = device.createTexture(() -> "Chat Head of " + textureLocation.getPath(),GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_COPY_DST, GpuFormat.RGBA8_UNORM, blendedHead.getWidth(), blendedHead.getHeight(), 1, 1);
                var sampler = RenderSystem.getSamplerCache().getRepeat(FilterMode.NEAREST);
                var textureResources = new TextureResources(texture, device.createTextureView(texture), sampler);

                // register and upload texture
                textureManager.registerProvider(blendedHeadLocation, new ExternalTextureProvider(textureResources));
                blendedHead.writeToGpuTexture(device.createCommandEncoder(), textureResources.texture());

                ChatHeads.blendedHeadTextures.add(textureLocation);
            }

            return supplier.get();
        };
    }
}
