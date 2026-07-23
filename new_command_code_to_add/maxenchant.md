### Intended behavior:

Tested Minecraft Version: None

* **/maxenchant**                                                       <br>fills the item in your mainhand with the max level of each enchantment.<br>
* **/setfoodlevel \<selector>**                                         <br>fills the item in \<selector>'s mainhand with the max level of each enchantment.<br>
* **/setfoodlevel \<selector> \<max_is_255>**                           <br>fills the item in \<selector>'s mainhand with the max level of each enchantment, or 255 if <max_or_255> is true (see notes for exceptions).<br>

### Notes:

You'll probaby have to pick out the enchantments manually.
<br>
According to the [Minecraft Wiki](https://minecraft.wiki/w/Enchantment#Maximum_effective_values_for_enchantments), these enchantments don't work at 255. Use these max values instead:
<br>Enchantment | Max level
* Loyalty | 127
* Lure | 5 
* Piercing | 127
* Quick charge | 5
* Multishot | Do 2 or 3, it doesn't really break but it's very chaotic

### Enchantment conflicts
Prioritize these:
* Sharpness
* Fortune
* Protection
* Depth Strider
* Mending
* Multishot
* Riptide
* Density
