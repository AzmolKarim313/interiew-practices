public class BaseIdentificationTest {

    public static int identifyBase(String s) {

        s = s.toUpperCase();
        int maxValue = 0;

        for(char ch : s.toCharArray()) {
            if (ch == '#' || ch =='_'){
                continue;
            }

            int val = 0;

            if (ch >= '0' && ch <= '9') {
                val = ch - '0';
            } else if (ch >= 'A' && ch <= 'F') {
                val = ch - 'A' + 10;
            } else {
                throw new IllegalArgumentException("Invalid character: " + ch);
            }

            if (val > maxValue) {
                maxValue = val;
            }
        }

        int base = maxValue + 1;
        if(base < 2) base = 2;

        return base;
    }

    public static void main(String[] args) {

        String[] strings = {"1010##1", "1A##B", "1A#_#D", "12340", "F###9"};
        for (String s : strings) {
            System.out.printf("Word %s has base %d.",s,identifyBase(s));
            System.out.println("");
        }
    }

}
