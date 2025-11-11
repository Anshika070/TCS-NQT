import java.util.*;
public class SumOfDigits {
    public static int sum(int n){
        int sum=0;
        while(n!=0){
            int ld=n%10;
            sum+=ld;
            n/=10;
        }
     return sum;
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        System.out.print(sum(n));
    }
}
