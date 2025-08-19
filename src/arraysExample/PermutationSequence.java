package arraysExample;

import java.util.ArrayList;
import java.util.List;

public class PermutationSequence {

    public static String getPermutationSequence(int range, int position){

        List<Integer> numbers = new ArrayList<Integer>();
        int factorial = 1;

        for(int i = 1; i <= range; i++){
            numbers.add(i);
            if(range > i) factorial *= i;
        }

        position--;
        StringBuffer sb =new StringBuffer();

        for(int i = range; i > 0; i--){
            int index = position / factorial;
            sb.append(numbers.get(index));
            numbers.remove(index);

            if(i > 1){
                position %= factorial;
                factorial /= (i-1);
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String result = getPermutationSequence(4, 9);
        System.out.println(result);
    }

}
