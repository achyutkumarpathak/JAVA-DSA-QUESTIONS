import java.util.*;
public class rotate {
    public static void rotate(int brr[], int d){
        int n = brr.length;
        d= d%n;
        reverse(brr,0,d-1);
        reverse(brr,d,n-1);
        reverse(brr,0,n-1);
    }
    public static void reverse(int crr[],int i , int j){
        while(i<j){
            int temp = crr[i];
            crr[i] = crr[j];
            crr[j]= temp;
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]={12,23,34,55,67,78};
        int target = 3; // mtlb 0 to 2  index tk ka element rotate hua h  
        rotate(arr, target);
        for (int ele:arr){
            System.out.println(ele+" ");
        }

    }
}
