# AI-generated asset replacement checklist

Every asset in this repository that was AI-generated and should be remade by a person. Tick the box
when the human-made replacement is in. Each entry links to the file that is in place now, and texture
entries show a preview.

**Confidence**

- **Confirmed**: the file is written by an AI-authored generator script in `tools/`.
- **Likely**: no generator, but the file was added with a feature built in an AI coding session and
  has no other source.

> **Before replacing anything:** the generator scripts rewrite their output every time they run.
> Once you replace a script's files, delete the script, or take the replaced files out of it, so a
> later run doesn't overwrite your art. The scripts are listed in each section.

All paths below are under `common/src/main/resources/assets/pokeblocks/` unless noted.

---

## 1. Textures

### Item textures

| Generator | Confidence |
|---|---|
| [`tools/gen_compendium_assets.py`](../tools/gen_compendium_assets.py) (compendium books) | Confirmed |
| [`tools/gen_phone_assets.py`](../tools/gen_phone_assets.py) (phone) | Confirmed |
| none (laser pointer) | Likely |

- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/item/compendium_texture.png" width="32" alt=""> [`textures/item/compendium_texture.png`](../common/src/main/resources/assets/pokeblocks/textures/item/compendium_texture.png): Doll Compendium book, 16×16
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/item/figurine_compendium_texture.png" width="32" alt=""> [`textures/item/figurine_compendium_texture.png`](../common/src/main/resources/assets/pokeblocks/textures/item/figurine_compendium_texture.png): Figurine Compendium book, 16×16
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/item/pokedoll_phone.png" width="32" alt=""> [`textures/item/pokedoll_phone.png`](../common/src/main/resources/assets/pokeblocks/textures/item/pokedoll_phone.png): Pokedoll Phone, idle, 16×16
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/item/pokedoll_phone_on.png" width="32" alt=""> [`textures/item/pokedoll_phone_on.png`](../common/src/main/resources/assets/pokeblocks/textures/item/pokedoll_phone_on.png): Pokedoll Phone, ringing (lit screen), 16×16
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/item/laser_pointer_texture.png" width="32" alt=""> [`textures/item/laser_pointer_texture.png`](../common/src/main/resources/assets/pokeblocks/textures/item/laser_pointer_texture.png): Laser Pointer, 16×16 *(Likely)*

### GUI textures: Compendium screens

Generator: [`tools/gen_compendium_assets.py`](../tools/gen_compendium_assets.py). Confirmed.

The `.png.mcmeta` files next to `panel`, `slot`, `search_field` and `chip` are only nine-slice
settings (border width). Keep them, and update the border value if the new art's border differs.

- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/compendium/book_spread.png" width="128" alt=""> [`textures/gui/compendium/book_spread.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/compendium/book_spread.png): open-book detail background, 256×180. Keep the page areas at the same x/y; the detail screen lays text out against them.
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/panel.png" width="48" alt=""> [`textures/gui/sprites/compendium/panel.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/panel.png): wood/parchment window panel, 48×48 nine-slice ([mcmeta](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/panel.png.mcmeta))
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/slot.png" width="32" alt=""> [`textures/gui/sprites/compendium/slot.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/slot.png): entry slot, 24×24 nine-slice ([mcmeta](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/slot.png.mcmeta))
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/search_field.png" width="32" alt=""> [`textures/gui/sprites/compendium/search_field.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/search_field.png): search box, 16×14 nine-slice ([mcmeta](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/search_field.png.mcmeta))
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/chip.png" width="32" alt=""> [`textures/gui/sprites/compendium/chip.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/chip.png): filter/variant chip button ([mcmeta](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/chip.png.mcmeta))
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/chip_highlighted.png" width="32" alt=""> [`textures/gui/sprites/compendium/chip_highlighted.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/chip_highlighted.png): chip, hovered ([mcmeta](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/chip_highlighted.png.mcmeta))
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/close.png" width="32" alt=""> [`textures/gui/sprites/compendium/close.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/close.png): close button
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/close_highlighted.png" width="32" alt=""> [`textures/gui/sprites/compendium/close_highlighted.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/close_highlighted.png): close button, hovered
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/page_backward.png" width="36" alt=""> [`textures/gui/sprites/compendium/page_backward.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/page_backward.png): previous-page arrow, 18×11
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/page_backward_highlighted.png" width="36" alt=""> [`textures/gui/sprites/compendium/page_backward_highlighted.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/page_backward_highlighted.png): previous-page arrow, hovered
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/page_forward.png" width="36" alt=""> [`textures/gui/sprites/compendium/page_forward.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/page_forward.png): next-page arrow, 18×11
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/page_forward_highlighted.png" width="36" alt=""> [`textures/gui/sprites/compendium/page_forward_highlighted.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/page_forward_highlighted.png): next-page arrow, hovered
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/tab.png" width="48" alt=""> [`textures/gui/sprites/compendium/tab.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/tab.png): section bookmark tab, 30×24
- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/tab_highlighted.png" width="48" alt=""> [`textures/gui/sprites/compendium/tab_highlighted.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/sprites/compendium/tab_highlighted.png): section tab, hovered

