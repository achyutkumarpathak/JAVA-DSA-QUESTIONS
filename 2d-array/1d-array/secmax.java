import java.util.*;
public class secmax{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[]= {12,23,43,55,67};
        int max = Integer.MIN_VALUE;
        int secmax = -1;
        int maxindex = 0;
        int secmaxindex = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
                maxindex = i;
            }
        } 
         System.out.println("the maximum element will be: "+max);
        System.out.println("the maximum element will be: "+maxindex);
        for(int i=0; i<arr.length; i++){
            if(arr[i]>secmax && secmax!=max){
                secmax = arr[i];
                secmaxindex = i;
            }
        }
        System.out.println("the second maximum element will be: "+secmax);
        System.out.println("the second maximum element will be: "+secmaxindex);
    }
}