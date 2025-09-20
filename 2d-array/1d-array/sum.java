import java.util.*;
public class sum{
    public static void main(String[] args){
        int sum =0;
        int arr[] = {12,23,34,45,89,90};
        for(int i =0; i<arr.length; i++){
            sum = sum + arr[i];
        }
        System.out.println("the sum will be: "+sum);
    }
}