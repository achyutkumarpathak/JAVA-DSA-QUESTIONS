import java.util.*;
public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]= {12,23,34,44,56};
        int i=0, j=arr.length-1;

        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j]= temp;
            i++;
            j--;
        }
        System.out.println("the reversed element will be: ");
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
