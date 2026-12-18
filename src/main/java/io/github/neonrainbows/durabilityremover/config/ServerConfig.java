/*
 * Copyright (c) 2026 neonrainbows
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package io.github.neonrainbows.durabilityremover.config;

import io.github.neonrainbows.durabilityremover.DurabilityRemover;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = DurabilityRemover.MODID)
public class ServerConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<List<? extends String>> ITEMS = BUILDER
            .comment("A list of items to not remove durability from.")
            .defineListAllowEmpty(
                    "blacklist",
                    new ArrayList<>(),
                    () -> "",
                    ServerConfig::validateItemName
            );
    public static final ModConfigSpec SPEC = BUILDER.build();

    public static final List<Item> items = new ArrayList<>();

    public static boolean validateItemName(final Object obj) {
        return obj instanceof String item
                && !parseItem(item).equals(Items.AIR);
    }

    public static Item parseItem(String v) {
        return BuiltInRegistries.ITEM.getOptional(ResourceLocation.parse("minecraft:" + v)).orElse(Items.AIR);
    }

    @SubscribeEvent
    static void onLoading(final ModConfigEvent.Loading event) {
        fillConfig();
    }

    @SubscribeEvent
    static void onReloading(final ModConfigEvent.Reloading event) {
        fillConfig();
    }

    private static void fillConfig() {
        items.clear();

        for (String item : ITEMS.get()) {
            items.add(parseItem(item));
        }
    }
}
