package lesiewski.sillyfeistel;

import org.junit.jupiter.api.Test;

import static lesiewski.sillyfeistel.ArrayTuple.paddingByte;
import static org.junit.jupiter.api.Assertions.*;

class ArrayTupleTest {

    @Test
    void uponCreationTupleDividesInputArrayInHalf() {
        // given
        var input = new byte[]{1, 2};

        // when
        var actual = ArrayTuple.createArrayTuple(input);

        // then
        assertEquals(input[0], actual.left()[0]);
        assertEquals(input[1], actual.right()[0]);
    }

    @Test
    void unevenLengthArrayIsPadded() {
        // given
        var unevenInput = new byte[]{1, 2, 3};

        // when
        var actual = ArrayTuple.createArrayTuple(unevenInput);

        // then
        assertArrayEquals(new byte[]{1, 2}, actual.left());
        assertArrayEquals(new byte[]{3, paddingByte}, actual.right());
    }

    @Test
    void inputWithLengthOfOneIsPadded() {
        // given
        var unevenInput = new byte[]{1};

        // when
        var actual = ArrayTuple.createArrayTuple(unevenInput);

        // then
        assertEquals(unevenInput[0], actual.left()[0]);
        assertEquals(paddingByte, actual.right()[0]);
    }

    @Test
    void combinesLeftAndRightArraysIntoOneArray() {
        // given
        var tuple = new ArrayTuple(new byte[]{1}, new byte[]{2});

        // when
        var actual = tuple.combine();

        // then
        assertEquals(tuple.left()[0], actual[0]);
        assertEquals(tuple.right()[0], actual[1]);
    }

    @Test
    void removesPaddingByteFromRightmostPosition() {
        // given
        var tuple = new ArrayTuple(new byte[]{1, 2}, new byte[]{3, paddingByte});

        // when
        var actual = tuple.removePadding();

        // then
        assertArrayEquals(new byte[]{1, 2}, actual.left());
        assertArrayEquals(new byte[]{3}, actual.right());
    }

    @Test
    void canCombineWithEmptyRight() {
        // given
        var tuple = new ArrayTuple(new byte[]{1, 2}, new byte[]{});

        // when
        var actual = tuple.combine();

        // then
        assertArrayEquals(new byte[]{1, 2}, actual);
    }
}