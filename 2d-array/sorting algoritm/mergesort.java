import java.util.*;
public class mergesort {
    public static void conquer( int[]brr,int si,int mid,int ei){
        int merged[] = new int[ei-si+1];
        int idx1 = si;
        int idx2 = mid+1;
        int x =0;
        while(idx1<=mid && idx2<=ei){
            if(brr[idx1]<=brr[idx2]){
                merged[x++]= brr[idx1++];
            }
            else{
                merged[x++]= brr[idx2++];
            }
        }
        while(idx1<=mid){
            merged[x++]= brr[idx1++];
        }
        while(idx2<=ei){
            merged[x++]= brr[idx2++];
        }
        for(int i=0,j=si; i<merged.length; i++,j++){
            brr[j]=merged[i];
        }

    }
    public static void divide(int []arr, int si , int ei){
        if(si>=ei){
            return ;
        }
        int mid = si + (ei-si)/2;
        divide(arr, si, mid);
        divide(arr,mid+1,ei);
        conquer(arr,si,mid,ei);
    }
    public static void main(String[] args) {
        int arr[] = {6,3,9,5,2,8};
        int n = arr.length;
        divide(arr,0,n-1);
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
