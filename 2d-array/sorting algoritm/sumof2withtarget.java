import java.util.*;
public class sumof2withtarget {
   
    public static boolean twosum (int brr[], int target){
        Arrays.sort(brr);
        int i=0, j=brr.length-1;
        while (i<j) {
                    int sum = brr[i]+brr[j];

            if(sum==target){
                System.out.println("pairs found"+" "+brr[i]+" "+brr[j]+" ");
                 return true;
            } 
            else if (sum>target) j--;
            else i++;
    }
      return false;
    }

    public static void main(String[] args) {
        int arr[] = {1,4,32,5,7,6,5,8,9,10};
        int target = 12;
      
        boolean found=twosum(arr,target);
        if(!found){
            System.out.println("the pairs does not match");
        }
       
    }
}
