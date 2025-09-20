import java.util.*;
public class rowwithmaxsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][]= {{1,2,3,4},{5,6,7,8},{12,9,10,8}};
       int maxsum = Integer.MIN_VALUE;
       int maxrow = -1;
       for(int i=0; i<arr.length;i++){
        int sum = 0;
        for(int ele:arr[i]){
            sum = sum + ele;
        }
                 System.out.println("the sum will be: "+sum);
        if(sum>maxsum){
            maxsum=sum;  
            maxrow= i;              
        }
       }
        System.out.println("the maximum sum will be: "+maxsum);
        System.out.println("the maximum row will be: "+maxrow);
       
    }
}
