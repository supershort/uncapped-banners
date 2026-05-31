package uncapped.banners.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import uncapped.banners.UncappedBanners;

@Environment(EnvType.CLIENT)
@Mixin(BannerPatternLayers.class)
public class BannerTooltipMixin {
    @ModifyConstant(method = "addToTooltip", constant = @Constant(intValue = 6))
    private int maxLayers(int original) {
        return UncappedBanners.MAX_LAYERS;
    }
}
