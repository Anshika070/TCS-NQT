import java.util.Scanner;

public class CountVowelsSpacesConsonants {
    public static void count(String str){
        String s=str.toLowerCase();
        int space=0;
        int vowels=0;
        int consonants=0;
        for(char ch:s.toCharArray()){
            if(ch==' ')
            space++;
            else if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            vowels++;
            else if(ch>='a' && ch<='z')
            consonants++;
        }
    
   
        System.out.print("Spaces :" +space + "Vowels:" +vowels + "Consonants :" +consonants);
    }
        public static void main(String[] args){
            Scanner scn=new Scanner(System.in);
            String str=scn.nextLine();
            count(str);
            scn.close();
            }
}
