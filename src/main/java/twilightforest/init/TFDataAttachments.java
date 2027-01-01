package twilightforest.init;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.nbt.CompoundTag;
import twilightforest.TwilightForestMod;
import twilightforest.components.entity.*;
import twilightforest.components.item.OreScannerComponent;

public class TFDataAttachments {

	public static final AttachmentType<Boolean> FEATHER_FAN = AttachmentRegistry.<Boolean>builder().initializer(() -> false).persistent(Codec.BOOL).buildAndRegister(TwilightForestMod.prefix("feather_fan_falling"));
	public static final AttachmentType<PotionFlaskTrackingAttachment> FLASK_DOSES = AttachmentRegistry.<PotionFlaskTrackingAttachment>builder().initializer(() -> new PotionFlaskTrackingAttachment()).persistent(PotionFlaskTrackingAttachment.CODEC).buildAndRegister(TwilightForestMod.prefix("flask_doses"));
	public static final AttachmentType<FortificationShieldAttachment> FORTIFICATION_SHIELDS = AttachmentRegistry.<FortificationShieldAttachment>builder().initializer(FortificationShieldAttachment::new).persistent(FortificationShieldAttachment.CODEC).buildAndRegister(TwilightForestMod.prefix("fortification_shields"));
	public static final AttachmentType<GiantPickaxeMiningAttachment> GIANT_PICKAXE_MINING = AttachmentRegistry.<GiantPickaxeMiningAttachment>builder().initializer(GiantPickaxeMiningAttachment::new).buildAndRegister(TwilightForestMod.prefix("giant_pickaxe_mining"));
	public static final AttachmentType<OreScannerComponent> ORE_SCANNER = AttachmentRegistry.<OreScannerComponent>builder().initializer(OreScannerComponent::getEmpty).persistent(OreScannerComponent.CODEC).buildAndRegister(TwilightForestMod.prefix("ore_scanner"));
	public static final AttachmentType<YetiThrowAttachment> YETI_THROWING = AttachmentRegistry.<YetiThrowAttachment>builder().initializer(YetiThrowAttachment::new).buildAndRegister(TwilightForestMod.prefix("yeti_throwing"));
	public static final AttachmentType<MultiplayerInclusivityAttachment> MULTIPLAYER_FIGHT = AttachmentRegistry.<MultiplayerInclusivityAttachment>builder().initializer(MultiplayerInclusivityAttachment::new).buildAndRegister(TwilightForestMod.prefix("multiplayer_fight"));
	public static final AttachmentType<TFPortalAttachment> TF_PORTAL_COOLDOWN = AttachmentRegistry.<TFPortalAttachment>builder().initializer(TFPortalAttachment::new).buildAndRegister(TwilightForestMod.prefix("tf_portal_cooldown"));
	public static final AttachmentType<CompoundTag> FABRIC_CHARM_DATA = AttachmentRegistry.<CompoundTag>builder().initializer(CompoundTag::new).persistent(CompoundTag.CODEC).copyOnDeath().buildAndRegister(TwilightForestMod.prefix("charm_data"));

	public static void register() {
		TwilightForestMod.LOGGER.info("Registering AttachmentType(s)");
	}
}
