package practicesession2;
import java.util.*;
public class palindrome {
    public static boolean isPalindrome(int n) {
        int reversen=0;
        while(n!=0){
            int lastdigit=n%10;
            n=n/10;
            reversen=reversen*10+lastdigit;
        }
        return reversen==n;
    }
    public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    System.out.println(isPalindrome(num));
}
}