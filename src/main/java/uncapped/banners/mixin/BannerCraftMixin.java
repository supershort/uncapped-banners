package uncapped.banners.mixin;

import net.minecraft.world.item.crafting.BannerDuplicateRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import uncapped.banners.UncappedBanners;

@Mixin(BannerDuplicateRecipe.class)
public class BannerCraftMixin {
    @ModifyConstant(
            method = "matches(Lnet/minecraft/world/item/crafting/CraftingInput;Lnet/minecraft/world/level/Level;)Z",
            constant = @Constant(intValue = 6)
    )
    private int maxLayersMatches(int original) {
        return UncappedBanners.MAX_LAYERS;
    }

    @ModifyConstant(
            method = "assemble(Lnet/minecraft/world/item/crafting/CraftingInput;Lnet/minecraft/core/HolderLookup$Provider;)Lnet/minecraft/world/item/ItemStack;",
            constant = @Constant(intValue = 6)
    )
    private int maxLayersAssemble(int original) {
        return UncappedBanners.MAX_LAYERS;
    }
}
