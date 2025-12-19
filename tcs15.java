import java.util.*;

public class tcs15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Take input
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int t = sc.nextInt();
        int sum = 0 ;int start = 0;
        for(int end =0;end<n; end++){
         sum = sum + arr[end];
         while(sum > t && start <= end){
            sum = sum - arr[start];
            start++;
         }
         if(sum == t){
            System.out.print("success :" +start+ "to" +end );javac tcs15.java
         }else{
            System.out.print(" false");
         }
        }
    }
}