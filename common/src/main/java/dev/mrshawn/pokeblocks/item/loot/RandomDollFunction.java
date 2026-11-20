package dev.mrshawn.pokeblocks.item.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.mrshawn.pokeblocks.PokeblocksLog;
import dev.mrshawn.pokeblocks.item.DollRarity;
import dev.mrshawn.pokeblocks.item.PokeblocksItemData;
import dev.mrshawn.pokeblocks.item.custom.PokedollItem;
import dev.mrshawn.pokeblocks.item.loot.DollLootCandidates.DollCandidate;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.List;
import java.util.Optional;

/**
 * Loot item function {@code pokeblocks:random_doll}: turns a bare {@code pokeblocks:pokedoll} stack into
 * a random doll, written in the canonical {@link PokeblocksItemData} form so it stacks with picked,
 * crafted and chest-found dolls. Stacks of any other item pass through untouched.
 * <pre>
 * { "function": "pokeblocks:random_doll" }                              // the chest-injection distribution
 * { "function": "pokeblocks:random_doll", "rarity": "rare" }
 * { "function": "pokeblocks:random_doll", "group": "archaeology:common" }
 * { "function": "pokeblocks:random_doll", "pokemon": ["applin", "luvdisc"], "shiny_chance": 0.1 }
 * </pre>
 * All parameters are optional; their meaning is documented on {@link DollLootRolls}. A parameter set
 * that leaves nothing to roll (unknown group, unregistered pokemon, excluded dolls) leaves the stack
 * alone and logs one warning per function instance, so a pack author sees the mistake without the
 * server log filling up on every chest.
 */
public class RandomDollFunction extends LootItemConditionalFunction {

	public static final MapCodec<RandomDollFunction> CODEC = RecordCodecBuilder.mapCodec(instance ->
			commonFields(instance).and(instance.group(
					DollLootRolls.RARITY_CODEC.optionalFieldOf("rarity").forGetter(f -> f.rarity),
					Codec.STRING.optionalFieldOf("group").forGetter(f -> f.group),
					Codec.STRING.listOf().optionalFieldOf("pokemon", List.of()).forGetter(f -> f.pokemon),
					Codec.floatRange(0f, 1f).optionalFieldOf("shiny_chance", 0f).forGetter(f -> f.shinyChance)
			)).apply(instance, RandomDollFunction::new));

	private final Optional<DollRarity> rarity;
	private final Optional<String> group;
	private final List<String> pokemon;
	private final float shinyChance;
	// Transient "already complained" latch; see the class docs. Not part of the codec.
	private boolean warnedEmpty;

	public RandomDollFunction(List<LootItemCondition> conditions, Optional<DollRarity> rarity, Optional<String> group,
							  List<String> pokemon, float shinyChance) {
		super(conditions);
		this.rarity = rarity;
		this.group = group;
		this.pokemon = List.copyOf(pokemon);
		this.shinyChance = shinyChance;
	}

	public Optional<DollRarity> rarity() { return rarity; }
	public Optional<String> group() { return group; }
	public List<String> pokemon() { return pokemon; }
	public float shinyChance() { return shinyChance; }

	@Override
	public LootItemFunctionType<RandomDollFunction> getType() {
		return PokeblocksLootRegistry.RANDOM_DOLL.get();
	}

	@Override
	protected ItemStack run(ItemStack stack, LootContext context) {
		if (!(stack.getItem() instanceof PokedollItem)) return stack;

		Optional<DollCandidate> roll = DollLootRolls.rollDoll(context.getRandom(),
				DollLootRolls.dollCandidates(rarity, group, pokemon), shinyChance);
		if (roll.isEmpty()) {
			if (!warnedEmpty) {
				warnedEmpty = true;
				PokeblocksLog.LOGGER.warn("[Pokeblocks] pokeblocks:random_doll (rarity={}, group={}, pokemon={}) matches no doll that may drop from loot; leaving the stack unchanged",
						rarity.map(Enum::name).orElse("any"), group.orElse("default"), pokemon.isEmpty() ? "any" : pokemon);
			}
			return stack;
		}
		PokeblocksItemData.apply(stack, PokeblocksItemData.pokedollTag(roll.get().pokemon(), roll.get().flags()));
		return stack;
	}
}
