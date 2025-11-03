import java.util.*;
public class FrequencyofEach {
  public static void frequency(String str){
    int[] freq= new int[26];
    for(char ch: str.toCharArray()){
        if(ch>='a' && ch<='z')
        freq[ch-'a']++;
    }
    for(int i=0;i<26;i++){
        if(freq[i]>0){
            System.out.println((char) (i+'a') + " : " + freq[i]);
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
