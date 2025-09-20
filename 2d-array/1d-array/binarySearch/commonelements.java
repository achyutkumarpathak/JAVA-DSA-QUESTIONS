// this method is returning common element but in int/arr format

// import java.util.*;


// public class commonelements {
//     public static void main(String[] args) {
//         int arr[]= {3,4,2,2,4};
//         int brr[]={3,2,2,7};
//        ArrayList<Integer> ans = new ArrayList<>();
//         Arrays.sort(arr);
//         Arrays.sort(brr);
//         int i = 0, j=0;
//         while(i<arr.length && j<brr.length){
//             if(arr[i]==brr[j]){
//                ans.add(arr[i]);
//                i++;
//                j++;
//             }
//             else if (arr[i]<brr[j]){
//                 i++;
//             }
//             else{
//                 j++;
//             }
//         }
//         System.out.print("the common elements will be: ");
//         for(int ele:ans){
//             System.out.print(ele+" ");
//         }
//     }
// }
//  this method is returning values through arraylist/list
import java.util.*;
public class commonelements {
    public static ArrayList<Integer>findingcommonelements(int[] arr, int[] brr){
        int i=0 , j=0;
        Arrays.sort(arr);
        Arrays.sort(brr);
        ArrayList<Integer> ans  = new ArrayList<>();
        while(i<arr.length && j<brr.length){
            if(arr[i]==brr[j]){
                ans.add(arr[i]);
                i++;
                j++;
            }
            else if(arr[i]<brr[j]){
                i++;
            }
            else{
                j++;
            }
        }
        return ans;

    }
    public static void main(String[] args) {
        int arr[]= {3,4,2,2,4};
        int brr[]= {3,2,2,7};
         ArrayList<Integer> result = findingcommonelements(arr, brr);
         System.out.println(result); 
        
    }
}
