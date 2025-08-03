package lesiewski.sillyfeistel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SillyFeistelTest {

    @Test
    void itWorks() {
        // given
        String input = "test";
        Key key = new Key("key");
        SillyFeistel sillyFeistel = new SillyFeistel(key);

        // when
        var encoded = sillyFeistel.encode(input);
        var decoded = sillyFeistel.decode(encoded);

        // then
        assertEquals(input, decoded);
    }

    @Test
    void worksWithOddLength() {
        // given
        String input = "odd";
        Key key = new Key("key");
        SillyFeistel sillyFeistel = new SillyFeistel(key);

        // when
        var encoded = sillyFeistel.encode(input);
        var decoded = sillyFeistel.decode(encoded);

        // then
        assertEquals(input, decoded);
    }

    @Test
    void worksForDifferentData() {
        // given
        String input = "ążśźęćńół \n \t 1234567890 &*()_+";
        Key key = new Key("key");
        SillyFeistel sillyFeistel = new SillyFeistel(key);

        // when
        var encoded = sillyFeistel.encode(input);
        var decoded = sillyFeistel.decode(encoded);

        // then
        assertEquals(input, decoded);
    }

    @Test
    void keyMattersEvenIfItsLongerThanInput() {
        // given
        String input = "test";
        Key key1 = new Key("long key 1");
        SillyFeistel feistelBase641 = new SillyFeistel(key1);
        Key key2 = new Key("long key 2");
        SillyFeistel feistelBase642 = new SillyFeistel(key2);

        // when
        var encoded = feistelBase641.encode(input);
        var decoded = feistelBase642.decode(encoded);

        // then
        assertNotEquals(input, decoded);
    }

    @Test
    void keyMatters() {
        // given
        String input = "test  test";
        Key key1 = new Key("key1");
        SillyFeistel feistelBase641 = new SillyFeistel(key1);
        Key key2 = new Key("key2");
        SillyFeistel feistelBase642 = new SillyFeistel(key2);

        // when
        var encoded = feistelBase641.encode(input);
        var decoded = feistelBase642.decode(encoded);

        // then
        assertNotEquals(input, decoded);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 2, 3, 10, 100})
    void worksWithDifferentNumberOfRound(int numberOfRounds) {
        // given
        String input = "test";
        Key key = new Key("key");
        SillyFeistel sillyFeistel = new SillyFeistel(key, numberOfRounds);

        // when
        var encoded = sillyFeistel.encode(input);
        var decoded = sillyFeistel.decode(encoded);

        // then
        assertEquals(input, decoded);
    }
}