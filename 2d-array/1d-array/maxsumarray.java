import java.util.*;  // brute force technique
public class maxsumarray{

    public static void subarraysum(int arr[]){
        int currsum ;
        int maxsum = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=i; j<arr.length;j++){
                currsum =0;
                for(int start =i; start<j;start++){
                    currsum = currsum+arr[start];
                }
                System.out.println(currsum+" ");
                if(currsum>maxsum){
                    maxsum = currsum;
                }
            }
        }
        System.out.println("the maximum subarray will be: "+maxsum);


    }
    public static void main(String[] args) {
        int number[]= {1,-2,6,-1,3};
        subarraysum(number);
        
    }
}