import java.util.*;
public class pairs{
    public static void pair(int a[]){
        int tp =0;
        for(int i=0; i<a.length;i++){
            int curr = a[i];
            for(int j=i+1; j<a.length;j++){
                System.out.print("("+curr+","+a[j]+")");
                tp++;
            }
        }
        System.out.println();
        System.out.println("the total pairs will be: "+tp);
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        pair(arr);

    }
}