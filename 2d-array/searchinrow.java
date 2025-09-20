import java.util.*;
public class searchinrow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][]= {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
        int target = 20;
        int x = arr.length;
        int y = arr[0].length;
        int i =0; int j=y-1;
        boolean found = false;
        while(i<x && j>=0){
            if(arr[i][j] == target){
           found = true;
           break;
            } 
            else if (arr[i][j]<target) i++;
            else j--;
        }
        
        if(found==true) {
            System.out.println("the target is found ");
        }
        else{
            System.out.println("teh target is not found");
        }
    }
}
