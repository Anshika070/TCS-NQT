import java.util.*;
public class ChangeCase {
    public static String solve(String s1){
        StringBuilder ans=new StringBuilder();
        int ascii;
        for(int i=0;i<s1.length();i++){
         ascii=(int)(s1.charAt(i));
        
        if(ascii>=65 && ascii<=90){
            ans.append((char)(ascii+32));
        }
        if(ascii>=97 && ascii<=122){
            ans.append((char)(ascii-32));
        }
        else if(s1.charAt(i)==' ')
        ans.append(' ');
    }
        return ans.toString();
    }
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        String s1=scn.nextLine();
        System.out.print(solve(s1));
    }
}
