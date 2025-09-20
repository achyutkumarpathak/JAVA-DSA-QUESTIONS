import java.util.*;
public class segrate01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]= {1,0,0,1,0,1,1,0};
        int noz =0;
        int noo =0;
        for(int ele:arr){
            if(ele==0) noz++;
            else noo++;
        }
        for(int i=0; i<noz;i++){
            arr[i]=0;
        }
        for(int i=noz; i<arr.length;i++){
            arr[i]=1;
        }
        for(int ele:arr)
        {
            System.out.print(ele+" ");
        }
        
    }
}
