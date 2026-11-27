package ARRAY;
import java.util.*;
public class index {
    public static int linearSearch(int numbers[],int key){
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==key){
                return i;
            }
}
return -1;
    }
    public static void main(String[] args) {
        int number[]={2,4,6,8,10,12,14,16};
        System.out.println("ENTER YOUR KEY");
        Scanner sc=new Scanner(System.in);
        int key=sc.nextInt();
        int index=linearSearch(number,key);
        if(index==-1){
            System.out.println("not found");
        }else{
            System.out.println("key is at index"+index);
        
    }
}
}
