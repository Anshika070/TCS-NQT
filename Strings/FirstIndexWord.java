import java.util.*;
import java.lang.*;
public class FirstIndexWord {
    public static int firstindex(String s1, String s2){
        int idx=s1.indexOf(s2);
        return idx;
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        String s1=scn.nextLine();
        String s2=scn.nextLine();
        System.out.print(firstindex(s1,s2));
    }
}