### GUI textures: Phone call screen

Generator: [`tools/gen_phone_assets.py`](../tools/gen_phone_assets.py). Confirmed.

- [ ] <img src="../common/src/main/resources/assets/pokeblocks/textures/gui/phone/portrait_ring.png" width="64" alt=""> [`textures/gui/phone/portrait_ring.png`](../common/src/main/resources/assets/pokeblocks/textures/gui/phone/portrait_ring.png): ring drawn around the caller's doll on the Incoming Call screen

---

## 2. Models

- [ ] [`blockstates/dig_site.json`](../common/src/main/resources/assets/pokeblocks/blockstates/dig_site.json) and the four stage models below: Dig Site block (phone quest) *(Likely)*. Only the shapes are AI-made; they use vanilla `dirt`, `coarse_dirt` and `mud` textures.
  - [ ] [`models/block/dig_site_stage0.json`](../common/src/main/resources/assets/pokeblocks/models/block/dig_site_stage0.json)
  - [ ] [`models/block/dig_site_stage1.json`](../common/src/main/resources/assets/pokeblocks/models/block/dig_site_stage1.json)
  - [ ] [`models/block/dig_site_stage2.json`](../common/src/main/resources/assets/pokeblocks/models/block/dig_site_stage2.json)
  - [ ] [`models/block/dig_site_stage3.json`](../common/src/main/resources/assets/pokeblocks/models/block/dig_site_stage3.json)

The item models for the textures above
([`compendium.json`](../common/src/main/resources/assets/pokeblocks/models/item/compendium.json),
[`figurine_compendium.json`](../common/src/main/resources/assets/pokeblocks/models/item/figurine_compendium.json),
[`pokedoll_phone.json`](../common/src/main/resources/assets/pokeblocks/models/item/pokedoll_phone.json),
[`pokedoll_phone_on.json`](../common/src/main/resources/assets/pokeblocks/models/item/pokedoll_phone_on.json),
[`laser_pointer.json`](../common/src/main/resources/assets/pokeblocks/models/item/laser_pointer.json))
are standard `item/generated` boilerplate. They need no remake unless a texture is renamed.

---

## 3. Sounds

Generator: [`tools/gen_phone_assets.py`](../tools/gen_phone_assets.py), synthesized with ffmpeg. Confirmed.

- [ ] [`sounds/phone_buzz.ogg`](../common/src/main/resources/assets/pokeblocks/sounds/phone_buzz.ogg): Pokedoll Phone vibration buzz (registered in [`sounds.json`](../common/src/main/resources/assets/pokeblocks/sounds.json))

---

## 4. Visuals drawn in code

These visuals have no texture file; Java draws them. Replacing them means adding real textures and
changing the renderer to draw them. *(Likely)*

- [ ] [`DollSurgeryScreen.java`](../common/src/main/java/dev/mrshawn/pokeblocks/client/screen/DollSurgeryScreen.java): the whole surgery minigame (patient doll, stitches, stuffing, tools, sewing line), drawn with about 25 `fill()` calls
- [ ] [`LaserDotRenderer.java`](../common/src/main/java/dev/mrshawn/pokeblocks/client/renderer/entity/LaserDotRenderer.java): the laser pointer's beam and dot

