package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.client.event.TravellersClientEvents;
import twilightforest.init.TFAttributeModifiers;
import twilightforest.init.TFDataAttachments;
import twilightforest.init.TFDataComponents;
import twilightforest.init.TFSounds;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.item.EnderBowItem;
import twilightforest.item.IceBowItem;
import twilightforest.item.SeekerBowItem;
import twilightforest.item.TripleBowItem;
import twilightforest.network.GogglesZoomPacket;

@Mixin(AbstractClientPlayer.class)
abstract class AbstractClientPlayerMixin {

	@ModifyReturnValue(
		method = "getFieldOfViewModifier(ZF)F",
		at = @At(
			value = "RETURN",
			ordinal = 1
		),
		allow = 1
	)
	private float tf$getFieldOfViewModifier(
		float original,
		@Local(argsOnly = true, name = "effectScale") float effectScale,
		@Local(name = "modifier") float modifier
	) {
		Player player = (AbstractClientPlayer) (Object) this;
		float newFovModifier = original;

		if (player.isUsingItem()) {
			Item useItem = player.getUseItem().getItem();
			if (useItem instanceof TripleBowItem || useItem instanceof EnderBowItem || useItem instanceof IceBowItem || useItem instanceof SeekerBowItem) {
				float f = player.getTicksUsingItem() / 20.0F;
				f = f > 1.0F ? 1.0F : f * f;
				newFovModifier = (float) Mth.lerp(Minecraft.getInstance().options.fovEffectScale().get(), 1.0F, (modifier * (1.0F - f * 0.15F)));
			}
		}

		AttributeInstance attributeInstance = player.getAttributes().getInstance(Attributes.MOVEMENT_SPEED);
		if (attributeInstance == null)
			return original;
		AttributeModifier straightAheadModifier = attributeInstance.getModifier(TFAttributeModifiers.STRAIGHT_AHEAD_ATTRIBUTE_MODIFIER_LOCATION);
		if (straightAheadModifier == null || straightAheadModifier.amount() == 0)
			return original;
		float walkingSpeed = player.getAbilities().getWalkingSpeed();
		if (walkingSpeed == 0)
			return original;
		float speed = (float) attributeInstance.getValue();
		float speedWithoutModifier = speed / (1.0F + (float) straightAheadModifier.amount());
		float ratio = (speedWithoutModifier / walkingSpeed + 1.0F) / (speed / walkingSpeed + 1.0F);
		newFovModifier = newFovModifier + effectScale * modifier * (ratio - 1.0F);

		if (!(player instanceof LocalPlayer localPlayer))
			return original;
		boolean wasUsingZoom = player.getAttachedOrCreate(TFDataAttachments.IS_USING_GOGGLES_ZOOM_MODIFIER);
		ItemStack headStack = player.getItemBySlot(EquipmentSlot.HEAD);
		Float zoomModifier = headStack.get(TFDataComponents.ZOOM_ABILITY_MODIFIER.value());
		boolean isUsingZoom = TravellersClientEvents.isZoomKeyHeld(player) && TravellersModifiersManager.isModifierActive(player, headStack, TravellersModifiersManager.ZOOM_ABILITY) && zoomModifier != null;
		if (isUsingZoom)
			newFovModifier = newFovModifier * zoomModifier;
		if (isUsingZoom == wasUsingZoom)
			return newFovModifier;
		player.setAttached(TFDataAttachments.IS_USING_GOGGLES_ZOOM_MODIFIER, isUsingZoom);
		player.playSound(isUsingZoom ? TFSounds.GOGGLES_ZOOM_IN.value() : TFSounds.GOGGLES_ZOOM_OUT.value());
		localPlayer.connection.send(new ServerboundCustomPayloadPacket(new GogglesZoomPacket(isUsingZoom, player.getUUID())));

		return newFovModifier;
	}
}
