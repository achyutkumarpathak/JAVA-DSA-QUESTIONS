import java.util.*;
public class binarysearching {
    public static int searching(int arr[], int target){
        int i=0; int j=arr.length-1;
          while(i<=j){
            int mid = (i+j)/2;
            if(arr[mid]==target){
               return mid;
            }
            else if(arr[mid]>target){ // THSI IS IN DECREASING ORDER
               i = mid+1;
            }
            else{
               j = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {10,9,8,7,6,5,4,3,2,1};
        int target = 7;
        System.out.println(searching(arr, target));
        
      
    }
}
