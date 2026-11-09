# Changelog

The **topmost `## ` section** of this file is posted to Discord, along with the Fabric, Forge and
NeoForge jars, by the `discord-build` GitHub Action on every push (see README → "Discord build
notifications"). Write the notes for the build you are about to push at the top, under a new
`## ` heading; older sections are kept for history and are not re-posted.

## 2.0.0. — JEI integration

- Added JEI support
- Big performance fix for doll-heavy builds: placed dolls that are standing still are now drawn as
  part of the chunk itself, like ordinary blocks, instead of each one being redrawn every frame. A
  wall of hundreds of dolls costs about as much as a wall of fences. A doll switches back to the
  per-frame renderer only while it needs to move (squeaking, turning toward the compendium camera or
  a laser dot, or because its model is actually animated or gigantic). It looks the same either way.
  The old behaviour can be forced back with `chunk_mesh_dolls=false` in the new client-side
  `config/Pokeblocks/client.properties` (re-read on F3+T).
- Trapping a doll is now an operation! Taking a doll + explosive out of the crafting grid opens a
  Doll Surgery minigame: snip the stitches, tweezer out the stuffing, slide the explosive in (slowly!),
  pack the stuffing back and sew it shut, all without touching the sides. Every bump pulls at the
  stitches; if they rip, the explosive really goes off right where you stand (its own explosion,
  breaking blocks) and the doll is lost. You can back out safely until the explosive is inside.
  Server owners can turn it off (`[trapped] surgery_minigame`); the redstone Crafter can no longer
  trap dolls while it's on.
- Fixed a dedicated-server crash when a doll was popped (it tried to read the doll's texture, which
  only the client has). On a dedicated server popped dolls now drop white and light gray wool.
- Trapped dolls can now be made with other mods' explosives, not just TNT: any modded TNT block works
  automatically, and more items can be added to the `pokeblocks:trap_explosives` item tag. A popped
  doll sets its explosive off as itself (that mod's own blast or effect); vanilla TNT keeps the usual
  blast, and an explosive that does nothing falls back to it. The doll's tooltip names its explosive.
