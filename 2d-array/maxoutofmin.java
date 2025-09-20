import java.util.*;
public class maxoutofmin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] arr= {{2,3,6,4,3,4},{3,3,5,14,2,2},{1,11,3,5,1,8},{1,1,2,5,41,4}};
        int min = Integer.MAX_VALUE;
        for(int i=0; i<arr.length;i++){
            int max = Integer.MIN_VALUE;
            for(int j=0; j<arr.length; j++){
                if(arr[i][j]>max){
                    max = arr[i][j];
                }
                
            }
            if(max<min){
                min = max;
            }
            System.out.println("the minimum will be: "+min);
            break;
           
        }
    }
}
