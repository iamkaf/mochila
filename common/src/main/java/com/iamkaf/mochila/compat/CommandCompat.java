package com.iamkaf.mochila.compat;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
//? if >=26.4 {
/*import net.minecraft.commands.arguments.BooleanArgument;
import net.minecraft.commands.arguments.StringArgument;
*///?} else {
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
//?}
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.item.ItemArgument;
import net.minecraft.commands.arguments.item.ItemInput;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
//? if >=26.4 {
/*import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.Commands;
*///?} else if >=1.21.11 {
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionLevel;
//?} else {
/*import net.minecraft.commands.Commands;
*///?}
import java.util.function.Predicate;
//? if >=1.19 {
import net.minecraft.commands.CommandBuildContext;
//?} else {
/*import net.minecraft.core.RegistryAccess;
*///?}

/**
 * Command building and feedback. Item arguments gained a build context in 1.19, {@code sendSuccess} took a supplier
 * in 1.20, permissions became objects in 1.21.11, {@code ItemInput} dropped a parameter in 26.1, and from 26.4
 * commands accept only Minecraft's own argument types, so Brigadier's primitive ones are replaced.
 */
public final class CommandCompat {
    private CommandCompat() {
    }

    //? if >=26.4 {
    /*public static ArgumentType<ItemInput> itemArgument(CommandBuildContext context) {
        return ItemArgument.item();
    }
    *///?} else if >=1.19 {
    public static ArgumentType<ItemInput> itemArgument(CommandBuildContext context) {
        return ItemArgument.item(context);
    }
    //?} else {
    /*public static ArgumentType<ItemInput> itemArgument(RegistryAccess registries) {
        return ItemArgument.item();
    }
    *///?}

    //? if >=26.4 {
    /*public static ArgumentType<String> word() {
        return StringArgument.word();
    }

    public static ArgumentType<String> greedyString() {
        return StringArgument.greedyString();
    }

    public static String getString(CommandContext<?> context, String name) {
        return StringArgument.getString(context, name);
    }

    public static ArgumentType<Boolean> bool() {
        return BooleanArgument.bool();
    }

    public static boolean getBool(CommandContext<?> context, String name) {
        return BooleanArgument.getBool(context, name);
    }
    *///?} else {
    public static ArgumentType<String> word() {
        return StringArgumentType.word();
    }

    public static ArgumentType<String> greedyString() {
        return StringArgumentType.greedyString();
    }

    public static String getString(CommandContext<?> context, String name) {
        return StringArgumentType.getString(context, name);
    }

    public static ArgumentType<Boolean> bool() {
        return BoolArgumentType.bool();
    }

    public static boolean getBool(CommandContext<?> context, String name) {
        return BoolArgumentType.getBool(context, name);
    }
    //?}

    public static void success(CommandSourceStack source, Component message) {
        //? if >=1.20 {
        source.sendSuccess(() -> message, false);
        //?} else {
        /*source.sendSuccess(message, false);
        *///?}
    }

    /** From 26.4, a command's permission check must be a vanilla permission check rather than a lambda. */
    public static Predicate<CommandSourceStack> owners() {
        //? if >=26.4 {
        /*return Commands.hasPermission(CommandPermissionLevels.LEVEL_OWNERS);
        *///?} else if >=1.21.11 {
        return source -> source.permissions().hasPermission(new Permission.HasCommandLevel(PermissionLevel.OWNERS));
        //?} else {
        /*return source -> source.hasPermission(Commands.LEVEL_OWNERS);
        *///?}
    }

    public static ItemStack stackOf(ItemInput input) throws CommandSyntaxException {
        //? if >=26.1 {
        return input.createItemStack(1);
        //?} else {
        /*return input.createItemStack(1, false);
        *///?}
    }
}
