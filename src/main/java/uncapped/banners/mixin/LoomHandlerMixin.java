package uncapped.banners.mixin;

import net.minecraft.world.inventory.LoomMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import uncapped.banners.UncappedBanners;

@Mixin(LoomMenu.class)
public class LoomHandlerMixin {
    @ModifyConstant(method = "slotsChanged", constant = @Constant(intValue = 6))
    private int maxLayers(int original) {
        return UncappedBanners.MAX_LAYERS;
    }
}
