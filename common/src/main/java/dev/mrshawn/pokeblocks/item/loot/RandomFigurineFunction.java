package dev.mrshawn.pokeblocks.item.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.mrshawn.pokeblocks.PokeblocksLog;
import dev.mrshawn.pokeblocks.item.DollRarity;
import dev.mrshawn.pokeblocks.item.PokeblocksItemData;
import dev.mrshawn.pokeblocks.item.custom.FigurineItem;
import dev.mrshawn.pokeblocks.item.loot.DollLootCandidates.FigurineCandidate;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.List;
import java.util.Optional;

/**
 * Loot item function {@code pokeblocks:random_figurine}: the figurine twin of {@link RandomDollFunction}.
 * Turns a bare {@code pokeblocks:figurine} stack into a random figurine (canonical
 * {@link PokeblocksItemData#figurineTag} form, no figurine flags); other items pass through untouched.
 * <pre>
 * { "function": "pokeblocks:random_figurine" }
 * { "function": "pokeblocks:random_figurine", "rarity": "epic" }
 * { "function": "pokeblocks:random_figurine", "figurine": ["doncheadle", "a09robert"] }
 * </pre>
 * Only figurines given a tier in {@code doll_rarity.json} can be rolled (same rule as chest injection);
 * see {@link DollLootRolls} for the parameter semantics.
 */
public class RandomFigurineFunction extends LootItemConditionalFunction {

	public static final MapCodec<RandomFigurineFunction> CODEC = RecordCodecBuilder.mapCodec(instance ->
			commonFields(instance).and(instance.group(
					DollLootRolls.RARITY_CODEC.optionalFieldOf("rarity").forGetter(f -> f.rarity),
					Codec.STRING.optionalFieldOf("group").forGetter(f -> f.group),
					Codec.STRING.listOf().optionalFieldOf("figurine", List.of()).forGetter(f -> f.figurines)
			)).apply(instance, RandomFigurineFunction::new));

	private final Optional<DollRarity> rarity;
	private final Optional<String> group;
	private final List<String> figurines;
	private boolean warnedEmpty;

	public RandomFigurineFunction(List<LootItemCondition> conditions, Optional<DollRarity> rarity, Optional<String> group,
								  List<String> figurines) {
		super(conditions);
		this.rarity = rarity;
		this.group = group;
		this.figurines = List.copyOf(figurines);
	}

	public Optional<DollRarity> rarity() { return rarity; }
	public Optional<String> group() { return group; }
	public List<String> figurines() { return figurines; }

	@Override
	public LootItemFunctionType<RandomFigurineFunction> getType() {
		return PokeblocksLootRegistry.RANDOM_FIGURINE.get();
	}

	@Override
	protected ItemStack run(ItemStack stack, LootContext context) {
		if (!(stack.getItem() instanceof FigurineItem)) return stack;

		Optional<FigurineCandidate> roll = DollLootRolls.rollFigurine(context.getRandom(),
				DollLootRolls.figurineCandidates(rarity, group, figurines));
		if (roll.isEmpty()) {
			if (!warnedEmpty) {
				warnedEmpty = true;
				PokeblocksLog.LOGGER.warn("[Pokeblocks] pokeblocks:random_figurine (rarity={}, group={}, figurine={}) matches no figurine that may drop from loot; leaving the stack unchanged",
						rarity.map(Enum::name).orElse("any"), group.orElse("default"), figurines.isEmpty() ? "any" : figurines);
			}
			return stack;
		}
		PokeblocksItemData.apply(stack, PokeblocksItemData.figurineTag(roll.get().figurine(), List.of()));
		return stack;
	}
}
