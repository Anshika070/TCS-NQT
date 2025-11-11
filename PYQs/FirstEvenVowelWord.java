import java.util.*;

public class FirstEvenVowelWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine().trim();

        String result = findFirstEvenVowelWord(sentence);
        System.out.println(result);

        sc.close();
    }

    static String findFirstEvenVowelWord(String sentence) {
        if (sentence.isEmpty()) return "00";

        String[] words = sentence.split("\\s+"); // split by spaces

        for (String word : words) {
            if (word.isEmpty()) continue;

            char first = Character.toLowerCase(word.charAt(0));

            if (isVowel(first) && word.length() % 2 == 0) {
                return word;
            }
        }

        return "00"; // no match found
    }

    static boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
}
