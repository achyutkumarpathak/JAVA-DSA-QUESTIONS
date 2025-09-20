import java.util.*;
public class mineleoutofallmaxele {
    public static void main(String[] args) {
        int [][] arr= {{2,3,5,4,3,4},{3,3,5,14,2,2,},{1,11,36,5,1,2},{1,1,2,5,41,4}};
        int min = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            int max = Integer.MIN_VALUE;
            for(int j=0; j<arr[i].length; j++){
                if(arr[i][j]>max){
                    max = arr[i][j];
                }
            }
            if(min>max){
                min = max;
            }
        }
                    System.out.println("the minimum element will be: "+min);


    }
}
