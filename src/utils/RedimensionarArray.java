package utils;

import java.util.Arrays;

public class RedimensionarArray {

    public static <T> T[] aumentarArray(T[] array) {
        return Arrays.copyOf(array, array.length + (array.length / 2) + 1);
    }
    public static int[] aumentarArrayInt(int[] array) {
        return Arrays.copyOf(array, array.length + (array.length / 2) + 1);
    }
}
