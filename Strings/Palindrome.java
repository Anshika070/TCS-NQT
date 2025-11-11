import java.io.*;

public class Palindrome {
    public static void palindrome(String str) {
        
        str = str.toLowerCase().replaceAll("\\s+", "");
        
        int i = 0;
        int j = str.length() - 1;

        boolean isPalindrome = true;

        while (i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                isPalindrome = false;
                break;
            }
            i++;
            j--;
        }

        if (isPalindrome) {
            System.out.println(str + " is a palindrome");
        } else {
            System.out.println(str + " is not a palindrome");
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter a string: ");
        String input = br.readLine();
        palindrome(input);
    }
}
