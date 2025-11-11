import java.util.*;
public class Palindrome {
    public static boolean palindrome(int number){
        int n=number;
        int lastdigit;
        int revnum=0;
        while(n>0){
            lastdigit=n%10;
            revnum=revnum*10 + lastdigit;
            n=n/10;
        }
  return (number==revnum);
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        System.out.print(palindrome(n));
    }
}
