import java.util.*;
public class min{
    public static void main(String[] args){
        int min = Integer.MAX_VALUE;
        int arr[] = {12,98,10,2,13,23,78,76,54};
        for(int i= 0 ; i<arr.length; i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }
        System.out.println("the minimum will be: "+min);
    }
}