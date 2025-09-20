import java.util.*;
public class oddindex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {12,23,34,45,56,67};
        for(int i =0; i<arr.length;i++){
            if(i%2==0){
                arr[i] = arr[i]+10;
                System.out.println(arr[i]);
            }
            else{
                arr[i] = arr[i]*2;
                System.out.println(arr[i]);
            }
        }
    }
}
