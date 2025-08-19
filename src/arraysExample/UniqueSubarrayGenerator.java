package arraysExample;

import java.lang.reflect.Array;
import java.util.*;

public class UniqueSubarrayGenerator {

    /**
     * Returns all possible contiguous subarrays of the specified length,
     * where each subarray contains only unique elements.
     *
     * @param array The input array
     * @param length The length of each subarray
     * @return List of subarrays with unique elements
     * @throws IllegalArgumentException if length is invalid
     */
    public static <T> List<T[]> getUniqueSubarrays(T[] array, int length) {
        if (length <= 0) throw new IllegalArgumentException("Length must be greater than zero.");
        if (length > array.length) throw new IllegalArgumentException("Length cannot be greater than array length.");

        List<T[]> subarrays = new ArrayList<>();

        for (int i = 0; i <= array.length - length; i++) {
            Set<T> seen = new HashSet<>();
            boolean hasDuplicate = false;

            // Check if the current window has duplicates
            for (int j = i; j < i + length; j++) {
                if (!seen.add(array[j])) {
                    hasDuplicate = true;
                    break;
                }
            }

            // If no duplicates, add the subarray
            if (!hasDuplicate) {
                @SuppressWarnings("unchecked")
                T[] subarray = (T[]) Array.newInstance(array.getClass().getComponentType(), length);

                System.arraycopy(array, i, subarray, 0, length);
                subarrays.add(subarray);
            }
        }

        return subarrays;
    }

    public static void main(String[] args) {
        String[] names = {"A", "B", "E", "C", "D", "B"};
//        Integer[] names = {1, 2, 1, 1, 5, 3};
        int subLength = 0;

        List<Object[]> uniqueSubarrays = getUniqueSubarrays(names, subLength);

        for (Object[] sub : uniqueSubarrays) {
            System.out.println(Arrays.toString(sub));
        }

        System.out.println("Number of unique subarrays: " + uniqueSubarrays.size());
    }

}