---

## 5. In-game text

### Language file: [`lang/en_us.json`](../common/src/main/resources/assets/pokeblocks/lang/en_us.json)

*(Likely: all of these were written with the features they belong to.)*

- [ ] **Doll surgery** (22 strings): screen title, labels, the 5 step instructions, reactions, success and failure lines. [Lines 52–73](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L52-L73)
- [ ] **Pokedoll Phone and Dig Site**: item and block names [lines 35, 37](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L35-L37); tooltips [lines 42–45](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L42-L45); call screen [lines 47–51](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L47-L51); chat messages [lines 75–88](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L75-L88); buzz subtitle [line 113](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L113)
- [ ] **Compendium**: Figurine Compendium name [line 33](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L33); book tooltips [lines 93–94](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L93-L94); screen text (search, paging, filters, locked/undiscovered messages, default descriptions) [lines 96–110](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L96-L110)
- [ ] **Laser Pointer and incomplete-feature tooltip**: item name [line 34](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L34); "⚠ Incomplete Feature" tooltip [lines 90–91](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L90-L91)
- [ ] **Walking figurine and figurine doll**: entity name [line 10](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L10); figurine-doll tooltips [lines 39–40](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L39-L40)
- [ ] **Trapped doll death message**: "%1$s hugged a trapped Pokedoll a moment too long". [Line 115](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L115)
- [ ] **JEI recipe descriptions** (throwable, trapped, gigantic doll, phone, laser dye). [Lines 117–121](../common/src/main/resources/assets/pokeblocks/lang/en_us.json#L117-L121)

### Figurine descriptions: [`figurine_descriptions.json`](../common/src/main/resources/assets/pokeblocks/figurine_descriptions.json)

- [ ] `doncheadle`: "The original figurine — and still the finest on the shelf." [Line 2](../common/src/main/resources/assets/pokeblocks/figurine_descriptions.json#L2) *(Likely; the `airuhsea` line is human-written)*

---

## 6. Documentation (not shipped in the jar)

These are AI-written but never reach players. Rewrite them or keep them; it's your call.

- [ ] [`wiki/Home.md`](../wiki/Home.md)
- [ ] [`wiki/Commands.md`](../wiki/Commands.md)
- [ ] [`wiki/Compendiums.md`](../wiki/Compendiums.md)
- [ ] [`wiki/Configuration.md`](../wiki/Configuration.md)
- [ ] [`wiki/Custom-Content-Packs.md`](../wiki/Custom-Content-Packs.md)
- [ ] [`wiki/Pokedoll-Phone.md`](../wiki/Pokedoll-Phone.md)
- [ ] [`wiki/Resource-Packs.md`](../wiki/Resource-Packs.md)
- [ ] [`PROJECT_REVIEW.md`](../PROJECT_REVIEW.md)
- [ ] [`UPDATE_ASSUMPTIONS.md`](../UPDATE_ASSUMPTIONS.md)
- [ ] [`GECKOLIB_TO_VANILLA_REPORT.md`](../GECKOLIB_TO_VANILLA_REPORT.md)
- [ ] [`tools/README.md`](../tools/README.md)
- [ ] [`CHANGELOG.md`](../CHANGELOG.md) (only the AI-written entries)

---

## For reference: no action needed

**Edited by AI, but the original is human-made.** Only lines were removed and nothing was added, so
no remake is needed:

- [`geo/block/eiscue_head_pile_1.geo.json`](../common/src/main/resources/assets/pokeblocks/geo/block/eiscue_head_pile_1.geo.json): stray geometry was stripped from stage 1 of the Eiscue head pile.

**Human-made.** These were added through the doll uploader or in early commits, with nothing
pointing to AI:

- All doll and figurine models, textures and animations (`geo/block/`, `textures/block/`, `animations/block/`)
- [`sounds/pokedoll_squeak.ogg`](../common/src/main/resources/assets/pokeblocks/sounds/pokedoll_squeak.ogg)
- Coin, egg, voucher, raid and summer item textures, and the `pokeblock_*` blocks
- `missing_decoration` (it reuses the trophy model)
