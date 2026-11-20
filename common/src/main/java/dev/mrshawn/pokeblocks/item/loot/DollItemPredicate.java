package dev.mrshawn.pokeblocks.item.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.mrshawn.pokeblocks.constants.ModSettings;
import dev.mrshawn.pokeblocks.item.PokeblocksItemData;
import dev.mrshawn.pokeblocks.item.custom.FigurineItem;
import dev.mrshawn.pokeblocks.item.custom.PokedollItem;
import dev.mrshawn.pokeblocks.pokemon.ModelFlag;
import net.minecraft.advancements.critereon.ItemSubPredicate;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;

/**
 * Item sub-predicate {@code pokeblocks:doll}: matches pokedoll (and figurine) stacks by what they are,
 * for advancement criteria, loot conditions and anything else that takes an {@code ItemPredicate}.
 * <pre>
 * "predicates": { "pokeblocks:doll": { "pokemon": ["applin"], "flags": ["shiny"] } }
 * "predicates": { "pokeblocks:doll": { "forbidden_flags": ["gigantic"] } }
 * "predicates": { "pokeblocks:doll": { "figurine": ["doncheadle"] } }
 * </pre>
 * <ul>
 *   <li>{@code pokemon} / {@code figurine} — optional name lists. A pokedoll stack is considered when
 *       {@code pokemon} is given or neither list is; a figurine stack when {@code figurine} is given or
 *       neither list is. Names are matched case-insensitively against the registry keys.</li>
 *   <li>{@code flags} — every listed flag must be set on the stack.</li>
 *   <li>{@code forbidden_flags} — none of the listed flags may be set.</li>
 * </ul>
 * Flags are read through {@link PokeblocksItemData}, so a stack is matched by its stored component, not
 * by its display name; a bare pokedoll with no component reads as the default pokemon, exactly as the
 * item itself treats it.
 */
public record DollItemPredicate(Optional<List<String>> pokemon, Set<ModelFlag> flags, Set<ModelFlag> forbiddenFlags,
								Optional<List<String>> figurine) implements ItemSubPredicate {

	public static final Codec<DollItemPredicate> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			Codec.STRING.listOf().optionalFieldOf("pokemon").forGetter(DollItemPredicate::pokemon),
			DollLootRolls.FLAG_SET_CODEC.optionalFieldOf("flags", Set.of()).forGetter(DollItemPredicate::flags),
			DollLootRolls.FLAG_SET_CODEC.optionalFieldOf("forbidden_flags", Set.of()).forGetter(DollItemPredicate::forbiddenFlags),
			Codec.STRING.listOf().optionalFieldOf("figurine").forGetter(DollItemPredicate::figurine)
	).apply(instance, DollItemPredicate::new));

	@Override
	public boolean matches(ItemStack stack) {
		if (stack.getItem() instanceof PokedollItem) {
			return matchesDoll(PokeblocksItemData.readString(stack, PokeblocksItemData.KEY_POKEMON, ModSettings.DEFAULT_POKEMON),
					PokeblocksItemData.readActiveFlags(stack));
		}
		if (stack.getItem() instanceof FigurineItem) {
			return matchesFigurine(PokeblocksItemData.readString(stack, PokeblocksItemData.KEY_FIGURINE, ModSettings.DEFAULT_FIGURINE),
					PokeblocksItemData.readActiveFlags(stack));
		}
		return false;
	}

	/** Whether a pokedoll of this species with these active flags matches; see the class docs. */
	public boolean matchesDoll(String pokemonName, Set<ModelFlag> activeFlags) {
		if (pokemon.isEmpty() && figurine.isPresent()) return false;
		if (pokemon.isPresent() && !containsIgnoreCase(pokemon.get(), pokemonName)) return false;
		return matchesFlags(activeFlags);
	}

	/** Whether a figurine with this id and these active doll flags matches; see the class docs. */
	public boolean matchesFigurine(String figurineName, Set<ModelFlag> activeFlags) {
		if (figurine.isEmpty() && pokemon.isPresent()) return false;
		if (figurine.isPresent() && !containsIgnoreCase(figurine.get(), figurineName)) return false;
		return matchesFlags(activeFlags);
	}

	private boolean matchesFlags(Set<ModelFlag> activeFlags) {
		if (!activeFlags.containsAll(flags)) return false;
		for (ModelFlag forbidden : forbiddenFlags) {
			if (activeFlags.contains(forbidden)) return false;
		}
		return true;
	}

	private static boolean containsIgnoreCase(List<String> names, String name) {
		String wanted = name.toLowerCase(Locale.ROOT);
		for (String candidate : names) {
			if (candidate.toLowerCase(Locale.ROOT).equals(wanted)) return true;
		}
		return false;
	}
}
