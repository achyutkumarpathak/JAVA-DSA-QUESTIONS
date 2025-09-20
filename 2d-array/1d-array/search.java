import java.util.*;
public class search{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {12,23,34,32,21,78};
        int target = 34;
        boolean flag = false;
        int found = -1;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==target){
                flag = true;
                found = i;
                
            }
        }
        if(flag==true){
            System.out.println("the target is found at index"+found);
        }
        else{
            System.out.println("the target is not found ");
        }
    }
}