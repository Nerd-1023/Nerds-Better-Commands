package name.bettercommands;

import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.ResourceKeyArgument;
import net.minecraft.commands.arguments.coordinates.Vec3Argument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.item.component.SeededContainerLoot;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Function;

import static java.lang.Integer.min;

public class CommandRegister {

    public static void registerCommands() {


        // Explode command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("explode").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                Level var2 = c.getSource().getLevel();
                if (var2 instanceof ServerLevel level) {
                    c.getSource().getLevel().explode(c.getSource().getEntity(), Explosion.getDefaultDamageSource(c.getSource().getLevel(), c.getSource().getEntity()), null, ((CommandSourceStack) c.getSource()).getPosition().x, ((CommandSourceStack) c.getSource()).getPosition().y, ((CommandSourceStack) c.getSource()).getPosition().z, 4, false, Level.ExplosionInteraction.TNT);
                    c.getSource().sendSuccess(() -> Component.literal("Exploded with power 4."), false);
                }
                return 1;
            })).then((Commands.argument("power", IntegerArgumentType.integer()).executes((c) -> {
                Level var2 = c.getSource().getLevel();
                if (var2 instanceof ServerLevel level) {
                    c.getSource().getLevel().explode(c.getSource().getEntity(), Explosion.getDefaultDamageSource(c.getSource().getLevel(), c.getSource().getEntity()), null, ((CommandSourceStack) c.getSource()).getPosition().x, ((CommandSourceStack) c.getSource()).getPosition().y, ((CommandSourceStack) c.getSource()).getPosition().z, min(IntegerArgumentType.getInteger(c, "power"), 127), false, Level.ExplosionInteraction.TNT);
                    c.getSource().sendSuccess(() -> Component.literal("Exploded with power " + Integer.toString(min(IntegerArgumentType.getInteger(c, "power"), 127))), false);
                }
                return 1;
            })).then((Commands.argument("pos", Vec3Argument.vec3()).executes((c) -> {
                Level var2 = c.getSource().getLevel();
                if (var2 instanceof ServerLevel level) {
                    c.getSource().getLevel().explode(c.getSource().getEntity(), Explosion.getDefaultDamageSource(c.getSource().getLevel(), c.getSource().getEntity()), null, Vec3Argument.getVec3(c, "pos").x, Vec3Argument.getVec3(c, "pos").y, Vec3Argument.getVec3(c, "pos").z, min(IntegerArgumentType.getInteger(c, "power"), 127), false, Level.ExplosionInteraction.TNT);
                    c.getSource().sendSuccess(() -> Component.literal("Exploded with power " + Integer.toString(min(IntegerArgumentType.getInteger(c, "power"), 127))), false);
                }
                return 1;
            })).then((Commands.argument("fire", BoolArgumentType.bool()).executes((c) -> {
                Level var2 = c.getSource().getLevel();
                if (var2 instanceof ServerLevel level) {
                    c.getSource().getLevel().explode(c.getSource().getEntity(), Explosion.getDefaultDamageSource(c.getSource().getLevel(), c.getSource().getEntity()), null, Vec3Argument.getVec3(c, "pos").x, Vec3Argument.getVec3(c, "pos").y, Vec3Argument.getVec3(c, "pos").z, min(IntegerArgumentType.getInteger(c, "power"), 127), BoolArgumentType.getBool(c, "fire"), Level.ExplosionInteraction.TNT);
                    c.getSource().sendSuccess(() -> Component.literal("Exploded with power " + Integer.toString(min(IntegerArgumentType.getInteger(c, "power"), 127))), false);
                }
                return 1;
            }))))));
        });

        // Name command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("name").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                c.getSource().getEntity().getWeaponItem().set(DataComponents.ITEM_NAME, Component.nullToEmpty(c.getSource().getEntity().getWeaponItem().getItem().getDefaultInstance().getItemName().getString()));
                c.getSource().sendSuccess(() -> Component.literal("Reset the item's name"), false);

                return 1;
            })).then((Commands.argument("selector", EntityArgument.player()).executes((c) -> {
                EntityArgument.getPlayer(c, "selector").getWeaponItem().set(DataComponents.ITEM_NAME, Component.nullToEmpty(c.getSource().getEntity().getWeaponItem().getItem().getDefaultInstance().getItemName().getString()));
                c.getSource().sendSuccess(() -> Component.literal("Reset the item's name"), false);
                return 1;
            })).then((Commands.argument("name", StringArgumentType.string()).executes((c) -> {
                EntityArgument.getPlayer(c, "selector").getWeaponItem().set(DataComponents.ITEM_NAME, Component.nullToEmpty(StringArgumentType.getString(c, "name")));
                c.getSource().sendSuccess(() -> Component.literal("Set the item's name to " + StringArgumentType.getString(c, "name")), false);
                return 1;
            })))));
        });

        // Durability command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("durability").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                c.getSource().getEntity().getWeaponItem().setDamageValue(0);
                c.getSource().sendSuccess(() -> Component.literal("Healed the item to max"), false);
                return 1;
            })).then((Commands.argument("selector", EntityArgument.player()).executes((c) -> {
                EntityArgument.getPlayer(c, "selector").getWeaponItem().setDamageValue(0);
                c.getSource().sendSuccess(() -> Component.literal("Healed the item to max"), false);
                return 1;
            })).then((Commands.argument("amount", IntegerArgumentType.integer()).executes((c) -> {
                EntityArgument.getPlayer(c, "selector").getWeaponItem().setDamageValue(Math.clamp(EntityArgument.getPlayer(c, "selector").getWeaponItem().getDamageValue() - IntegerArgumentType.getInteger(c, "amount"), 0, EntityArgument.getPlayer(c, "selector").getWeaponItem().getMaxDamage()));
                c.getSource().sendSuccess(() -> Component.literal("Increased the item's durability by " + IntegerArgumentType.getInteger(c, "amount")), false);
                return 1;
            })).then((Commands.argument("fixed", BoolArgumentType.bool()).executes((c) -> {

                if(BoolArgumentType.getBool(c, "fixed")) {
                    EntityArgument.getPlayer(c, "selector").getWeaponItem().setDamageValue(Math.clamp(EntityArgument.getPlayer(c, "selector").getWeaponItem().getMaxDamage() - IntegerArgumentType.getInteger(c, "amount"), 0, EntityArgument.getPlayer(c, "selector").getWeaponItem().getMaxDamage()));
                    c.getSource().sendSuccess(() -> Component.literal("Set the item's durability to " + IntegerArgumentType.getInteger(c, "amount")), false);
                } else {
                    EntityArgument.getPlayer(c, "selector").getWeaponItem().setDamageValue(Math.clamp(EntityArgument.getPlayer(c, "selector").getWeaponItem().getDamageValue() - IntegerArgumentType.getInteger(c, "amount"), 0, EntityArgument.getPlayer(c, "selector").getWeaponItem().getMaxDamage()));
                    c.getSource().sendSuccess(() -> Component.literal("Increased the item's durability by " + IntegerArgumentType.getInteger(c, "amount")), false);
                }
                return 1;
            })).then((Commands.argument("max", IntegerArgumentType.integer()).executes((c) -> {
                EntityArgument.getPlayer(c, "selector").getWeaponItem().set(DataComponents.MAX_DAMAGE, Math.max(IntegerArgumentType.getInteger(c, "max"), 0));
                c.getSource().sendSuccess(() -> Component.literal("Set the item's max durability to " + IntegerArgumentType.getInteger(c, "max")), false);
                if(BoolArgumentType.getBool(c, "fixed")) {
                    EntityArgument.getPlayer(c, "selector").getWeaponItem().setDamageValue(Math.clamp(EntityArgument.getPlayer(c, "selector").getWeaponItem().getMaxDamage() - IntegerArgumentType.getInteger(c, "amount"), 0, EntityArgument.getPlayer(c, "selector").getWeaponItem().getMaxDamage()));
                    c.getSource().sendSuccess(() -> Component.literal("Set the item's durability to " + IntegerArgumentType.getInteger(c, "amount")), false);
                } else {
                    EntityArgument.getPlayer(c, "selector").getWeaponItem().setDamageValue(Math.clamp(EntityArgument.getPlayer(c, "selector").getWeaponItem().getDamageValue() + IntegerArgumentType.getInteger(c, "amount"), 0, EntityArgument.getPlayer(c, "selector").getWeaponItem().getMaxDamage()));
                    c.getSource().sendSuccess(() -> Component.literal("Increased the item's durability by " + IntegerArgumentType.getInteger(c, "amount")), false);
                }
                return 1;
            })))))));

        });


        // Fill container command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("fillcontainer").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                c.getSource().getEntity().getWeaponItem().set(DataComponents.CONTAINER_LOOT, null);
                c.getSource().sendSuccess(() -> Component.literal("Removed loot from the container"), false);
                return 1;
            })).then((Commands.argument("selector", EntityArgument.player()).executes((c) -> {
                EntityArgument.getPlayer(c, "selector").getWeaponItem().set(DataComponents.CONTAINER_LOOT, null);
                c.getSource().sendSuccess(() -> Component.literal("Removed loot from the container"), false);
                return 1;
            })).then((Commands.argument("loot_table", ResourceKeyArgument.key(Registries.LOOT_TABLE)).executes((c) -> {
                EntityArgument.getPlayer(c, "selector").getWeaponItem().set(DataComponents.CONTAINER_LOOT, new SeededContainerLoot(ResourceKeyArgument.getRegistryKey(c, "loot_table", Registries.LOOT_TABLE, new DynamicCommandExceptionType(new Function<Object, Message>() {
                    @Override
                    public Message apply(Object o) {
                        return null;
                    }
                })), 0));
                c.getSource().sendSuccess(() -> Component.literal("Put loot in the container"), false);
                return 1;
            })))));
        });


        // Web command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("web").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                BlockState oldStateBottom = c.getSource().getLevel().getBlockState(new BlockPos(c.getSource().getEntity().blockPosition()));
                BlockState oldStateTop = c.getSource().getLevel().getBlockState(new BlockPos(c.getSource().getEntity().blockPosition().getX(), c.getSource().getEntity().blockPosition().getY() + 1, c.getSource().getEntity().blockPosition().getZ()));
                c.getSource().getLevel().setBlock(new BlockPos(c.getSource().getEntity().blockPosition()), Blocks.COBWEB.defaultBlockState(),1);
                c.getSource().getEntity().level().setBlock(new BlockPos(c.getSource().getEntity().blockPosition().getX(), c.getSource().getEntity().blockPosition().getY() + 1, c.getSource().getEntity().blockPosition().getZ()), Blocks.COBWEB.defaultBlockState(),1);
                c.getSource().sendSuccess(() -> Component.literal("Trapped " + c.getSource().getEntity().getName().getString() + " in webs"), false);
                c.getSource().getLevel().sendBlockUpdated(new BlockPos(c.getSource().getEntity().blockPosition()), oldStateBottom, Blocks.COBWEB.defaultBlockState(), 1);
                c.getSource().getLevel().sendBlockUpdated(new BlockPos(c.getSource().getEntity().blockPosition().getX(), c.getSource().getEntity().blockPosition().getY() + 1, c.getSource().getEntity().blockPosition().getZ()), oldStateTop, Blocks.COBWEB.defaultBlockState(), 1);
                return 1;
            })).then((Commands.argument("selector", EntityArgument.player()).executes((c) -> {
                BlockState oldStateBottom = EntityArgument.getPlayer(c, "selector").getLivingEntity().level().getBlockState(new BlockPos(EntityArgument.getPlayer(c, "selector").blockPosition()));
                BlockState oldStateTop = EntityArgument.getPlayer(c, "selector").getLivingEntity().level().getBlockState(new BlockPos(EntityArgument.getPlayer(c, "selector").blockPosition().getX(), EntityArgument.getPlayer(c, "selector").blockPosition().getY() + 1, EntityArgument.getPlayer(c, "selector").blockPosition().getZ()));
                EntityArgument.getPlayer(c, "selector").getLivingEntity().level().setBlock(new BlockPos(EntityArgument.getPlayer(c, "selector").blockPosition()), Blocks.COBWEB.defaultBlockState(),1);
                EntityArgument.getPlayer(c, "selector").level().setBlock(new BlockPos(EntityArgument.getPlayer(c, "selector").blockPosition().getX(), EntityArgument.getPlayer(c, "selector").blockPosition().getY() + 1, EntityArgument.getPlayer(c, "selector").blockPosition().getZ()), Blocks.COBWEB.defaultBlockState(),1);
                Player player = EntityArgument.getPlayer(c, "selector");
                c.getSource().sendSuccess(() -> Component.literal("Trapped " + player.getName().getString() + " in webs"), false);
                c.getSource().getLevel().sendBlockUpdated(new BlockPos(player.blockPosition()), oldStateBottom, Blocks.COBWEB.defaultBlockState(), 1);
                c.getSource().getLevel().sendBlockUpdated(new BlockPos(player.blockPosition().getX(), player.blockPosition().getY() + 1, player.blockPosition().getZ()), oldStateTop, Blocks.COBWEB.defaultBlockState(), 1);
                return 1;
            }))));
        });

        // Launch command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("launch").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                c.getSource().getPlayer().setDeltaMovement(2, 2, 2);
                c.getSource().getPlayer().connection.send(new ClientboundSetEntityMotionPacket(c.getSource().getPlayer()));
                c.getSource().sendSuccess(() -> Component.literal("Launched yourself!"), false);
                return 1;
            })).then((Commands.argument("selector", EntityArgument.entity()).executes((c) -> {
                Entity entity = EntityArgument.getEntity(c, "selector");
                entity.setDeltaMovement(2, 2, 2);
                c.getSource().getPlayer().connection.send(new ClientboundSetEntityMotionPacket(entity));
                return 1;
            }).then((Commands.argument("x", FloatArgumentType.floatArg()).executes((c) -> {
                float x = FloatArgumentType.getFloat(c, "x");
                Entity entity = EntityArgument.getEntity(c, "selector");
                entity.setDeltaMovement(x, 2, 2);
                c.getSource().getPlayer().connection.send(new ClientboundSetEntityMotionPacket(entity));
                return 1;
            }).then((Commands.argument("y", FloatArgumentType.floatArg())).executes((c) -> {
                float x = FloatArgumentType.getFloat(c, "x");
                float y = FloatArgumentType.getFloat(c, "y");
                Entity entity = EntityArgument.getEntity(c, "selector");
                entity.setDeltaMovement(x, y, 2);
                c.getSource().getPlayer().connection.send(new ClientboundSetEntityMotionPacket(entity));
                return 1;
            }).then((Commands.argument("z", FloatArgumentType.floatArg()).executes((c) -> {
                float x = FloatArgumentType.getFloat(c, "x");
                float y = FloatArgumentType.getFloat(c, "y");
                float z = FloatArgumentType.getFloat(c, "z");
                Entity entity = EntityArgument.getEntity(c, "selector");
                entity.setDeltaMovement(x, y, z);
                c.getSource().getPlayer().connection.send(new ClientboundSetEntityMotionPacket(entity));
                return 1;
            })
            ))))))));
        });


        // Raid command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("raid").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                ServerPlayer player = c.getSource().getPlayer();
                player.forceAddEffect(new MobEffectInstance(MobEffects.RAID_OMEN, 1, 4), player);
                player.level().getRaids().createOrExtendRaid(player, player.blockPosition());
                if (player.level().isRaided(player.blockPosition())) {
                    c.getSource().sendFailure(Component.literal("Raid already in progress!"));
                    return 0;
                }
                c.getSource().sendSuccess(() -> Component.literal("Started raid!"), false);
                return 1;
            })).then((Commands.argument("level", IntegerArgumentType.integer()).executes((c) -> {
                ServerPlayer player = c.getSource().getPlayer();
                int level = IntegerArgumentType.getInteger(c, "level");
                if (level > 5 || level <= 0) {
                    c.getSource().sendFailure(Component.literal("Enter a level between 1 - 5"));
                    return 0;
                }
                level -= 1;
                if (player.level().isRaided(player.blockPosition())) {
                    c.getSource().sendFailure(Component.literal("Raid already in progress!"));
                    return 0;
                }
                player.forceAddEffect(new MobEffectInstance(MobEffects.RAID_OMEN, 1, level), player);
                player.level().getRaids().createOrExtendRaid(player, player.blockPosition());
                c.getSource().sendSuccess(() -> Component.literal("Started raid!"), false);
                return 1;
            }))));
        });

        // End raid command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("endraid").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                ServerPlayer player = c.getSource().getPlayer();
                if (!player.level().isRaided(player.blockPosition())) {
                    c.getSource().sendFailure(Component.literal("No raid to clear!"));
                    return 0;
                }
                Raid raid = player.level().getRaidAt(player.blockPosition());
                raid.stop();
                c.getSource().sendSuccess(() -> Component.literal("Cleared raid"), false);
                return 1;
            })));
        });

        // Heal command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("heal").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                c.getSource().getPlayer().heal(1000);
                c.getSource().sendSuccess(() -> Component.literal("Healed to full"), false);
                return 1;
            })).then((Commands.argument("selector", EntityArgument.entity()).executes((c) -> {
                LivingEntity entity = (LivingEntity) EntityArgument.getEntity(c, "selector");
                entity.heal(IntegerArgumentType.getInteger(c, "amount"));
                String name = entity.getName().getString();
                c.getSource().sendSuccess(() -> Component.literal("Healed " + name + " by" + IntegerArgumentType.getInteger(c, "amount")), false);
                return 1;
            }).then((Commands.argument("amount", IntegerArgumentType.integer()).executes((c) -> {
                c.getSource().getPlayer().heal(IntegerArgumentType.getInteger(c, "amount"));
                c.getSource().sendSuccess(() -> {
                    try {
                        return Component.literal("Healed " + EntityArgument.getEntity(c, "selector").getName().getString() +  " by " + IntegerArgumentType.getInteger(c, "amount"));
                    } catch (CommandSyntaxException e) {
                        throw new RuntimeException(e);
                    }
                }, false);
                return 1;
            }))))));
        });

        // Delete mobs command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(( Commands.literal("clearentities").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                ArrayList<Entity> victims = new ArrayList<>();
                c.getSource().getLevel().getAllEntities().forEach(victims::add);

                for (Entity entity : victims) {
                    if (entity != null) {
                        if (entity.getType() != EntityTypes.PLAYER) {
                            entity.discard();
                        }
                    }
                }
                c.getSource().sendSuccess(() -> Component.literal("Removed every mob"), false);
                return 1;
            })).then((Commands.argument("selector", EntityArgument.entities()).executes((c) -> {

                for (Entity entity : EntityArgument.getEntities(c, "selector")) {
                    if (entity.getType() != EntityTypes.PLAYER) {
                        entity.discard();
                    }
                }
                c.getSource().sendSuccess(() -> Component.literal("Removed some mobs"), false);
                return 1;
            }))));
        });

        // Set food level command

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(( Commands.literal("setfoodlevel").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes((c) -> {
                Objects.requireNonNull(c.getSource().getPlayer()).getFoodData().setFoodLevel(20);
                c.getSource().getPlayer().getFoodData().setSaturation(20);
                c.getSource().sendSuccess(() -> Component.literal("Set food to full"), false);
                return 1;
            })).then((Commands.argument("selector", EntityArgument.player()).executes((c) -> {
                EntityArgument.getPlayer(c, "selector").getFoodData().setFoodLevel(20);
                EntityArgument.getPlayer(c, "selector").getFoodData().setSaturation(20);
                String name = EntityArgument.getPlayer(c, "selector").getName().getString();
                c.getSource().sendSuccess(() -> Component.literal("Set " + name + "'s food to full"), false);
                return 1;
            })).then((Commands.argument("food_amount", IntegerArgumentType.integer(0, 20)).executes((c) -> {
                EntityArgument.getPlayer(c, "selector").getFoodData().setFoodLevel(IntegerArgumentType.getInteger(c, "food_amount"));
                String name = EntityArgument.getPlayer(c, "selector").getName().getString();
                c.getSource().sendSuccess(() -> Component.literal("Set " + name + "'s food to " + IntegerArgumentType.getInteger(c, "food_amount")), false);
                return 1;
            })).then((Commands.argument("saturation_amount", IntegerArgumentType.integer(0, 20)).executes((c) -> {
                EntityArgument.getPlayer(c, "selector").getFoodData().setFoodLevel(IntegerArgumentType.getInteger(c, "food_amount"));
                EntityArgument.getPlayer(c, "selector").getFoodData().setSaturation(IntegerArgumentType.getInteger(c, "saturation_amount"));
                String name = EntityArgument.getPlayer(c, "selector").getName().getString();
                c.getSource().sendSuccess(() -> Component.literal("Set " + name + "'s food to " + IntegerArgumentType.getInteger(c, "food_amount") + " with " + IntegerArgumentType.getInteger(c, "saturation_amount") + " saturation"), false);
                return 1;
            }))))));
        });
        
        // Disenchant Command
        
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register((Commands.literal("disenchant").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))).then(Commands.argument("targets", EntityArgument.entities()).then((Commands.argument("enchantment", ResourceArgument.resource(registryAccess, Registries.ENCHANTMENT)).executes((c) -> {
                Holder.Reference<Enchantment> EnchantmentToRemove = ResourceArgument.getEnchantment(c, "enchantment");
                ItemEnchantments newEnchantments = EnchantmentHelper.updateEnchantments(c.getSource().getEntity().getWeaponItem(), (enchantments) -> {
                    enchantments.removeIf((enchantment) -> {
                        return enchantment.is(EnchantmentToRemove);
                    });
                });
                c.getSource().getEntity().getWeaponItem().set(DataComponents.ENCHANTMENTS, newEnchantments);
                String PlayerName = c.getSource().getEntity().getPlainTextName();
                String EnchantmentName = ResourceArgument.getEnchantment(c, "enchantment").getRegisteredName();
                c.getSource().sendSuccess(() -> Component.literal("Removed " + EnchantmentName + " from " + PlayerName + "'s item"), false);
                return 1;
            })))));
        });
    }
}
