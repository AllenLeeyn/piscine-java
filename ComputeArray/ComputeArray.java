public class ComputeArray {
    public static int[] computeArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 3 == 0) array[i] *= 5;
            if ((array[i]-1) % 3 == 0) array[i] += 7;
            if ((array[i]-2) % 3 == 0) continue;
        }
        return array;
    }
}
