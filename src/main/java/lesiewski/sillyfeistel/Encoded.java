package lesiewski.sillyfeistel;

import static java.util.Objects.isNull;

public record Encoded(String value) {
    public Encoded{
        if (isNull(value)) {
            throw new IllegalArgumentException("Encoded value cannot be null");
        }
    }
}
