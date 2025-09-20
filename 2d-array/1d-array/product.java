// import java.util.*;
// public class product {
//     public static void main(String[] args) {
//         int arr[]= {1,2,3,4,5};
//         int prod = 1;

//         for(int i=0; i<arr.length;i++){
//             prod = prod * arr[i];
//         }
//         System.out.println(prod);
//     }
// }
// import java.util.*;
// public class product {

//     public static void main(String[] args) {
//         int arr[] = {12,23,34,45,66};
//         int min = Integer.MAX_VALUE;
//         for(int i=0; i<arr.length; i++){
//             if(arr[i]<min){
//                 min  = arr[i];
//             }
//         }
//         System.out.println(min );

//     }
// }

// import java.util.*;

// public class product {

//     public static void main(String[] args) {
//         int arr[]= {12,23,34,45,56,66};
//         for(int i=0; i<arr.length;i++){
//             if(i%2!=0){
//                 arr[i]= arr[i]*2;
//             }
//             else{
//                 arr[i]= arr[i]+10;
//             }
//         }
//          for(int ele: arr){
//         System.out.println(ele+" ");
//     }
// }
// }

// import java.util.*;
// public class product {

//     public static void main(String[] args) {
//         int arr[]= {12,23,4,5,6,7,89,10};
//         int target = 4;
//         boolean found = false;
//         for(int i = 0; i<arr.length; i++){
//             if(arr[i]==target){
//                 found = true;
//                 System.out.println("the target is found "+target+"at index "+i);
//                 break;
//             }
//         }
//         if(found==false){
//             System.out.println("the target is not found ");
//         }
        
//     }
// }
// import java.util.*;
// public class product {

//     public static void main(String[] args) {
//         int arr[]= {1,2,3,4,5,6,7};
//         int target = 5;
//         int n = arr.length;
//         for(int i=0; i<n; i++){
//             for(int j=i+1; j<n; j++){
//                 if(arr[i]+arr[j]==target){
//                     System.out.println("the sum is present ("+arr[i]+","+arr[j]+")");
//                 }
//             }
//         }
//     }
// }

// import java.util.*;
// public class product {

//     public static void main(String[] args) {
//         int arr[]= {1,2,3,4,5,6,7,8,9,10};
//         int max = Integer.MIN_VALUE;
//         int smax = -1;
//         for(int i=0; i<arr.length; i++){
//             if(arr[i]>max){
//                 max = arr[i];
//             }
//       }
//       System.out.println("the maximum will be: "+max);
//       for(int i=0; i<arr.length; i++){
//         if(arr[i]>smax && arr[i]!=max){
//             smax = arr[i];
//         }
//       }
//       System.out.println("the second maximum will be: "+smax);
//     }
// }

// import java.util.*;
// public class product {

//     public static void main(String[] args) {
//         int arr[] = {12,23,34,45,43,46,76,56};
//         int n = arr.length;
//         int i=0; int j=n-1;
//         while(i<j){
//             int temp = arr[i];
//             arr[i]= arr[j];
//             arr[j]= temp;
//             i++;
//             j--;
//         }
//         for(int ele:arr){
//             System.out.println(ele+ " ");
//         }
//     }
// }/

// import java.util.*;
// public class product {

//     public static void rotate(int arr[],int d ){
//         int n = arr.length;
//         d = d%n;
//         reverse(arr,0,d-1);
//         reverse(arr,d,n-1);
//         reverse(arr,0,n-1);

//     }
//     public static void reverse(int brr[],int si , int ei) {
//         int m = brr.length;
//         while (si<ei) {
//             int temp = brr[si];
//             brr[si]= brr[ei];
//             brr[ei]= temp;
//             si++;
//             ei--;

            
//         }
        
        
//     }
//     public static void main(String[] args) {
//         int arr[] = {7,3,9,1};
//         int target = 9;
//         rotate(arr, target);
//         for(int ele:arr){
//             System.out.println(ele+ " ");
//         }
//     }
// }
import java.util.*;
public class product {
public static void main(String[] args) {
    int arr[]= {1,2,3,4,6};
    int n = arr.length+1;
    int sum = n*(n+1)/2;
    int arrsum = 0;
    for(int i=0; i<n-1; i++){
        arrsum = arrsum + arr[i];
    }
    int resutl = sum -arrsum;
    System.out.println("the missing number is: "+resutl);
}
    
}