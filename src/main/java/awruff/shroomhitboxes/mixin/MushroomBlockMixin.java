package awruff.shroomhitboxes.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.level.block.MushroomBlock;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MushroomBlock.class)
public class MushroomBlockMixin {
	@ModifyReturnValue(method = "getShape", at = @At("RETURN"))
	private VoxelShape setNormal(VoxelShape original) {
		return Shapes.block();
	}
}