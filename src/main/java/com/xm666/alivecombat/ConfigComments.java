package com.xm666.alivecombat;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import net.minecraftforge.common.ForgeConfigSpec;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

final class ConfigComments {
    private static final String LANGUAGE_FILE = "/assets/" + AliveCombat.MODID + "/lang/en_us.json";
    private static final JsonObject TRANSLATIONS = loadTranslations();

    static ForgeConfigSpec.Builder withComment(ForgeConfigSpec.Builder builder, String key) {
        var tooltip = TRANSLATIONS.get(AliveCombat.MODID + ".configuration." + key + ".tooltip");
        if (tooltip instanceof JsonPrimitive text && text.isString()) {
            builder.comment(text.getAsString());
        }
        return builder;
    }

    private static JsonObject loadTranslations() {
        var resource = ConfigComments.class.getResourceAsStream(LANGUAGE_FILE);
        if (resource == null) {
            AliveCombat.LOGGER.warn("Config translations not found at {}", LANGUAGE_FILE);
            return new JsonObject();
        }

        try (var reader = new InputStreamReader(resource, StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        } catch (IOException | JsonParseException | IllegalStateException exception) {
            AliveCombat.LOGGER.warn("Could not read config translations from {}", LANGUAGE_FILE, exception);
            return new JsonObject();
        }
    }
}
