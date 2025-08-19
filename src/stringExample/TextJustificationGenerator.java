package stringExample;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TextJustificationGenerator {

    public static void main(String[] args) {

        String[] words = {"This", "is", "an", "example", "of", "text", "justification."};

        int maxWidth = 16;

        List<List<String>> getSplittingLines = splittingLines(words, maxWidth);

        List<String> getJustifyText = justifyText(getSplittingLines, maxWidth);

        getJustifyText.forEach(System.out::println);

    }

    /**
     *
      * @param words
     * @param maxWidth
     * @return
     */
    private static List<List<String>> splittingLines(String[] words, int maxWidth) {

        List<List<String>> lineTexts = new ArrayList<>();
        List<String> line = new ArrayList<>();
        int size = 0;

        for (String word : words) {
            if (word.length() > maxWidth) {
                lineTexts.add(Collections.singletonList(word));
                return lineTexts;
            }

            if(size + word.length() <= maxWidth) {
                line.add(word);
                size += word.length() + 1;
            } else {
                lineTexts.add(line);
                line = new ArrayList<>();
                line.add(word);
                size = word.length() + 1;
            }
        }

        if(!line.isEmpty()) lineTexts.add(line);

        return lineTexts;
    }

    public static List<String> justifyText(List<List<String>> lineTexts, int maxWidth) {
        List<String> result = new ArrayList<>();

        for(int i = 0; i < lineTexts.size(); i++) {
            List<String> words = lineTexts.get(i);

            if(i == lineTexts.size() - 1) {
                String line = String.join(" ", words);
                result.add(line + " ".repeat(maxWidth - line.length()));
                continue;
            }

            int wordLength = words.stream().mapToInt(String::length).sum();
            int spaceLength = maxWidth - wordLength;
            int gaps = words.size() - 1;

            if(gaps == 0) {
                result.add(words.get(0) + " ".repeat(spaceLength));
                continue;
            }

            int evenSpace = spaceLength / gaps;
            int extraSpace = spaceLength % gaps;

            StringBuffer line = new StringBuffer();
            for(int j = 0; j < words.size(); j++) {
                line.append(words.get(j));
                if(j < gaps){
                    line.append(" ".repeat(evenSpace + (j < extraSpace ? 1 : 0)));
                }
            }
            result.add(line.toString());
        }

        return result;
    }

}
