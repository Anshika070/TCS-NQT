public class RemoveVowels {
    public static String remove(String str){
        StringBuilder sb=new StringBuilder();
        for(char ch: str.toCharArray()){
            if(ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O'||ch=='u'||ch=='U'){
                continue;
            }
            sb.append(ch);
        }
        return sb.toString();
    }
        public static void main(String[] args){
            String str= "I aM Anshika";
            System.out.println(remove(str));
        
    }
}
