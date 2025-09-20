import java.util.*;
public class sum {
    public static void main(String[] args) {
        int sum =0;
        int arr[][]= {{1,2,3,4},{5,6,7,8},{12,9,10,8}};
        for(int[] arrid:arr){
            for(int ele:arrid){
                sum = sum +ele;
            }
        }
       System.out.println("the sum will be: "+sum);
    }
}
