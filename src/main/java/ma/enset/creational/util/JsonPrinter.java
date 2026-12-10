package ma.enset.creational.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public final class JsonPrinter {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonPrinter() {
    }

    public static String toJson(Object value) {
        try {
            return MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(value);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Cannot serialize " + value, exception);
        }
    }
}
