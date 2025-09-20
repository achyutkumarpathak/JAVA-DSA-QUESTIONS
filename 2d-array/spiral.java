import java.util.*;
public class spiral {

    public static void main(String[] args) {
    int[][] arr= {{1,2,3,4,5,6,7},{8,9,10,11,12,13,14},{15,16,17,18,19,20,21},{22,23,24,25,26,27,28},{29,30,31,32,33,34,35},{36,37,38,39,40,41,42}};
        int minrow = 0;
        int maxrow = arr.length-1;
        int maxcol = arr[0].length-1;
        int mincol = 0;
        System.out.println("before spirally traversing:");
        for(int i=0; i<arr.length;i++){
            for(int j=0; j<arr[0].length;j++){
                System.out.print(arr[i][j]+" ");
            }
        }
          System.out.println("after spirally traversing");

        while((minrow<=maxrow) && (mincol<=maxcol)){
            for(int i=mincol; i<=maxcol; i++){
                System.out.print(arr[minrow][i]+ " ");
            }
            minrow++;
            for(int j=minrow; j<=maxrow; j++){
                System.out.print(arr[j][maxcol]+ " ");
            }
            maxcol--;
            for(int k=maxcol; k>=mincol; k--){
                System.out.print(arr[maxrow][k]+ " ");
            }
            maxrow--;
            for(int y = maxrow; y>=minrow; y--){
                System.out.print(arr[y][mincol]+ " ");
            }
            mincol++;

        }
       
    }
}