package lesiewski.sillyfeistel;

import java.util.Arrays;

import static java.lang.System.arraycopy;

record ArrayTuple(byte[] left, byte[] right) {

    // assuming that text is the input, then all plain bytes are positive
    static final byte paddingByte = -1;

    static ArrayTuple createArrayTuple(byte[] inputBytes) {
        var unbalanced = inputBytes.length % 2 != 0;
        int halfLength = inputBytes.length / 2;
        var leftLength = unbalanced ? halfLength + 1 : halfLength;
        byte[] inputBytesLeft = new byte[leftLength];
        System.arraycopy(inputBytes, 0, inputBytesLeft, 0, leftLength);
        byte[] inputBytesRight = new byte[leftLength];
        System.arraycopy(inputBytes, leftLength, inputBytesRight, 0, halfLength);
        if (unbalanced) {
            inputBytesRight[inputBytesRight.length - 1] = paddingByte;
        }
        return new ArrayTuple(inputBytesLeft, inputBytesRight);
    }

    byte[] combine() {
        byte[] result = new byte[left.length + right.length];
        arraycopy(left, 0, result, 0, left.length);
        arraycopy(right, 0, result, left.length, right.length);
        return result;
    }

    String toDebugString() {
        return "(" + Arrays.toString(left) + ", " + Arrays.toString(right) + ")";
    }

    public ArrayTuple removePadding() {
        if (right[right.length - 1] == paddingByte) {
            return new ArrayTuple(left, Arrays.copyOfRange(right, 0, right.length - 1));
        }
        return this;
    }
}
