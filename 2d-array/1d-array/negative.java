import java.util.*;
public class negative{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array: ");
        int n = sc.nextInt();
        int arr[] = new int[n] ;
        System.out.println("enter elements of array:");

        for(int i =0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
         System.out.println("the elements of array:");

        for(int i =0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        boolean flag = false;
        for(int i =0;i<arr.length;i++){
            if(arr[i]<0){
                System.out.println("the negative no. is : "+arr[i]);
                flag = true;
                
            }
          
        }
        if(flag==false) System.out.println("there is no negative no.");        

    }
}