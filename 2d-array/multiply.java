import java.util.*;
public class multiply {
    public static void main(String[] args) {
        int [][]a = {{1,2},{3,4}};
        int [][]b = {{-2,1},{3,0}};
        int c[][] = new int[a.length][b[0].length];
        int n = a.length;
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                for(int k=0; k<n; k++){
                    c[i][j]+= a[i][k]*b[k][j];
                }
            }
        }
        for(int i=0; i<c.length; i++){
             for( int j=0; j<c[0].length; j++){
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
    }
}
