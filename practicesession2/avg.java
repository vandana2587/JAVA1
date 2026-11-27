package practicesession2;
import java.util.*;
public class avg {
    public static float avgof3num(int a, int b,int c) {
        float avg=(a+b+c)/3;
        return avg;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        System.out.println(avgof3num(a,b,c));
    }
    
}
