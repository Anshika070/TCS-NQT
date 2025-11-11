import java.util.*;
public class PYQ1 {
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        int cnt=0;
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scn.nextInt();
        }
        for(int i=0;i<n;i++){
         if(arr[i]!=0)
         System.out.print(arr[i] +" ");
         else
         cnt++;
        }
        for(int i=0;i<cnt;i++){
            System.out.print("0 ");
        }
    }
}
