package HOMEWORK;
import java.util.*;
public class gst {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE COST OF PEN");
        float pen=sc.nextFloat();
        System.out.println("ENTER THE COST OF PENCIL");
        float pencil=sc.nextFloat();
        System.out.println("ENTER THE COST OF ERASER");
        float eraser=sc.nextFloat();
        float sum=(pen+pencil+eraser);
        System.out.println("THE TOTAL SUM OF 3 PRODUCTS IS "+sum);
        double gst=sum*18/100;
        double total_final_amount=sum+gst;
        System.out.println("AFTER ADDING 18% GST TO THE PRICE THE OVERALL PRICE IS "+total_final_amount);
        
    }
    
}
