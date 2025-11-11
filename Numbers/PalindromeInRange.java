import java.util.Scanner;

public class PalindromeInRange {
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
        int m=scn.nextInt();
        int n=scn.nextInt();
        for(int i=m;i<n;i++){
            if(palindrome(i))
            System.out.print(i +" ");
        }
        
    }
}

