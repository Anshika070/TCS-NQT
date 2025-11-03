import java.util.Scanner;

public class FrequencyOfAllCases {
    public static void frequency(String str){
    int[] freqLower= new int[26];
    int[] freqUpper= new int[26];
    for(char ch: str.toCharArray()){
        if(ch>='a' && ch<='z')
        freqLower[ch-'a']++;
        else if(ch>='A' && ch<='Z')
        freqUpper[ch-'A']++;
    }
    for(int i=0;i<26;i++){
        if(freqLower[i]>0){
            System.out.println((char) (i+'a') + " : " + freqLower[i]);
        }
    }
     for(int i=0;i<26;i++){
        if(freqUpper[i]>0){
            System.out.println((char) (i+'A') + " : " + freqUpper[i]);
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


