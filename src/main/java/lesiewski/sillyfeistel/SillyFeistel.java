package lesiewski.sillyfeistel;

import java.util.Base64;

import static java.util.Objects.isNull;
import static lesiewski.sillyfeistel.ArrayTuple.createArrayTuple;

public class SillyFeistel {

    public final static int defaultRounds = 3;

    private final byte[] keyBytes;
    private final int rounds;
    private final boolean debug;

    private static final Base64.Encoder baseEncoder = Base64.getEncoder();
    private static final Base64.Decoder baseDecoder = Base64.getDecoder();

    public SillyFeistel(Key key) {
        this(key, defaultRounds);
    }

    public SillyFeistel(Key key, int rounds) {
        this(key, rounds, false);
    }

    public SillyFeistel(Key key, int rounds, boolean debug) {
        if (isNull(key)) {
            throw new IllegalArgumentException("key cannot be null");
        }
        if (rounds < 0) {
            throw new IllegalArgumentException("rounds cannot be negative");
        }
        this.keyBytes = key.produceBytes();
        this.rounds = rounds;
        this.debug = debug;
    }

    public Encoded encode(String input) {
        if (isNull(input)) {
            throw new IllegalArgumentException("input cannot be null");
        }
        var plainTuple = createArrayTuple(input.getBytes());
        debug("plainTuple  ", plainTuple);

        var encodedTuple = plainTuple;
        for (int i = 0; i < rounds; i++) {
            encodedTuple = feistelEncryptionRound(encodedTuple);
            debug("encodedTuple", encodedTuple);
        }

        var encodedString = baseEncoder.encodeToString(encodedTuple.combine());
        return new Encoded(encodedString);
    }

    private ArrayTuple feistelEncryptionRound(ArrayTuple arrayTuple) {
        var ciphered = roundFunction(arrayTuple.right());
        var xorResult = xor(arrayTuple.left(), ciphered);
        return new ArrayTuple(arrayTuple.right(), xorResult);
    }

    public String decode(Encoded encoded) {
        if (isNull(encoded)) {
            throw new IllegalArgumentException("encoded cannot be null");
        }
        byte[] encodedArray = baseDecoder.decode(encoded.value());
        var encodedTuple = createArrayTuple(encodedArray);
        debug("encodedTuple", encodedTuple);

        var plainTuple = encodedTuple;
        for (int i = 0; i < rounds; i++) {
            plainTuple = feistelDecryptionRound(plainTuple);
            debug("plainTuple", plainTuple);
        }

        return new String(plainTuple.removePadding().combine());
    }

    private ArrayTuple feistelDecryptionRound(ArrayTuple arrayTuple) {
        var ciphered = roundFunction(arrayTuple.left());
        var xorResult = xor(arrayTuple.right(), ciphered);
        return new ArrayTuple(xorResult, arrayTuple.left());
    }

    private byte[] roundFunction(byte[] input) {
        var result = new byte[input.length];
        var iKeyByte = 0;
        for (int i = 0; i < input.length; i++) {
            // and now the silly cryptographic transformation
            result[i] = (byte) (input[i] + keyBytes[iKeyByte]);
            // change the key byte
            iKeyByte++;
            iKeyByte = iKeyByte == keyBytes.length ? 0 : iKeyByte;
        }
        return result;
    }

    private byte[] xor(byte[] left, byte[] right) {
        var result = new byte[left.length];
        for (int i = 0; i < left.length; i++) {
            result[i] = (byte) (left[i] ^ right[i]);
        }
        return result;
    }

    private void debug(String message, ArrayTuple tuple) {
        if (debug) {
            System.out.println(message + " " + tuple.toDebugString());
        }
    }
}

