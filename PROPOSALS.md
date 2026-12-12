# Excessive Utilities fixes for 1.21.1

I split the changes up so you can pick a fix without taking the rest. Click a title for the before-and-after image, or **diff** to see just that change. A few branches touch the same files, so they may need a rebase as fixes land.

[Independent changes](#independent-changes) · [Changes that need a parent](#changes-that-need-a-parent) · [How I tested](review/TESTING.md)

I used Gemini and Codex for the code and write-ups. Each branch passed a local Gradle build. The 86 server tests and 74 unit tests ran on the combined changes. I haven’t tested a full modpack or a live save.

## Independent changes

| Change | Code | 
| --- | --- |
| [Only boost fire damage on entities with Oily](review/drafts/oily.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/86e6218782bbc50557da20a5f7c53767c890c9f0) |
| [Keep the rest of a burn tick when the generator fills up](review/drafts/generator-carry.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d5efa0b46b3b547ad47196f4ea3a007ab93af411) |
| [Keep pipe connections when the next chunk unloads](review/drafts/pipe-border.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/4ae0925a889c8fb9b23944de3458fa1e54235437) |
| [Forget the old Quantum Quarry target when the marker changes](review/drafts/quantum-biome.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/4e762c866769733eaa80f002df770eac5628a8a7) |
| [Skip stone when the Ender Quarry already replaces blocks with stone](review/drafts/quarry-replacement.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/3e5f5240700b1f6ff9273894f26c24934dce066b) |
| [Recognize a fence corner that touches the Ender Quarry](review/drafts/quarry-fences.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/2607c4f52c14198d5a42930c720a4875b45ba216) |
| [Roll back only the Builder's Wand placements that get denied](review/drafts/builders-wand.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/6d214e20f81d621435aa141ff5b467cb06792a03) |
| [Stop transfer nodes using a broken pipe route](review/drafts/route.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ac9290a9c71490f7a2479cb73456a714caf0f39a) |
| [Refresh grid totals when a member starts or stops working](review/drafts/gp-snapshot.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/5de76f1fcaad0f361ee9c45d1df76439406457b0) |
| [Let Angel Blocks snap to the face you click](review/drafts/angel-block.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/66d9cb8d0ad8c981668da71a92a0041a8cabb148) |
| [Skip anvil book merges that add no enchantments](review/drafts/anvil.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/a7a45463f53d1d694858678b4adc2b27ad08d504) |
| [Check headroom before a conveyor lifts an entity](review/drafts/belt.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/cf84cdb87def0bb9f86c4566ff907fdf2abb32b8) |
| [Respect the biome blacklist when setting a Biome Marker](review/drafts/biome-marker.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ace978f8481579822eff9b22476c8d202e633aad) |
| [Remember a Magical Boomerang's flight across chunk reloads](review/drafts/boomerang.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/005d615f03bba6fb479196f6f06b4e7f853792a1) |
| [Split Filing Cabinet drops using the stored item’s stack limit](review/drafts/cabinet-drops.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/2e3e1a56b9d3a3b176122308e42401dd4f80c567) |
| [Use the back textures on both Filing Cabinets](review/drafts/cabinet-model.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/bf27303bc32d1fca3ec58dd024342e50f5f20732) |
| [Show Filing Cabinet contents above the hotbar](review/drafts/cabinet-status.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/50462f0337f28b9e0199be1321305919b7c7e8fb) |
| [Keep each level’s torch, chandelier and muffler positions safe to read](review/drafts/carriers.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ccd4f8f891c1eb4bd8cbf8e05e2842310cd29095) |
| [Make the Chicken Wing Ring catch falls reliably on servers](review/drafts/chicken-ring.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0b2833a57585784762f5bdd34c964d23e82beec1) |
| [Keep Depths stalactites out of the Ancient City area](review/drafts/city.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/753ab8ab151c99ce898c86bf166becde07496358) |
| [Show the Redstone Clock as off when powered](review/drafts/clock.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/466d3cab940684df6096d312950990a634aa9537) |
| [Turn the Ender Collector model upside down when facing down](review/drafts/collector-face.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/97d8d3caba63a0a9abd521796e5c4383b61a441a) |
| [Leave the uncollected part of a stack on the ground](review/drafts/collector-pickup.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d421db82108561151125a5191d72bd9f348d3a1c) |
| [Use the crosshair to pick which Ender Collector shows its range](review/drafts/collector-render.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/f06dc2ba53df064e9bb23e9098d68376f240a52c) |
| [Look up colored coal fuels without walking every color](review/drafts/colored-coal.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/deb3ead90641e747fb34ac85486ddb7fbf5de232) |
| [Let the Compound Bow draw without arrows](review/drafts/compound-bow.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/9b756363631da27e903692c5f325ad27de3454ba) |
| [Add the two missing English config labels](review/drafts/config-labels.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/214978f6df035f439826fc70bdc178695c259346) |
| [Stop using a block’s inventory once the block is gone](review/drafts/container-range.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/eba5eefc6335d9ec44a1ac9b157d721573625bf6) |
| [Keep Opinium Cores spinning smoothly in older worlds](review/drafts/core-render.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/a1253b34343f083e6c412fee75f3e3d13f09209b) |
| [Handle empty slots and invalid pulls in the Creative Chest](review/drafts/creative-chest.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/579f7cc75e5abb42c25da2a7d4427cc64fbd5618) |
| [Don’t load a blank mimic into Creative Harvest](review/drafts/creative-harvest.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0cc19339188f0e92ba1de6f0fa9f9fedac949e06) |
| [Fix missing faces on the Creative Chest](review/drafts/creative-model.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/f6402d6481169df3e9818b1e82daf720b74bf24a) |
| [Skip neighbors that can’t accept energy](review/drafts/creative-power.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8db0ee764f4941eae0e29c48bbc21275331aaf43) |
| [Keep Crusher progress with the recipe that earned it](review/drafts/crusher-work.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/013f63f081aa48c417ce5fd9cd71f099284be262) |
| [Avoid creating curse data just to check a mob](review/drafts/curse.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/6c66bdb96a59c514f698d87a396d06cdd34a04a8) |
| [Let Blackout Curtains block the full light level](review/drafts/curtain.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/03ba7f22ab48bd291e49a2e4c9b0305a5de60f6b) |
| [Give the Deep Dark portal a safe return when its destination is gone](review/drafts/depths-return.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/344f26cb7fdc017ad4b82e2698f14e28b4dbef80) |
| [Stop the arrival vines when they hit a block](review/drafts/depths-vines.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/db2e6ce08b2de48bd86d8067cba9b06fde296124) |
| [Keep one failed break from disabling the Destruction Wand](review/drafts/destruction-wand.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/57042a1a024da3518fc94842ddcc0eea96156326) |
| [Keep crafting leftovers in slots after the Division Sigil](review/drafts/division-crafting.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/16993745205ce79e24d042955952f43b30f1bbde) |
| [Award the Division Sigil guide steps when the rituals succeed](review/drafts/division-sigil.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ec9168127c17fb015aeafd5d89757679b2cc2733) |
| [Spend a Drop of Evil when converting earth or a spawner](review/drafts/drop-of-evil.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8e765302ca912b7c292a7b3212c7feec884fcf80) |
| [Show fluid and capacity on drums and their item tooltips](review/drafts/drum-info.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/5eea087e2210965809505e9f1b6acf3261e1d2d2) |
| [Match drum hitboxes to the two model sizes](review/drafts/drum-shape.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/85982be9097632a0c510c9ba63436afb84a9d9ea) |
| [Let empty drums stack with freshly crafted ones](review/drafts/drum-stack.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/44ddeecfd235c741aaaf429cb8a3e1c8d61b5cac) |
| [Include colored building blocks in the common dyed item tags](review/drafts/dyed-tags.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/18d290fb81468299453d0468165d0b36f76eddf5) |
| [Keep Cursed Earth fire from replacing a neighbor’s cover](review/drafts/earth-fire.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/17ed3f957f2ef48ffab212a3c6603399c15997a9) |
| [Check the space above Cursed Earth before spawning a mob](review/drafts/earth-spawn.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0d31bde720cadee0ec0a1fb39de7b60dbe4eb330) |
| [Count bookshelves as soon as an Enchanter loads](review/drafts/enchanter-work.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/76e5a0bd7c305b34aaea093ed04c6d6b501264ce) |
| [Put a limit on nested filters and refresh matches when tags reload](review/drafts/filter-cache.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/b0efd2796651a463e14900acf75f44d144912b4d) |
| [Keep filter toggles in sync when editing from the offhand](review/drafts/filter-menu.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/bebed5fb81ceed06cc2813605820bb2b9a2714db) |
| [Give both unfinished transfer filters block and item models](review/drafts/filter-models.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/29cefdbbb5c13f35df971ee10e0f938ce11a2dda) |
| [Follow diagonal branches when felling a tree with the Fire Axe](review/drafts/fire-axe.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/269692965cf64b72d32f697a022671df3f1fa52b) |
| [Drop a flat transfer node once, on the face it was using](review/drafts/flat-drops.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/2694d90b351ed4bca2368efb7aa63187578bb8aa) |
| [Apply the filter in a flat node before moving anything](review/drafts/flat-filter.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/cf5cd6a8e2f4bc02db0c4b1f075a4c680c12c886) |
| [Light flat transfer nodes from the face they're attached to](review/drafts/flat-light.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/007d4cb71bab8604ed89ebd4f6abd96f6299f331) |
| [Reuse a flat node’s source handler for the current tick](review/drafts/flat-source.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e5c6836f2bc2b8c2a035da9bba73b904b05acb00) |
| [Make the fluid bar tooltip translatable](review/drafts/fluid-bar.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/84d59d4fa46851379a5d506e8e98fdc934711bdb) |
| [Keep Ender Frequency receivers registered while their chunks are asleep](review/drafts/frequency.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/86175ba62e60280f42a862b319e11bba83b10630) |
| [Allow one Ender Frequency item per upgrade slot](review/drafts/frequency-limit.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ea6110b0f658d6c9e6d30eb5f269306242b2c826) |
| [Correct the time units in the Frosty Generator recipe comments](review/drafts/frosty.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/627de17b177db6c6c09e888ad6a9f82972a1644a) |
| [Return the bucket when a furnace generator burns lava](review/drafts/fuel-bucket.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/05dd56c98fc6704a2b66ca457d86752a25aa334b) |
| [Keep the rest of an overclocked fuel burst when the buffer fills](review/drafts/fuel-burst.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/75117a1215f6a0e6a34ab46f4fb2dcefcf6aec44) |
| [Keep ordinary fuel out of generator upgrade slots](review/drafts/fuel-menu.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/fe31176a64276a2a518abce39fcffbb05e233fbc) |
| [Reset furnace progress when the smelting recipe changes](review/drafts/furnace.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/7aee274b054c3d726340ab855937a24ee6b37868) |
| [Return the Glass Cutter without skipping later crafting slots](review/drafts/glass-cutter.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0c16257494d5f6fa4c65c8dd0097068c6286129c) |
| [Use online player names first in grid commands](review/drafts/gp-command.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ffa7027f0e2123e785306d0084fd6f8668d9e7a4) |
| [Use the same number format for GP sources and drains](review/drafts/gp-format.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/18f267031e5e5b2b918d65e302bcbeb19c21a878) |
| [Reuse the crosshair target for the GP display](review/drafts/gp-hit.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/b7fc0fd74759d66e256c14cf36b66d944cbe2c91) |
| [Show Grid Power when looking at nodes and generators](review/drafts/gp-hud.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/f739e451566984fc0323ccc35de1298cb7b94ca5) |
| [Show a machine's GP draw in Jade](review/drafts/gp-jade.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/c513be02c1e91127a960032de45fd6e3f8556bf6) |
| [Clear the GP readout when leaving a world](review/drafts/gp-logout.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/7af547bb38a0ae13b677678768da2286428229ca) |
| [Let Greek Fire relight after the fire cooldown](review/drafts/greek-fire.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e99ebe4b89474418db6bceaa23936dda0d154909) |
| [Guard the Deep Dark damage timer when the interval is zero](review/drafts/grue.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d0c466e57ece2eb4bdc0ae41db108c6a910f6330) |
| [Only charge health when the Healing Axe does something](review/drafts/healing-axe.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/563dda0b84f18e8d9b99c3ed4511811d9247b81b) |
| [Open the Bag of Holding with the same slots on both sides](review/drafts/holding-bag.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/a0aedfe5822b7d5b592975b0baba23236945be8f) |
| [Save FE changes while a machine is idle](review/drafts/idle-energy.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/38191277851423041baf3a388a918b3e87923c05) |
| [Refresh world interaction lookups when recipes change](review/drafts/interaction-cache.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/3da03a6b5b5355027a2f62c99ee45f47647490bf) |
| [Keep the Mechanical User and Miner cooldown from going negative](review/drafts/interactor-clock.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/024992172433147b921d209d5773e148d26179e6) |
| [Read the redstone signal when placing a Mechanical User or Miner](review/drafts/interactor-signal.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/3771227183c3e4c8ffeae024cbf160d6767a34a0) |
| [Use consistent number separators in Jade storage counts](review/drafts/jade-numbers.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/033b1e168531e3f048a32832a3cae00452b5ece6) |
| [Show the Crusher's secondary output chance as a percentage in JEI](review/drafts/jei-crusher.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/eaf4f061cc6859c0a392235d055f7999ff4d556e) |
| [Make room for energy and time on the JEI Enchanter page](review/drafts/jei-enchanter.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/7e4e8e20f2c86e4a529c77cea855a6470e99a660) |
| [Stop large generator fuel totals from overflowing in JEI](review/drafts/jei-energy.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/7691221ecd1f89836d2d9e70b3fe0e1fc3a5e273) |
| [Only check potions when listing Potion Generator fuels in JEI](review/drafts/jei-potion.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8290e8ab06a0b5c5b5e922f1291cdf37a956d69d) |
| [Keep the QED recipe timer inside its JEI panel](review/drafts/jei-qed.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/1434f01dbbaf3a9d5b4b51a9a39ae393f344da46) |
| [Give JEI the Resonator recipe ID](review/drafts/jei-resonator.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/5b07b9ed5350fe8a53da219ab509bb8bbacb6728) |
| [Tell JEI the actual size of shaped crafting recipes](review/drafts/jei-shaped.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/bca3a519afd929ce3256b6b715e66c581cf1ca42) |
| [Match partially used Division Sigils in JEI recipes](review/drafts/jei-sigil.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/26022895396896f72e38a8edeb242efd63102ccf) |
| [Protect the shared jump key map in singleplayer](review/drafts/key-map.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0a82fc2210c1412b14f8498df724320134952104) |
| [Reset the jump key on disconnect](review/drafts/key-reset.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/9441c10aeb831315a848d78233571978e790dd60) |
| [Stop the Redstone Lantern from hiding adjacent faces](review/drafts/lantern.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/fd9dc56f7a250af4751fa28a038436bf76f92b0c) |
| [Check that a lassoed mob fits before letting it out](review/drafts/lasso.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/19a1d9aa172faf87d844a15ce8b13a105488ccdf) |
| [Let the Last Villager drop an emerald every five loaded minutes](review/drafts/last-villager.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/af451a0b7672f6fd362e9688ca6b3a70e07520bd) |
| [Keep Ender Lilies from duplicating when they teleport](review/drafts/lily.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d836e9f6926044b62c326e3fda30619da60ee1b6) |
| [Check the actual fluid ingredient in mixed fuel recipes](review/drafts/liquid-fuel.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/14ac03ffcc42c85f9a9922095d68c8072dd04676) |
| [Play the heart animation when Love starts](review/drafts/love.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/c5332c3a00f812aedbce2ff732b09788b899347a) |
| [Reject invalid machine slot clicks on the client](review/drafts/machine-menu.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/9fc1374442b0542b09ae29228ff3a0a0955ea9c8) |
| [Reroll enchantments once per Magical Apple](review/drafts/magical-apple.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/c96848088eea6178e21ed7b7d56f27caa753a8fd) |
| [Check Magmatic Generator inputs against loaded fuel recipes](review/drafts/magmatic.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/cf69a1ccd2a3b71c00c3b15a0057532200693220) |
| [Stop a Manual Mill when the player leaves](review/drafts/manual-mill.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/2c6645a98fa58ea944070b7f9f28d63a6e88a906) |
| [Reuse the positions that mills check every tick](review/drafts/mill-positions.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/13a2dc6b893b61a9520f34f95a858fcb6bed2781) |
| [Check the Last Millennium destination before starting the trip](review/drafts/millennium-entry.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/db5db40e0e7e2091c91a7371c1ac8220f483f180) |
| [Handle a missing return dimension in the Last Millennium](review/drafts/millennium-return.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/64109ed59b8c99ea0277a6b7acfaa2c3fb9d3d75) |
| [Keep the unused Kikoku sheath out of the block atlas](review/drafts/mipmaps.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/fcac29f49718b703b200c657b76cb7fe125b59cb) |
| [Let Moon Stone ore drop its nighttime loot after the first night](review/drafts/moon-ore.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/82ee757dd9d90198c27b87c5dfcecdd961ad65b7) |
| [Count a successful transfer even when a creative buffer stays full](review/drafts/node-output.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/794f7b88ff089646749df0e074b7837440ac255d) |
| [Let Red Orchids grow and be harvested underground](review/drafts/orchid.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/942f70040997e58b4b9fc4004b6ce68b5da168c0) |
| [Skip sections that can’t grow Red Orchids](review/drafts/orchid-worldgen.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/1d84308f5ac70cf7ba810cf348ec05f65050e552) |
| [Keep lamps lit when repainting them](review/drafts/paintbrush.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8a015292c14806cba0ebca0294c3e5f8d1e21b3c) |
| [Read the panel type from the placed block](review/drafts/panels.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/184c36046d6e48d4f38c3ba272e98384e23db103) |
| [Release the Peaceful Table’s fake player when its level unloads](review/drafts/peaceful.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/fc74302fa5a283cf410a65cf13183529d060be37) |
| [Leave sound pitch alone until the server config is ready](review/drafts/pitch.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ba87a8a0f8a95bf025ccf3696b6c332876086c68) |
| [Remove 19 crafting recipes for unfinished items](review/drafts/placeholders.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/4d27ee8e02cd1237748d3d0a752a5a2d17f66ffc) |
| [Keep an Ender Porcupine from forwarding a request back into itself](review/drafts/porcupine.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/746e03413fb2f7412dabce82945a9dd11e09f9ae) |
| [Show the Ender Porcupine's area when you look at it](review/drafts/porcupine-render.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/c8754ee5fb4c065e6fd10c1f1d0c3d014dca7221) |
| [Reject bottles with no potion in the Potion Generator](review/drafts/potion-fuel.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/221235041bd07d8d89e33b7e4135f3402b3e6cd5) |
| [Register item model properties during client setup](review/drafts/properties.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/c5de2e64724d2ee999d2dcd5e17f848a3ef65ebd) |
| [Draw the actual range of Magnum Torches and Chandeliers](review/drafts/protection-overlay.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/690729cadbebcb59c16d1e0a160844866c7c2763) |
| [Explain what the Ender-Thermic Pump is used for](review/drafts/pump.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/eb1e2d5c7da91d357e1238128aaa98eb93a20319) |
| [Remove effects before the active effect list starts ticking](review/drafts/purging.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/607eae733481b7614e3130ae1536c8f482b85c27) |
| [Check the QED inputs again before each craft](review/drafts/qed-crafting.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/282d1a186e2f81134e9fa1659381f894fd81b79e) |
| [Count nearby crystals when the QED first starts](review/drafts/qed-crystals.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0c1d6ba1d2ef84f23054054d6850b6d74ea50513) |
| [Expose the QED inventory to item pipes](review/drafts/qed-handler.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e70bcdf6bc719eaa7bc722350bf279d555fef3a4) |
| [Drop the Quantum Quarry’s contents when it breaks](review/drafts/quantum-drop.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e04e798a96cf83af0d55740c580e6ea0c3bd0e2c) |
| [Charge the Quantum Quarry for each block it mines](review/drafts/quantum-mining.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ef3ca81b69f3cd358eeafb108b606643a748f2cb) |
| [Reject ambiguous Ender Marker layouts](review/drafts/quarry-boundaries.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d7698b4563a1c10182b6d25bf7a26356f84e47d6) |
| [Keep the drops a neighboring inventory refuses](review/drafts/quarry-buffer.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/05eba37b2c50538dd5b77a4b4461cfc5657b4af4) |
| [Use sided interaction results for Ender Quarry clicks](review/drafts/quarry-click.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/82bf59bfd77326aacd142aa32e41a4db7b5f03ab) |
| [Reuse the Ender Quarry’s six output lookups](review/drafts/quarry-handlers.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8447d455ce8fdcf07a39c3b14a9bebee44506db2) |
| [Keep partial Ender Quarry work across a reload](review/drafts/quarry-progress.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/b43406994f02506e6740682fa114b1d3cba1dc00) |
| [Stop Ender Quarry upgrades from following a loop of parents](review/drafts/quarry-upgrades.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8f2589fde7cbbfa3a474515419732b6827e245e7) |
| [Show which generators are actually helping the Rainbow Generator](review/drafts/rainbow-network.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d08417ec2a63b25f548f2e2cad6a5aacde6888ee) |
| [Keep Rainbow Generator rays visible at the edge of the screen](review/drafts/rainbow-render.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/887bfa86b74bd30dfea6354b8e149c6f0de5054c) |
| [Mark both Rainbow Generator slabs as pickaxe blocks](review/drafts/rainbow-slabs.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e4de7598301ca36b3050d5c9c5a52aa20bdd05d3) |
| [Write the Resonator owner once](review/drafts/resonator-save.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/17af42abed9e34bd12f0f90a215915d9ae5a2f31) |
| [Pause the Resonator when its output is blocked](review/drafts/resonator-work.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/aeab035ee1dcdd578aedd37c59403cdbffdc51ee) |
| [Keep a retrieval node in retrieval mode after reload](review/drafts/retrieval.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/362d03706cc488e3c7b5ad310d0f0746333fd9c4) |
| [Keep both halves of a crop together when using the Reversing Hoe](review/drafts/reversing-hoe.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/308e0e6affd05d1a0da87a27b919e7b3d7b34f80) |
| [Refresh inversion enemy weights when the data map changes](review/drafts/ritual-weight.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/6de21e707c870bef16298a505981a5c217b91c1e) |
| [Give the Lux Saber an inventory model](review/drafts/saber-model.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/bb87657e0472dfbb24d7d1c466186c0bf7976596) |
| [Print one Portable Scanner readout per mob](review/drafts/scanner.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/239c9f1c6cbc90a56d1a12262b2ef9cc8824a823) |
| [Mark the Scanner block as unfinished](review/drafts/scanner-tag.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/81dd5707e5b6bb8389d937039c2866d3b1310adf) |
| [Trigger Second Chance on an actual death](review/drafts/second-chance.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e256e3a90ff243404e30d90c78e3e8395fa06c5c) |
| [Use the sickle's enchantments for nearby drops](review/drafts/sickle.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/4f6bd01fe55ad978a6dad0a6bd2472b1fd906b91) |
| [Reuse one recipe during a machine tick](review/drafts/simple-work.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/9039d5042dcb79a6bd5148a72180ad7abfae88d2) |
| [Stop checking biomes once the Magical Snow Globe is ready](review/drafts/snow-globe.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d854fa547ada274fc1286fb8f26b557debb667a3) |
| [Reapply Soul Fragment health changes on respawn](review/drafts/soul-debt.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/1d71796f2ace8b742786ae664fd72b2e57ea6901) |
| [Keep Soul Rend recovery consistent across reloads](review/drafts/soul-rend.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/630ab5a302ed5b4045bae6a34a761a3d9e121542) |
| [Stop spare Flying Squid Rings from stacking their boost](review/drafts/squid-ring.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/45692250a365234a917df8b5edaa43c9109d316e) |
| [Send fewer updates while a dropped Sun Crystal charges](review/drafts/sun-crystal.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e8538af67a67c3da0db2905da41e8069aa62984d) |
| [Add a fully charged Sun Crystal to the creative tab](review/drafts/sun-tab.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/5d909be16c79cca4e9b96b10a5d9fe658be1e414) |
| [Reuse the four squares in the Tesseract animation](review/drafts/tesseract.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8a271b36cea354af565e3e9ba4ea860c629e42b7) |
| [Clear the installed filter when emptying a Trash Can](review/drafts/trash-clear.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d5c818201f11511ca843dca4b97828b926d89fa5) |
| [Don’t let the Energy Trash Can accept a negative amount](review/drafts/trash-energy.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/78c1023af7ad1d3211746bf6ec7e88458006cebe) |
| [Check the Trash Can’s filter before taking a stack from the menu](review/drafts/trash-filter.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/84214a727deaff04b1866d2bc3615d84b252168e) |
| [Give the Trash Chest a chest-sized outline](review/drafts/trash-shape.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/068057ca78d2946f29cf0f66c1a6e99897109c54) |
| [Keep the Unstable Ingot timer running on the cursor](review/drafts/unstable-ingot.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/aa1ec596199fefe048566f5257aeb63990687676) |
| [Respect unbreakable blocks when the Mechanical User left-clicks](review/drafts/user-break.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d5b13977ef846b53e2ca3eb0836b487d7394c91d) |
| [Skip the Warden’s Wake drop if the Warden is already gone](review/drafts/wardens-wake.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/32a1005a6ba7dfa2d7a8a3b0c9f865152d604e24) |
| [Water farmland directly and handle single clicks from fake players](review/drafts/watering-can.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8dae3beb6cc08f72885e289312ac1df6136aa0a7) |
| [Match the Wind Mill’s output to the guide during storms](review/drafts/wind.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/069b0de5a9c1231a1c56508808ace0b10344008a) |
| [Skip empty space when looking for wireless FE receivers](review/drafts/wireless.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/2f736d7f0c3d18637fddccdd4716d9cdf8ff89a8) |

## Changes that need a parent

The parent column links to the change that needs to land first. The diff only shows what the child adds.

| Change | Code | Parent |
| --- | --- | --- |
| [Keep Angel Ring wings and flight in sync when swapping rings](review/drafts/angel-ring.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/13546cf154c79beb9f7808f4f4c4cdc96ac938c1) | [gp-format](review/drafts/gp-format.md) |
| [Keep pipes off the back of a transfer node](review/drafts/backplate.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/1a29d67509da59af6601d65cea838c3b8df76e5b) | [pipe-border](review/drafts/pipe-border.md) |
| [Save fluid a flat node couldn’t deliver or put back](review/drafts/flat-fluids.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/94ac0b019a7577facbf98d793f9434ab6de83047) | [flat-filter](review/drafts/flat-filter.md) |
| [Keep items when a flat node’s target changes its mind](review/drafts/flat-items.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/f7bd238d0a68b7fc4fba3ec1567d58a95d386e9e) | [flat-drops](review/drafts/flat-drops.md) |
| [Check grid power before an upgraded generator takes fuel](review/drafts/generator-grid.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/910fd1333dd64118766e2d35f5ff1a827efae351) | [gp-idle](review/drafts/gp-idle.md) |
| [Remove idle blocks from the grid’s active lists](review/drafts/gp-idle.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/149457c5530f644e4a8f4f267cd497101f1dc258) | [gp-snapshot](review/drafts/gp-snapshot.md) |
| [Count a held ring once even when its charge changes](review/drafts/gp-rings.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/08110bab355021e96ead8e97cd9329cd15db01f2) | [gp-format](review/drafts/gp-format.md) |
| [Skip unloaded blocks during transfer node interactions](review/drafts/node-chunks.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/6617783332ca2fdadb040e82643bdab30a4e54a8) | [interaction-cache](review/drafts/interaction-cache.md) |
| [Count a transfer node’s GP before the next machine runs](review/drafts/node-gp.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/3dc763d1b8d6d3bcf4cf3a035b96c5704e7e407f) | [gp-idle](review/drafts/gp-idle.md) |
| [Handle transfer nodes disappearing while their menus open](review/drafts/node-menu.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d9ae4788bf6d649234463a270b7c0dc874b4775b) | [flat-filter](review/drafts/flat-filter.md) |
| [Show total GP usage at the top of the Power Manager readout](review/drafts/power-manager.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/409ce0e0a97d5699ee084caa64ad35810f681634) | [gp-format](review/drafts/gp-format.md) |
| [Start at the first Ender Quarry block and resume long scans safely](review/drafts/quarry-mining.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/9afa98b38bf1a51110e209d7a4d756d6da7ccf15) | [quarry-replacement](review/drafts/quarry-replacement.md) |
| [Format Red Coal's GP cost like the other grid entries](review/drafts/red-coal.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d480ede6896eb9b12ab52253be56b8d15d83381c) | [gp-format](review/drafts/gp-format.md) |
| [Skip blocked and unbreakable targets in wand previews](review/drafts/wand-preview.md) | [diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/a06c56713c3f9de1867b85f279327842bd90cde2) | [builders-wand](review/drafts/builders-wand.md) |
