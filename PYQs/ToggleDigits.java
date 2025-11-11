import java.util.*;
public class ToggleDigits {
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        int val=0;
        int power=0;
         ArrayList<Integer> arr= new ArrayList<>();
        while(n>0){
            if(n%2==0) arr.add(0);
            else arr.add(1);
            n/=2;  //0101 ->1010
                }
                for(int i=arr.size()-1;i>=0;i--){
                  if (arr.get(i) == 1)
                  arr.set(i, 0);
                 else
                 arr.set(i,1); //1010->0101
                }
             for(int i=0;i<arr.size();i++){
                val+=arr.get(i)*Math.pow(2,i); 
                // power++;
             }   
             System.out.println(val);
    }
}
