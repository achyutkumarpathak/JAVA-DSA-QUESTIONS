import java.util.*;
public class spirallytraversingmatrix {
    public static void main(String[] args) {
        int[][] arr= {{1,2,3,4,5,6,7},{8,9,10,11,12,13,14},{15,16,17,18,19,20,21},{22,23,24,25,26,27,28},{29,30,31,32,33,34,35},{36,37,38,39,40,41,42}};
        int n = arr.length;
        int m = arr[0].length;
        int minrow = 0;
        int maxrow = n-1;
        int mincol = 0;
        int maxcol = m-1;
        while (minrow<=maxrow && mincol<=maxcol){
            for(int i=mincol ; i<=maxcol; i++){
                System.out.print(arr[minrow][i]+" ");
            }
            minrow++;
            for(int j=minrow; j<=maxrow; j++){
                System.out.print(arr[j][maxcol]+" ");
            }
            maxcol--;
            for(int k=maxcol; k>=mincol; k--){
                System.out.print(arr[maxrow][k]+" ");
            }
            maxrow--;
            for(int y = maxrow; y>=minrow; y--){
                System.out.print(arr[y][mincol]+" ");
            }
            mincol++;
        }
    }
}


