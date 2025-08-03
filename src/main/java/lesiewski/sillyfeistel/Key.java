package lesiewski.sillyfeistel;

import static java.util.Objects.isNull;

public record Key(String value) {
    public Key {
        if (isNull(value)) {
            throw new IllegalArgumentException("Key value cannot be null");
        }
    }

    byte[] produceBytes() {
        var bytes = value.getBytes();
        var result = new byte[bytes.length];
        for (int i = 0, j = bytes.length - 1; i < bytes.length; i++, j--) {
            result[i] = (byte) (bytes[i] + bytes[j]);
        }
        return result;
    }
}
