# SWEAT NATION

A RuneLite plugin for clans and groups of friends. Everyone with the plugin shares a RuneLite party, which gives you a live member map, rally calls, group lobbies, a team HUD and a shared activity log. The plugin is in Norwegian by default and can be switched to English in the settings.



!\[The panel](docs/preview.png)
!\[The live map](docs/kart.png)

## Features

* **Norwegian / English:** Choose "Språk / Language" at the top of the settings. The panel, map, overlays, chat messages and log switch right away.
* **Live map:** Turn it on or off in the Map tab. When it is on, you share your position with your group and see the other members on the world map with a name tag. When it is off, you are hidden and don't see the others. Each player chooses their own marker icon (a rose or a drop), which is how the others see them. 
* **Clan group:** When you join your clan chat in game, you join your clan's own SWEAT NATION group. Each clan gets its own group based on the clan name, and an optional clan secret. Players without a clan, or friends across clans, can create a group and share the code instead.
* **Rohirrim!:** Call the group to your position, or right-click the world map and choose "Rohirrim!". Everyone hears the rally call, sees a banner on the map, an arrow and the distance, and can answer "Rohirrim!".
* **Fastest teleport:** During a rally, the panel shows the teleports that get you closest, based on the transport data from Shortest Path. Items you own and the runes for teleport spells glow orange in the bank, equipment and inventory. Spells on your current spellbook are included, and the rune pouch, combination runes, elemental staves and tomes are counted.
* **Groups and lobbies:** Sign up for 40+ multiplayer activities, or create your own group. A search field under the categories searches the selected category ("All" searches everything). Each group gets a lobby with roles, adjustable group size and a 30-second ready check.
* **Team HUD:** Shows HP, prayer and special attack energy for your group, or for clan members near you outside a group. When someone uses a special attack, their weapon icon pulses. The size and distances can be set in the settings. Optionally (off by default), stat boosts and timed buffs are shown as small icons under each player, with a clock. Timed buffs are read from RuneLite's Timers \& Buffs plugin.
* **Activity log:** Shows what members do: boss kills, player kills, loot, clues, quests, achievement diary tier completions, levels, pets, collection log entries and deaths. The log resets every day at 04:00 local time, so a new day is a new sweat.
* **Deaths:** A skull marks where a member died on the world map.
* **Vipps/loot split:** One player starts a split, the others join. Loot is counted automatically at GE price, and the panel shows each person's share and who pays whom. The summary can be copied.
* **Discord:** Add your clan's Discord invite in the settings to get a button that opens it. Only discord.gg and discord.com links are accepted.

## Privacy

* Positions, stats and events are only shared with the members of your RuneLite party, through RuneLite's own party service. Nothing is sent to any other server.
* The live map can be turned off at any time, and then your position is not shared.

## Installing

Open RuneLite → the wrench icon → **Plugin Hub** → search for **SWEAT NATION** → Install.

## Credits

* Teleport data is derived from [Shortest Path](https://github.com/Skretzo/shortest-path) by Skretzo, BSD 2-Clause License. See `NOTICE.md` and `LICENSE-shortest-path`.

## License

BSD 2-Clause, see `LICENSE`.

