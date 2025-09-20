import java.util.*;
public class secmax02 {
    public static void main(String[] args) {
        int arr[]= {25,16,38,10,35,48,20,50};
        int max = Integer.MIN_VALUE;
        int smax = -1;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        System.out.println("the maximum will be: "+max);
        for(int j=0; j<arr.length;j++){
            if((arr[j]>smax) && (smax!=max)){
                smax = arr[j];
            }
        }
        System.out.println("the second maximum will be: "+smax);

    }
}
