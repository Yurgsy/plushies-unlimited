# Changelog

The **topmost `## ` section** of this file is posted to Discord, along with the Fabric, Forge and
NeoForge jars, by the `discord-build` GitHub Action on every push (see README → "Discord build
notifications"). Write the notes for the build you are about to push at the top, under a new
`## ` heading; older sections are kept for history and are not re-posted.

## 2.0.0 — The rewrite

Pokeblocks has been rebuilt from the ground up. Everything below is new since 1.5.0.

**Loaders**
- Runs on Fabric, Forge and NeoForge for Minecraft 1.21.1 (needs GeckoLib).
- Fabric worlds from 1.5.0 convert automatically, so your old dolls, figurines and items keep working.

**New dolls and figurines**
- 24 new dolls: Applin, Bellibolt, Browt, Chikorita, Combee (male and female), Cubone, Cutiefly,
  Dunsparce, Gecqua, Gible, Hoppip, Kabuto, Kabutops, Koffing, Miltank, Mudkip, Pichu (plus
  spiky-eared), Piplup, Pombon, Scolipede, Sinistea (antique and phony), Skiploom, Substitute and
  Totodile.
- 4 new figurines: amongsans1015 (plus a Devoured variant), strawberr1shake, torchmarrow and zackghast.

**Dolls**
- Every doll has a rarity, from Common to Legendary, shown by its name colour. Shiny and gigantic
  dolls rank higher. Dolls turn up in chest loot, weighted by rarity.
- Right-click a doll to squeak and squish it. Squeeze too fast and it pops into wool, or sometimes
  a Substitute doll. Wax it with honeycomb to keep it safe.
- Wear dolls on your head, including Curios (NeoForge) and Trinkets (Fabric) head slots.
- Dolls rotate in 16 steps, can be waterlogged, and have hitboxes that match their models.

**New features**
- **Compendiums:** craftable Doll and Figurine Compendiums track every variant you have found.
- **Pokedoll Phone:** craft one around a doll. That doll calls now and then to ask you to dig up
  a doll it lost nearby.
- **Throwable dolls:** craft a doll with a snowball and throw it. It lands as a placed doll, or on
  the head of whoever it hits. Dispensers can throw them too.
- **Trapped dolls:** pack an explosive into a doll (TNT or another mod's explosive) through the
  Doll Surgery minigame, without touching the sides. Pop the doll to set it off, or throw it onto
  a player for a 10-second countdown.
- **Figurine companions:** shear a placed figurine out of its box and it comes to life. Gift it a
  legendary doll to tame it, and it follows you and fights for you. Honeycomb turns it into a
  poseable figurine doll.
- **JEI:** every doll variant and all the custom recipes show up in JEI.

**Servers and modpacks**
- Add your own dolls, figurines and decorations with resource packs. The server builds one pack and
  sends it to players, self-hosted or from a URL. Players whose mod is a little out of date still
  see dolls added in newer versions.
- Rarities, loot chances, names and descriptions live in `config/Pokeblocks/` and reload without
  a restart. Commands are all under `/pokeblocks`.
- Datapacks can drop dolls and figurines: `pokeblocks:random_doll` and `pokeblocks:random_figurine`
  loot functions, plus a `pokeblocks:doll` item predicate for matching them.
- Big performance boost for doll-heavy builds: dolls that are standing still are drawn as part of
  the chunk, like ordinary blocks, so a wall of hundreds of dolls costs about as much as a wall of
  fences. Turn it off with `chunk_mesh_dolls=false` in `config/Pokeblocks/client.properties`.
- Less flickering where two faces of a doll or figurine model overlap.

**License**
- Pokeblocks is now licensed under CC BY-NC-SA 4.0 (code and assets).
