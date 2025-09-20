import java.util.*;
public class merged2sortedarray {
    public static void merge(int a[], int b[], int c[]){
        int i=0; int j=0; int k=0;
        while(i<a.length && j<b.length){
            if(a[i]<b[j]){
                c[k]=a[i];
                i++;
            }
            else{
                c[k] = b[j];
                j++;
                
            }
            k++;
        }
        if(i==a.length){  // a ke element khatam ho gye h toh b ke bache hue ko ko c[k] me daal do
            while(j<b.length){
                c[k++]= b[j++];
            }
        }
        else{    // b ke element khatam ho gye h toh a ke bache hue ko ko c[k] me daal do
            while(i<a.length){
                c[k++]= a[i++];
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {2,5,6,9};
        int brr[]= {1,3,4,5,7,8};
        int crr[] = new int[arr.length+brr.length];
        for(int ele:crr){
            System.out.print(ele+" ");
        }
        System.out.println();
        merge(arr,brr,crr);
        for(int ele:crr){
            System.out.print(ele+" ");
        }

    }
}
