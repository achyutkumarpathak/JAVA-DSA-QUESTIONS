import java.util.*;
public class selectionsort01 {
    public static void print(int []arr){
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
    public static void main(String[] args) {
        int arr[]={2,4,3,5,7,8,5,9,1};
        print(arr);
        int n = arr.length;
      for(int i=0; i<n; i++){
        int  min = Integer.MIN_VALUE;
        int  mindx = -1;
        for(int j=i; j<n; j++){
            if(arr[j]>min){
                min = arr[j];
                mindx=j;
            }
        }
        int temp = arr[i];
        arr[i] = arr[mindx];
        arr[mindx]= temp;
      }
      System.out.println();
      print(arr);
    }
}
