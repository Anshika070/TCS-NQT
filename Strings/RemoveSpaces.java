public class RemoveSpaces {
    public static String remove(String str){
        StringBuilder sb=new StringBuilder();
        for(char ch: str.toCharArray()){
            if(ch==' '){
                continue;
            }
            sb.append(ch);
        }
        return sb.toString();
    }
        public static void main(String[] args){
            String str= " I aM Anshika";
            System.out.println(remove(str));
        
    }
}


