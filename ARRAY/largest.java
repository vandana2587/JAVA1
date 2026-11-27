package ARRAY;

import java.util.Scanner;

public class largest {
    public static int largest(int numbers[]){
int largest=Integer.MIN_VALUE;
for(int i=0;i<numbers.length;i++){
    if(largest<numbers[i]){
        largest=numbers[i];
    }
    if(smallest>numbers[i]){
        
    }
}
return largest;
    }
    public static void main(String[] args) {
        int numbers[]= new int[50];
        System.out.println("enter your array");
         Scanner sc=new Scanner(System.in);
        for(int i = 0; i < 3; i++){
            int nums = sc.nextInt();
            numbers[i] = nums;
        }
        System.out.println("largest value is"+largest(numbers));
    }
    
}
