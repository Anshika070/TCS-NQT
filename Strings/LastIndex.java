import java.util.*;
import java.lang.*;
public class LastIndex {
    public static int lastindex(String s1, String s2){
        int idx=s1.lastIndexOf(s2);
        return idx;
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        String s1=scn.nextLine();
        String s2=scn.nextLine();
        System.out.print(lastindex(s1,s2));
    }
}