package StringDigitExtractor;

public class StringDigitExtractor {

    public static String extractLetters(String input) {

        String lettersOnly = "";

        for (int i = 0; i < input.length(); i++) {
            char symbol = input.charAt(i);

            if (!(symbol >= '0' && symbol <= '9')) {
                lettersOnly = lettersOnly + symbol;
            }
        }

        return lettersOnly;
    }

    public static void main(String[] args) {

        String example = "k9eti1234";

        String extractLetters = extractLetters(example);

        System.out.println(extractLetters);
    }
}
