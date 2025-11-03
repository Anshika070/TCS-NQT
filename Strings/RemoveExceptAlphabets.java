public class RemoveExceptAlphabets {
    public static String remove(String str){
        StringBuilder sb=new StringBuilder();
        for(char ch: str.toCharArray()){
            if((ch>='a' && ch<='z')|| (ch>='A' && ch<='Z')){
                 sb.append(ch);
            }
        
        }
        return sb.toString();
    }
        public static void main(String[] args){
            String str= "I a@M #Anshika";
            System.out.println(remove(str));
        
    }
}


