package ARRAY;
import java.util.*;
public class maxSub {
    public static void maxsub(int numbers[]){
        int currSum=0;
        int maxSum=Integer.MIN_VALUE;

        for(int i=0;i<numbers.length;i++){
            int start=i;
        for(int j=0;j<numbers.length;j++){
            int end=j;
            currSum=0;
            for(int k=0;k<=end;k++){
                currSum+=numbers[k];

            }
            System.out.println(currSum);
            if(maxSum<currSum){
                maxSum=currSum;
            }
            System.out.println();
        }
    }
System.out.println("total subaarays+"+maxSum);
    }
    public static void main(String[] args) {
        int numbers[]={2,4,6,8,10};
        maxsub(numbers);
    }
}

