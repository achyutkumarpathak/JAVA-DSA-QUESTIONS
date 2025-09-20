import java.util.*;
public class unionof2sortedarray {
    public static void merge( ArrayList<Integer> ans,int arr[],int brr[]){
        int i =0 ,j=0 ;
        while(i<arr.length && j<brr.length){
            if(arr[i]==brr[j]){
                ans.add(arr[i]);
                i++;
                j++;
            }
            else if(arr[i]<brr[j]) {
               ans.add(arr[i]);
                i++;
            }
            else{
                ans.add(brr[j]);
                j++;
            }
          
        }
        if(i==arr.length){
            while(j<brr.length){
                ans.add(brr[j]);
                j++;
            }
        }
       else if(j==brr.length){
        while (i<arr.length) {
            ans.add(arr[i]);
            i++;
        }
       }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int brr[]={1,2,3,6,7};
        ArrayList<Integer> ans = new ArrayList<>();
        
        merge(ans, arr, brr);
        for(int ele:ans){
            System.out.print(ele+ " ");
        }
    }
}
