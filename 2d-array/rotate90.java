import java.util.*;
public class rotate90 {
    public static void main(String[] args) {
        int [][]arr = {{1,2,3},{4,5,6},{7,8,9}};
        int n = arr.length;
        for(int i=0; i<n; i++){
            for(int j=0; j<i; j++){
                int temp = arr[i][j];
                arr[i][j]= arr[j][i];
                arr[j][i]= temp;
            }
        }
        for(int col = 0; col<n; col++){
            int  i=0, j=n-1;
            while(i<j){
                int temp = arr[i][col];
                arr[i][col] = arr[j][col];
                arr[j][col]= temp;
                i++;
                j--;
            }
    }
    for(int i=0; i<arr[0].length; i++){
        for(int j=0; j<n; j++){
            System.out.print(arr[i][j]+ " ");
        }
        System.out.println();
    }
}
}