import java.util.*;
public class subarray {
    public static void subarrays(int number[]){
        int ts = 0;
        for(int i=0; i<number.length;i++){
            int start =i;
            for(int j=i;j<number.length;j++){
                int end =j;
                for(int k = start; k<=end;k++){
                    System.out.println("("+number[start]+","+number[end]+")");
                    
                }
                ts++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.print("the total subarray will be: "+ts);

    }
    public static void main(String[] args) {
        int arr[] = {2,4,6,8,10};
        subarrays(arr);

    }
}
