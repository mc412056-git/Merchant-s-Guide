package MerchantGuide;

import java.util.*;

public class RomanValidator {

    private static final Set<Character> THREE_TIMES_REPEATED_CHARACTOERS = new HashSet<>();
    private static final Set<Character> NOT_SUPPORTED_CHARACTERS = new HashSet<>();

    static {
        THREE_TIMES_REPEATED_CHARACTOERS.add('I');
        THREE_TIMES_REPEATED_CHARACTOERS.add('X');
        THREE_TIMES_REPEATED_CHARACTOERS.add('C');
        THREE_TIMES_REPEATED_CHARACTOERS.add('M');

        NOT_SUPPORTED_CHARACTERS.add('V');
        NOT_SUPPORTED_CHARACTERS.add('L');
        NOT_SUPPORTED_CHARACTERS.add('D');
        NOT_SUPPORTED_CHARACTERS.add('M');
    }

    public static int validateRoman(String roman) throws Exception {
        char[] charArray = roman.toCharArray();
        char prevChar = ' ';

        int charRepeat = 1;
        int total = 0;
        int prevIndex = Integer.MAX_VALUE;
        int curIndex = 0;

        for (int i = 0; i < charArray.length; i++) {
            char curChar = charArray[i];
            int curRomanValue = Roman.valueOf(String.valueOf(curChar)).getValue();

            if (prevChar != ' ') {
                prevIndex = Roman.valueOf(String.valueOf(prevChar)).ordinal();
            }
            curIndex = Roman.valueOf(String.valueOf(curChar)).ordinal();

            if (curChar == prevChar && ++charRepeat < 4 && THREE_TIMES_REPEATED_CHARACTOERS.contains(curChar)) {
                total += curRomanValue;
            } else if (charRepeat > 3) {
                total = -1;
            } else if (curChar == prevChar && !THREE_TIMES_REPEATED_CHARACTOERS.contains(curChar)) {
                total = -1;
            } else if (prevIndex < curIndex && !NOT_SUPPORTED_CHARACTERS.contains(prevChar)) {
                int prevRomanValue = Roman.valueOf(String.valueOf(prevChar)).getValue();
                if (prevIndex + 2 >= curIndex) {
                    total += curRomanValue - (2 * prevRomanValue);
                    charRepeat = 1;
                } else {
                    total = -1;
                }
            } else if (prevIndex < curIndex && !NOT_SUPPORTED_CHARACTERS.contains(prevChar)) {
                total = -1;
            } else{
                charRepeat = 1;
                total += curRomanValue;
            }
            prevChar = curChar;
            if (total == -1) {
                break;
            }
        }
        return total;
    }
}
