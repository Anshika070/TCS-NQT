import java.util.*;
public class Perfectno {
    static boolean isPerfect(int n) {
    int sum = 0;
    for (int i = 1; i * i <= n; i++) {
      if (n % i == 0) {
       
        if (i * i == n || i == 1)
          sum = sum + i;
        else sum = sum + i + n / i;

      }
    }
    
    if (sum == n)
      return true;
    else return false;
  }
 public static void main(String[] args){
    Scanner scn=new Scanner(System.in);
    int n=scn.nextInt();
    System.out.print(isPerfect(n));
 }
}
