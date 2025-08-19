package arraysExample;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubarrayGenerator {

    public static <T> List<T[]> getAllSubarrays(T[] array, int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be positive");
        }
        if (length > array.length) {
            throw new IllegalArgumentException("Length cannot be greater than array length");
        }

        List<T[]> subarrays = new ArrayList<>();
        int totalSubarrays = array.length - length + 1;

        for (int i = 0; i < totalSubarrays; i++) {
            @SuppressWarnings("unchecked")
            T[] subarray = (T[]) java.lang.reflect.Array.newInstance(
                    array.getClass().getComponentType(), length);
            System.arraycopy(array, i, subarray, 0, length);
            subarrays.add(subarray);
        }

        return subarrays;
    }

    public static void main(String[] args) {
        String[] names = {"A", "B", "C", "D", "E"};
        int subLength = 3;

        List<String[]> allSubarrays = getAllSubarrays(names, subLength);

        for (String[] sub : allSubarrays) {
            System.out.println(Arrays.toString(sub));
        }
    }

}
