import java.util.*;
public class transpose {

    public static void main(String[] args) {
        // this is a non-square matrix where row and column are same so we have to take an extra array
        int [][] arr = {{12,15,3,6,2},{2,16,0,8,5},{1,70,13,6,2}};
        int m = arr.length;
        int n = arr[0].length;
        int [][] transpose = new int[n][m];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                transpose[j][i]=arr[i][j];
            }
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
        // this is for square matrix
        // for(int i=0; i<m; i++){
        //     for(int j=n-1; j>=0; j--){
        //         System.out.print(arr[i][j]+" ");
        //     }
        //     System.out.println();
        // }
    }
}