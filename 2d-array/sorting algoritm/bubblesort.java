// this bubble sort is applied for sorting but in descending order
import java.util.*;
public class bubblesort {
    public static void main(String[] args) {
        int []arr = {5,-2,6,7,2,0,7,2};
        int n = arr.length;
        for(int i=0; i<n-1; i++){
            boolean swap = false;
            for(int j=0; j<n-i-1; j++){
                if(arr[j]<arr[j+1]){
                    int tmp = arr[j+1];
                    arr[j+1]= arr[j];
                    arr[j]=tmp;
                    swap = true;
                }
            }
            if(swap==false){
                break;
            }
           
        }
         for(int ele:arr){
                System.out.print(ele+" ");
            }
    }
}
