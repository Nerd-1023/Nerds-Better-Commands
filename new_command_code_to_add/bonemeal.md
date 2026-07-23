# Intended behavior
/bonemeal \<pos>: Simulates a bonemeal item being clicked on the top face of the block

# Notes
/bonemeal does not currently work when running it on a block that's below water.

# Code
```
CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("bonemeal").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))).then((Commands.argument("pos", BlockPosArgument.blockPos()).executes((c) -> {
                ItemStack boneMealStack = Items.BONE_MEAL.getDefaultInstance();
                Level level = c.getSource().getLevel();
                BlockPos pos = BlockPosArgument.getBlockPos(c, "pos");
                if (BoneMealItem.growCrop(boneMealStack, level, pos)) {
                    if (!level.isClientSide()) {
                        boneMealStack.causeUseVibration(c.getSource().getPlayer(), GameEvent.ITEM_INTERACT_FINISH);
                        level.levelEvent(1505, pos, 15);
                    }
                } else {
                    BlockState clickedState = level.getBlockState(pos);
                    boolean solidBlockFace = clickedState.isFaceSturdy(level, pos, Direction.UP);
                    if (solidBlockFace && growWaterPlant(boneMealStack, level, pos, Direction.UP)) {
                        if (!level.isClientSide()) {
                            boneMealStack.causeUseVibration(c.getSource().getPlayer(), GameEvent.ITEM_INTERACT_FINISH);
                            level.levelEvent(1505, pos, 15);
                        }
                    } else {
                        return 0;
                    }
                }
                return 1;
            }))));
        });
```
