import java.util.*;
public class squareroot {
    public static int findingsquare(int n){
        if(n==0) return 0;
        int lo = 1, hi = n;
        while(lo<=hi){
            int mid = lo+ (hi-lo)/2;
            if(mid*mid==n) return mid;
            else if (mid*mid > n) hi = mid-1;
            else lo = mid +1;
        }
        return hi;
    }
    public static void main(String[] args) {
        int n = 25;
        int result = findingsquare(n);
        System.out.println("the square root will be: "+result);
    }
}
