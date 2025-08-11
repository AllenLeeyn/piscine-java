public class ComputeArray {
    public static int[] computeArray(int[] array) {
        if (array == null) return null;
        
        int[] result = array.clone();
        for (int i = 0; i < result.length; i++) {
            if (result[i] % 3 == 0) {
                result[i] *= 5;
            } else if (result[i] % 3 == 1) {
                result[i] += 7;
            } else if (result[i] % 3 == 2) continue;
        }
        return result;
    }
}
