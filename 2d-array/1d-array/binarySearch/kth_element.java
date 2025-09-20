import java.util.*;
public class kth_element {
    public static int kthsmallest(int[]arr, int k){
        int n = arr.length;
        for(int i=0; i<k; i++){ // here we are sorting elemnts till k th element only rather whole array
            int min = Integer.MAX_VALUE;
            int mindx = -1;
            for(int j=i; j<n; j++){
                if(arr[j]<min){
                    min = arr[j];
                    mindx = j;
                }
            }
            int temp  = arr[i];
            arr[i]= arr[mindx];
            arr[mindx]=temp;
        }
        return arr[k-1];
    }
    public static void main(String[] args) {
        int []arr = {7,10,4,3,20,15};
        int k = 5;
        int result =kthsmallest(arr, k);
        System.out.println("the"+k+"th smallest element will be: "+result);
    }
}
