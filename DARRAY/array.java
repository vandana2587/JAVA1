package  DARRAY;
import java.util.*;
public class array {
    public static boolean search(int matrix[][],int key) {
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(matrix[i][j]==key){
                    System.out.println("found at call("+i+","+"j");
                    return true;
            }
        
    }
    public static void main(String[] args) {
        int matrix[][]=new int[3][3];
        int m=matrix.length,n=matrix[0].length;
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(matrix[i][j]);
               
    }
    System.out.println();
    
}
search(matrix,int key);
    }
}
    }
}