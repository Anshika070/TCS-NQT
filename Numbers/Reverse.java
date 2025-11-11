import java.util.*;
public class Reverse {
    public static int reverse(int number){
        int n=number;
        int lastdigit;
        int revnum=0;
        while(n>0){
            lastdigit=n%10;
            revnum=revnum*10 + lastdigit;
            n=n/10;
        }
  return revnum;
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        System.out.print(reverse(n));
    }
}

