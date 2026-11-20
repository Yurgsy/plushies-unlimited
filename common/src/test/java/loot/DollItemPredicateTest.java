package loot;

import dev.mrshawn.pokeblocks.item.PokeblocksItemData;
import dev.mrshawn.pokeblocks.item.loot.DollItemPredicate;
import dev.mrshawn.pokeblocks.pokemon.ModelFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/** Match / no-match semantics of the {@code pokeblocks:doll} item sub-predicate. */
class DollItemPredicateTest {

	private static final Set<ModelFlag> NONE = EnumSet.noneOf(ModelFlag.class);

	@BeforeAll
	static void setUp() throws Exception {
		LootTestSupport.setUp();
	}

	private static DollItemPredicate predicate(List<String> pokemon, Set<ModelFlag> flags, Set<ModelFlag> forbidden, List<String> figurine) {
		return new DollItemPredicate(Optional.ofNullable(pokemon), flags, forbidden, Optional.ofNullable(figurine));
	}

	@Test
	void pokemonListMatchesCaseInsensitively() {
		DollItemPredicate applin = predicate(List.of("Applin", "luvdisc"), Set.of(), Set.of(), null);
		assertTrue(applin.matchesDoll("applin", NONE));
		assertTrue(applin.matchesDoll("luvdisc", EnumSet.of(ModelFlag.SHINY)));
		assertFalse(applin.matchesDoll("substitute", NONE));
	}

	@Test
	void requiredAndForbiddenFlags() {
		DollItemPredicate shinyNotGigantic = predicate(null, EnumSet.of(ModelFlag.SHINY), EnumSet.of(ModelFlag.GIGANTIC), null);
		assertTrue(shinyNotGigantic.matchesDoll("applin", EnumSet.of(ModelFlag.SHINY)));
		assertTrue(shinyNotGigantic.matchesDoll("applin", EnumSet.of(ModelFlag.SHINY, ModelFlag.POSED)), "extra flags are allowed");
		assertFalse(shinyNotGigantic.matchesDoll("applin", NONE), "required flag missing");
		assertFalse(shinyNotGigantic.matchesDoll("applin", EnumSet.of(ModelFlag.SHINY, ModelFlag.GIGANTIC)), "forbidden flag present");

		DollItemPredicate anyDoll = predicate(null, Set.of(), Set.of(), null);
		assertTrue(anyDoll.matchesDoll("anything", NONE));
		assertTrue(anyDoll.matchesFigurine("doncheadle", NONE), "with neither list, figurines match too");
	}

	@Test
	void figurineListAndKindSeparation() {
		DollItemPredicate figurineOnly = predicate(null, Set.of(), Set.of(), List.of("doncheadle"));
		assertTrue(figurineOnly.matchesFigurine("doncheadle", NONE));
		assertFalse(figurineOnly.matchesFigurine("a09robert", NONE));
		assertFalse(figurineOnly.matchesDoll("applin", NONE), "a figurine-only predicate never matches a doll");

		DollItemPredicate dollOnly = predicate(List.of("applin"), Set.of(), Set.of(), null);
		assertFalse(dollOnly.matchesFigurine("doncheadle", NONE), "a pokemon-only predicate never matches a figurine");

		DollItemPredicate both = predicate(List.of("applin"), Set.of(), Set.of(), List.of("doncheadle"));
		assertTrue(both.matchesDoll("applin", NONE));
		assertTrue(both.matchesFigurine("doncheadle", NONE));
		assertFalse(both.matchesDoll("doncheadle", NONE), "lists are per kind, not pooled");
	}

	@Test
	void nonDollStacksNeverMatch() {
		DollItemPredicate anyDoll = predicate(null, Set.of(), Set.of(), null);
		assertFalse(anyDoll.matches(new ItemStack(Items.STICK)));

		// Even a stack carrying a doll-shaped component: the item itself has to be a pokedoll/figurine.
		ItemStack disguised = new ItemStack(Items.STICK);
		PokeblocksItemData.apply(disguised, PokeblocksItemData.pokedollTag("applin", EnumSet.of(ModelFlag.SHINY)));
		assertFalse(anyDoll.matches(disguised));
		assertFalse(anyDoll.matches(ItemStack.EMPTY));
	}
}
