package arraysExample;

import java.util.Arrays;

public class MedianTwoSortedArrays {

    public static void main(String[] args) {
        int[] nums1 = {1,2};
        int[] nums2 = {3,4};

        double result;

        int m = nums1.length;
        int n = nums2.length;

        int[] merged = new int[m + n];

        int o = merged.length;

        for (int i = 0; i < m; i++) {
            merged[i] = nums1[i];
        }

        for (int i = 0; i < n; i++) {
            merged[m + i] = nums2[i];
        }

        Arrays.sort(merged);

        if (o % 2 != 0) {
            result = merged[o/2];
        } else {

            result = (merged[(o-1)/2] + merged[o/2]) / 2.0;
        }
        System.out.println(result);
    }

}
