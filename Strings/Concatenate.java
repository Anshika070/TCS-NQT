import java.util.*;
public class Concatenate {
    public static String concatenate(String s1, String s2){
        String res= s1 + s2;
        return res;
    }
    

    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        String s1=scn.nextLine();
        String s2=scn.nextLine();
        System.out.print(concatenate(s1,s2));
    }
}
