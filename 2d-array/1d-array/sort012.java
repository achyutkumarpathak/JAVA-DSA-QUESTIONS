import java.util.*;
public class sort012 {
    public static void main(String[] args) {
        int arr[] = {0,1,2,0,0,2,1,2};
        int noo =0;
        int noz = 0;
        int not=0;
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        for(int ele:arr){
            if(ele==0) noz++;
            else if(ele==1) noo++;
            else not++;
        }
        for(int i=0; i<noz;i++){
            arr[i]= 0;
        }
        for(int j=noz; j<noz+noo;j++){
            arr[j]= 1;
        }
        for(int k=noz+noo; k<arr.length;k++){
            arr[k]= 2;
        }
        System.out.println();
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
