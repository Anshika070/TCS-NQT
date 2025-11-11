import java.util.*;

public class Factorial {
    public static int factorial(int n){
        int sum=1;
        if(n==0)
        return 1;
        // for(int i=1;i<=n;i++){
        //     sum*=i;
        // }
        // return sum;
        return n*factorial(n-1);
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        System.out.print(factorial(n));
    }
}
