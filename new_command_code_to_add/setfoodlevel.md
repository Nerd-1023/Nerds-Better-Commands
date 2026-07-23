### Intended behavior:

Tested Minecraft Version: 26.2 

* **/setfoodlevel**                                                     <br>sets your food to full and saturation to full.<br>
* **/setfoodlevel \<selector>**                                         <br>sets \<selector>'s food to full and saturation to full.<br>
* **/setfoodlevel \<selector> \<food_amount>**                          <br>sets \<selector>'s food to \<food_amount> and leaves their saturation alone.<br>
* **/setfoodlevel \<selector> \<food_amount> \<saturation_amount>**     <br>sets \<selector>'s food to \<food_amount> and saturation to \<saturation_amount>.

### Notes:
Currently, everything seems to work except that \<food_amount> and \<saturation_amount> attempt to take the same slot in the command.<br>
This causes **/setfoodlevel \<selector> \<food_amount>** to return an error, and **/setfoodlevel \<selector> \<food_amount> \<saturation_amount>** not to work. We need the saturation amount to be after the food amount, so they don't conflict.

### Code:
```
CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder) Commands.literal("setfoodlevel").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
				c.getSource().getPlayer().getFoodData().setFoodLevel(20);
				c.getSource().getPlayer().getFoodData().setSaturation(20);
				c.getSource().sendSuccess(() -> Component.literal("Set food to full"), false);
				return 1;
			})).then(((RequiredArgumentBuilder)Commands.argument("selector", EntityArgument.player()).executes((c) -> {
				EntityArgument.getPlayer(c, "selector").getFoodData().setFoodLevel(20);
				EntityArgument.getPlayer(c, "selector").getFoodData().setSaturation(20);
				String name = EntityArgument.getPlayer(c, "selector").getName().getString();
				c.getSource().sendSuccess(() -> Component.literal("Set " + name + "'s food to full"), false);
				return 1;
			})).then(((RequiredArgumentBuilder)Commands.argument("food_amount", IntegerArgumentType.integer(0, 20)).executes((c) -> {
				EntityArgument.getPlayer(c, "selector").getFoodData().setFoodLevel(IntegerArgumentType.getInteger(c, "food_amount"));
				String name = EntityArgument.getPlayer(c, "selector").getName().getString();
				c.getSource().sendSuccess(() -> Component.literal("Set " + name + "'s food to " + IntegerArgumentType.getInteger(c, "amount")), false);
				return 1;
			}))).then(((RequiredArgumentBuilder)Commands.argument("saturation_amount", IntegerArgumentType.integer(0, 20)).executes((c) -> {
				EntityArgument.getPlayer(c, "selector").getFoodData().setFoodLevel(IntegerArgumentType.getInteger(c, "food_amount"));
				EntityArgument.getPlayer(c, "selector").getFoodData().setSaturation(IntegerArgumentType.getInteger(c, "saturation_amount"));
				String name = EntityArgument.getPlayer(c, "selector").getName().getString();
				c.getSource().sendSuccess(() -> Component.literal("Set " + name + "'s food to " + IntegerArgumentType.getInteger(c, "amount") + " with " + IntegerArgumentType.getInteger(c, "saturation_amount") + "saturation"), false);
				return 1;
			})))));
		});
```
