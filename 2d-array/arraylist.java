import java.util.Scanner;
import java.util.ArrayList;
public class arraylist{
    public static void main(String[] args){
        ArrayList <ArrayList<Integer>> arr= new ArrayList<>();
        ArrayList<Integer> a1 = new ArrayList<>(); 
        a1.add(100);
        a1.add(90);
        a1.add(56);
        ArrayList<Integer> a2 = new ArrayList<>(); 
        a2.add(10);
        a2.add(23);
        a2.add(53);
        ArrayList<Integer> a3 = new ArrayList<>(); 
        a3.add(60);
        a3.add(50);
        a3.add(59);
        arr.add(a1);
        arr.add(a2);
        arr.add(a3);
        System.out.println("the arraylist will be: "+arr);
        a1.remove(a1.size()-1);
        System.out.println("the arraylist will be: "+arr);
        a2.add(99);
        System.out.println("the arraylist will be: "+arr);
    }
}