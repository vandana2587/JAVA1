package ARRAY;
import java.util.*;
public class arguement {
    public static void update(int marks[], int nonChangable){
        for(int i=0;i<marks.length;i++){
            marks[i]=marks[i]+1;
        }
    }
    public static void main(String[] args) {
        int marks[]={97,98,99};
        int nonChangable=5;
        update(marks,nonChangable);
        System.out.println(nonChangable);

    }
    
}
