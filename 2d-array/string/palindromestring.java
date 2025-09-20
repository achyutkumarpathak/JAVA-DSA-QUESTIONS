import java.util.*;
public class palindromestring {
    public static boolean palindrome(String s){
        int i=0;
        int j=s.length()-1;
        while(i<=j){
            if(s.charAt(i)==s.charAt(j)){
                i++;
                j++;
                return true;
            }
            else{
                return false;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        String s = "achyut";
       System.out.println(palindrome(s)); 
    }
}
