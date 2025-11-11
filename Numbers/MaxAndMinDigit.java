import java.util.*;
public class MaxAndMinDigit {
    public static void minandmax(int n){
    int min=9;
    int max=0;
    while(n!=0){
        int ld=n%10;
        if(ld>max) max=ld;
        else if(ld<min) min =ld;
        n=n/10;
    }
    System.out.println(max);
    System.out.println(min);
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        minandmax(n);
    }
}
