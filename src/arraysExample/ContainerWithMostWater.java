package arraysExample;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.Executor;

public class ContainerWithMostWater {

    private static int getWaterCapacity(Integer[] height) {
        int left = 0, right = height.length - 1, maxCapacity = 0;

        while(left < right){
            int minHeight = Math.min(height[left], height[right]);
            int currentCapacity = minHeight * (right - left);
            maxCapacity = Math.max(maxCapacity, currentCapacity);

            if (height[left] < height[right]){
                left++;
            } else {
                right--;
            }

        }

        return maxCapacity;
    }

    public static void main(String[] args) {

        Integer[] heights = {1,1};

        int maxCapacity = getWaterCapacity(heights);

        System.out.println("Max capacity: " + maxCapacity);

    }

}
