import java.util.*;
public class missing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,4,5,6};
        int n = arr.length+1;
        int sum = n*(n+1)/2;
        int missing = 0;
        int arrsum = 0;
        for(int ele:arr){
            arrsum = arrsum+ele;
        }
        missing = sum -arrsum;
        System.out.println("the missing number will be: "+missing);

    }
}
