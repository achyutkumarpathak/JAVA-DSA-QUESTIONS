import java.util.*;
public class pascaltriangle {

    public static void main(String[] args) {
        int n = 7;
  ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
  for(int i=0; i<n; i++){
ArrayList<Integer> a = new ArrayList<>();
    for(int j=0;j<=i;j++){
        a.add(0);
    }
     arr.add(a);

  }
  for(int x =0; x<n; x++){
    for(int y =0; y<=x; y++){
        if(y==0 || y ==x){
            arr.get(x).set(y,1);
        }
        else{
            int up = arr.get(x-1).get(y);
            int upleft = arr.get(x-1).get(y-1);
            arr.get(x).set(y,up+upleft);
        }
    }
  }
  for(ArrayList<Integer> row: arr){
    System.out.println(row+ " ");
  }
 
    }
}