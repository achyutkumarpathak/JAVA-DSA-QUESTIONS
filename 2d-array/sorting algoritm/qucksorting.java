import java.util.*;
public class qucksorting {
    public static int partion(int[] crr, int st , int end){
        int idx = st-1;
         int pivot = crr[end];

         for (int j=st; j<end;j++){
            if(crr[j]<=pivot){
                idx ++;
                int temp = crr[j];
                crr[j]=crr[idx];
                crr[idx]=temp;
            }
         }
         idx++;
         int temp = crr[end];
         crr[end] = crr[idx];
         crr[idx]= temp;
         return idx;
    }
    public static void quicksort(int[] brr, int st, int end){
        if(st<end){
            int pvtidx = partion(brr,st,end);
            quicksort(brr, st, pvtidx-1);
            quicksort(brr, pvtidx+1, end);
        }
    }
    public static void main(String[] args) {
        int[] arr = {12,31,35,8,32,17};
        System.out.println("before sorting");
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        quicksort(arr,0,arr.length-1);
        System.out.println("after sorting: ");
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}