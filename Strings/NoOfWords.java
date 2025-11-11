import java.util.*;
public class NoofWords {
    public static int count(String s1){
        int cnt=0;
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)==' ')
            cnt++;
        }
        return cnt+1;
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        String s1=scn.nextLine();
        System.out.print(count(s1));
    }
}
