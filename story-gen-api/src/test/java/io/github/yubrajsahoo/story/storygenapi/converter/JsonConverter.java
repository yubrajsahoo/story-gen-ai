package io.github.yubrajsahoo.story.storygenapi.converter;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

import java.util.Objects;

/**
 * Utility for converting JSON strings into Java objects using Jackson 3.
 *
 * @author Yubraj Sahoo
 */
public final class JsonConverter {

    private static final JsonMapper JSON_MAPPER = JsonMapper.builder()
            .findAndAddModules()
            .build();

    private JsonConverter() {
    }

    /**
     * Converts a JSON string into an instance of the specified target class.
     *
     * @param json       JSON string payload
     * @param targetType target class to deserialize into
     * @param <T>        target object type
     * @return deserialized object instance
     * @throws IllegalArgumentException if {@code json} is null/blank or cannot be parsed into {@code targetType}
     */
    public static <T> T toObject(String json, Class<T> targetType) {
        if (json == null || json.isBlank()) {
            throw new IllegalArgumentException("json must not be null or blank");
        }
        Objects.requireNonNull(targetType, "targetType must not be null");
        try {
            return JSON_MAPPER.readValue(json, targetType);
        } catch (JacksonException ex) {
            throw new IllegalArgumentException(
                    "Failed to convert JSON to " + targetType.getSimpleName(), ex);
        }
    }

    /**
     * Converts a Java object into a JSON string.
     *
     * @param value object to serialize
     * @return JSON string representation
     * @throws IllegalArgumentException if {@code value} cannot be serialized to JSON
     */
    public static String toJson(Object value) {
        Objects.requireNonNull(value, "value must not be null");
        try {
            return JSON_MAPPER.writeValueAsString(value);
        } catch (JacksonException ex) {
            throw new IllegalArgumentException(
                    "Failed to convert " + value.getClass().getSimpleName() + " to JSON", ex);
        }
    }
}
