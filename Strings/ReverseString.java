import java.io.*;
import java.util.*;
public class ReverseString {
    public static String reverse(String str){
        Stack<Character> st=new Stack<>();
        for(char ch:str.toCharArray()){
            st.push(ch);
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
        Character ch=st.pop();
        sb.append(ch);
        }
        return sb.toString();
    }
        public static void main(String[] args){
            String str="Anshika";
            System.out.println(reverse(str));
        }
    }

