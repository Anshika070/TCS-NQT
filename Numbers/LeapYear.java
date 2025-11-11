import java.util.*;
public class LeapYear {
    public static boolean leapyear(int n){
        if(n%4==0 && n%100!=0 || n%400==0){
            return true;
        }
        return false;
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        System.out.print(leapyear(n));
    }
}
