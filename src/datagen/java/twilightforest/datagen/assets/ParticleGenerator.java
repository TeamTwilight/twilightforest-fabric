package twilightforest.datagen.assets;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import twilightforest.TFCommon;
import twilightforest.datagen.fabric.ParticleDescriptionProvider;
import twilightforest.init.TFParticleType;

import java.util.Iterator;

public class ParticleGenerator extends ParticleDescriptionProvider {

	public ParticleGenerator(PackOutput output) {
		super(output);
	}

	@Override
	protected void addDescriptions() {
		this.spriteSet(TFParticleType.ANNIHILATE.value(), TFCommon.prefix("annihilate_particle"));
		this.spriteSet(TFParticleType.CLOUD_PUFF.value(), Identifier.withDefaultNamespace("generic"), 8, true);
		this.spriteSet(TFParticleType.DIM_FLAME.value(), TFCommon.prefix("dim_flame"));
		this.spriteSet(TFParticleType.DOUBLE_JUMP.value(), Identifier.withDefaultNamespace("generic"), 8, true);
		this.spriteSet(TFParticleType.DRYING_RACK.value(), Identifier.withDefaultNamespace("generic"), 8, true);
		this.spriteSet(TFParticleType.EXTENDED_SNOW_WARNING.value(), TFCommon.prefix("snow"), 4, false);
		this.spriteSet(TFParticleType.FALLEN_LEAF.value(), TFCommon.prefix("fallen_leaf"));
		this.spriteSet(TFParticleType.FIREFLY.value(), TFCommon.prefix("firefly"));
		this.spriteSet(TFParticleType.GHAST_TRAP.value(), Identifier.withDefaultNamespace("generic"), 8, true);
		this.spriteSet(TFParticleType.HUGE_SMOKE.value(), Identifier.withDefaultNamespace("generic"), 8, true);
		this.spriteSet(TFParticleType.ICE_BEAM.value(), TFCommon.prefix("snow"), 4, false);
		this.spriteSet(TFParticleType.LARGE_FLAME.value(), Identifier.withDefaultNamespace("flame"));
		this.spriteSet(TFParticleType.LEAF_RUNE.value(), () -> new Iterator<>() {
			private int counter = 0;

			@Override
			public boolean hasNext() {
				return this.counter < 26;
			}

			@Override
			public Identifier next() {
				Identifier texture = Identifier.withDefaultNamespace("sga_" + Character.toString('a' + this.counter));
				this.counter++;
				return texture;
			}
		});
		this.spriteSet(TFParticleType.LOG_CORE_PARTICLE.value(), TFCommon.prefix("log_core"));
		this.spriteSet(TFParticleType.OMINOUS_FLAME.value(), TFCommon.prefix("ominous_flame"));
		this.spriteSet(TFParticleType.PARTICLE_SPAWNER_FIREFLY.value(), TFCommon.prefix("firefly"));
		this.spriteSet(TFParticleType.PERFECT_DODGE.value(), Identifier.withDefaultNamespace("generic"), 8, true);
		this.spriteSet(TFParticleType.PROTECTION.value(), Identifier.withDefaultNamespace("glint"));
		this.spriteSet(TFParticleType.SNOW.value(), TFCommon.prefix("snow"), 4, false);
		this.spriteSet(TFParticleType.SNOW_GUARDIAN.value(), TFCommon.prefix("snow"), 4, false);
		this.spriteSet(TFParticleType.SNOW_WARNING.value(), TFCommon.prefix("snow"), 4, false);
		this.spriteSet(TFParticleType.SORTING_PARTICLE.value(), TFCommon.prefix("log_core"));
		this.spriteSet(TFParticleType.TRANSFORMATION_PARTICLE.value(), TFCommon.prefix("log_core"));
		this.spriteSet(TFParticleType.WANDERING_FIREFLY.value(), TFCommon.prefix("firefly"));
		this.spriteSet(TFParticleType.MAGIC_EFFECT.value(), Identifier.withDefaultNamespace("effect"), 8, true);
		this.spriteSet(TFParticleType.ANGRY_LICH.value(), Identifier.withDefaultNamespace("angry"));
		this.spriteSet(TFParticleType.TWILIGHT_ORB.value(), TFCommon.prefix("twilight_orb"));
		this.spriteSet(TFParticleType.SHIELD_BREAK.value(), TFCommon.prefix("shield_break"));
	}
}
