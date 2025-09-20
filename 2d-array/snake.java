import java.util.*;
public class snake {
    public static void main(String[] args) {
        int[][]arr= {{10,20,30,40},{50,60,70,80},{27,29,47,48},{32,33,39,50}};
        int m = arr.length;
        int n = arr[0].length;
        for(int i =0; i<m; i++){
            if(i%2==0){
                for(int j=0; j<n; j++){
                    System.out.print(arr[i][j]+" ");
                }
            }
            else{
                for(int k=n-1; k>=0;k--){
                    System.out.print(arr[i][k]+" ");
                }
            }
        }
        System.out.println();
    }
}
