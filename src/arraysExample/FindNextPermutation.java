package arraysExample;

import java.util.Arrays;
import java.util.List;
import java.util.TreeMap;

public class FindNextPermutation {

    public static int[] swap(int[] arr, int from, int to){
        if(from != to){
            int temp = arr[from];
            arr[from] = arr[to];
            arr[to] = temp;
        }
        return arr;
    }

    public static int[] nextPermutation(int[] arr){
        int x = -1, y = -1;
        // Step 1: find x, Logic : arr[i] < arr[i+1] of i
        for(int i =0; i < arr.length - 1; i++){
            if(arr[i] < arr[i+1]){
                x = i;
            }
        }

        // Step 2:find y, Logic : arr[x] < arr[i] of i
        for(int i = x+1; i < arr.length; i++){
            if(x>= 0 && arr[x] < arr[i]){
                y = i;
            }
        }

        // Step 3: swap x and y elements

        if(y < 0) y = arr.length - 1;

        if(x>=0 && y>=0) swap(arr, x, y);

        // Step 4: reverse the array from x+1 to end
        int start = x + 1;
        int end = arr.length - 1;
        while(start < end){
            swap(arr, start, end);
            start++;
            end--;
        }
        return arr;
    }

    public static TreeMap<Integer, List<Integer>> permute(int[] nums) {
        TreeMap<Integer, List<Integer>> result = new TreeMap<>();
        result.put(1, Arrays.stream(nums).boxed().toList());
        int[] nextPermutation = null;
        int i = 1;

        while(true){
            int[] arr = result.get(i).stream()
                    .mapToInt(Integer::intValue) // or i -> i.intValue() or simply i -> i (due to autoboxing)
                    .toArray();
            nextPermutation = nextPermutation(arr);

            List<Integer> nextPermutationList = Arrays.stream(nextPermutation).boxed().toList();

            if(result.containsValue(nextPermutationList)) {
                System.out.println("Stop at nextPermutation: " + Arrays.toString(nextPermutation));
                break;
            }
            result.put(++i, nextPermutationList);
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2,3,4, 5,6 ,7, 8, 9};
        System.out.println("Given array: " + Arrays.toString(arr));
//        int[] nextPermutation = nextPermutation(arr);
//        System.out.println("Next Permutation: " + Arrays.toString(nextPermutation));
        TreeMap<Integer, List<Integer>> premutationList = permute(arr);
        premutationList.forEach((key, value) -> System.out.println(key + ": " + value));
    }

}
