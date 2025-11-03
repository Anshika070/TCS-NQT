import java.util.*;
public class Anagram {
    public static boolean anagram(String str1, String str2){
    str1=str1.toLowerCase();
    str2=str2.toLowerCase();
    int[] freq= new int[26];
    for(char ch: str1.toCharArray()){
        if(ch>='a' && ch<='z')
        freq[ch-'a']++;
    }
    for(char ch: str2.toCharArray()){
        if(ch>='a' && ch<='z')
        freq[ch-'a']--;
    }
        for(int i=0;i<26;i++){
            if(freq[i]!=0){
                return false;
            }
        }
        return true;
    
    }
 public static void main(String[] args){
    Scanner scn=new Scanner(System.in);
    String str1=scn.nextLine();
    String str2=scn.nextLine();
    System.out.print(anagram(str1,str2));
    scn.close();
  }
}
