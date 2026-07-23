Command ideas are described in more detail in files in the new_command_code_to_add folder. Can sometimes include code.

# Things to add:
Fixes:
* /fillcontainer shouldn't work on all items, and only containers that accept loot.
* /durability shouldn't work on non-tools and things that don't have a max durability

New commands:
* /cooldown (like pearls, diables an item for a set amount of time)
* /dye (dyes a dyeable block like glass or wool, can maybe do something with tags to enable modded blocks, should also be able to change dyed blocks)
* /shoot (shoot a projectile like a fireball or arrow from a player without having to do a ton of weird command stuff)
* /upgrade and /downgrade (does something with tool level like wood to stone to iron, modded compatibility?)
* /givepotion (and similar stuff, gives a potion with an effect, color, duration, etc)
* /maxenchants (enchants an item with max level enchants, can even go to 255, options to disable certain ones like kb or thorns if you don't want them)
* /getingredients (you can put in a recipe and it gives you all the stuff you need, option to give you the crafting table/furnace/other stuff if it's a vanilla table)
* /attack (makes one mob mad at another, for example /attack @s @e[type=enderman] would make all endermen mad at the entity running the command, without needing to use /damage)
* /calm (same as last, but only one argument so /calm @e[type=enderman] would make all endermen stop attacking)
* /air, /burn, and /freeze (sets player air level, fire, and powder snow)
* /abilities (I think there are abilities like flying in player data, this allows these to be set)
* /repeat (similar to /execute, runs the command multiple times, maybe a limit like 100 times or something so you can't lag stuff as badly)
* /smelt (smelts an item as if it's in a furnace or other furnace type, depending on arguments)
* /craft (2 arguments, one chooses a recipe and one says whether it requires a player's items and takes the items)
* /zombify, /cure (zombifies and cures a mob like a piglin or villager, and options to do it instantly or not)
* /portal (generates nether portals and end portals with configurable sizes and dimensions, and end gateways with configurable teleport locations)
* /givealleffects (gives all effects, all positive effects, or all negative effects, at a specified level)
* /pride (builds pride flags out of wool, suggestion from a while ago
* /formattedchat (emojis, formatting)
* /importantmessage (/msg but with a ping sound and colored text)
* /tpto (dimensions, biomes, structures, random with radius and center)
* /kit (lets you save, load, and export inventories as a bunch of text to load later)
* /structure (generates corner structure blocks around an area)
* /ping (says a player's ping to the server)

Done/working on but not in a released update yet:
* /disenchant (removes specified enchantments from held items)
* /bonemeal (just does bonemeal effect at a position)
* /ifrandom (similar to /execute, runs the command only if a random condition is met, so for example if you say /ifrandom 0.25, then it will have a 25% chance to run the command. can be stacked with /repeat, for example /repeat 20 run ifrandom 0.25 run summon sheep will make 20 attempts to summon a sheep with a 25% chance so on average 5 sheep would spawn)

Versions to add:
* 1.12.x (I know 1.12.2 is big for forge but IDK about fabric. Delete this if it wouldn't be worth it)
* 1.13.x (The mod has a lot of features that help datapack creators so it'd make sense to go back to the start of datapacks if possible)
* 1.14.x
* 1.15.x
* 1.16.x
* 1.17.x
* 1.18.x
* 1.19.x
* 1.20.x
* 1.21 - 1.21.4 (I've noticed that my projects tend to get most stats from 1.21 and later)
* 26.3 (Once it comes out)

Loaders to add:
* Forge
* Neoforge
* Quilt
