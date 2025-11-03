import java.util.*;
public class NonRepeating {
  public static void frequency(String str){
    str=str.toLowerCase();
    int[] freq= new int[26];
    for(char ch: str.toCharArray()){
        if(ch>='a' && ch<='z')
        freq[ch-'a']++;
    }
    for(int i=0;i<26;i++){
        if(freq[i]==1){
            System.out.print((char) (i+'a') +" ");
        }
    }
    

  }  
  public static void main(String[] args){
    Scanner scn=new Scanner(System.in);
    String str=scn.nextLine();
    frequency(str);
    scn.close();
  }
}

