package practicesession2;
import java.util.*;
public class function {
    public static int sumofnumbers(int n){
        int sum=0;
        for(int i=1;i<=n;i++){
             sum+=i;
            }
            return sum;
        }
    

public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a number:");
        int n=sc.nextInt();
   int result=sumofnumbers(n);
        System.out.println("Sum="+result);
    }
}




