import java.util.*;
public class Prime {
    public static boolean prime(int number){
        if (number <= 1) return false;
        if (number == 2) return true;
        int cnt=0;
       for(int i=2;i<=Math.sqrt(number);i++){
        if(number%i==0) {
            return false;
        }
       }
       
       return true;
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        System.out.print(prime(n));
    }
}


