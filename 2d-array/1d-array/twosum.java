import java.util.*;
public class twosum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]= {1,5,8,-3};
        int target = 9;
        boolean found = false;
        for(int i=0; i<arr.length; i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    found = true;
                    break;
                }
               
            }
        }
        if(found==true){
            System.out.println("the target will be present");
        }
        else{
            System.out.println("not present");
        }
    }
}
