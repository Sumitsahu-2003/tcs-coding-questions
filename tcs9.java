import java.util.*;
class tcs9{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int product = 1;
        int x = 0;
        for(int i =0 ;i<n ;i++){
             x = n%10;
             product = product*x;
            n = n/10;
        } 
         //product = product*x;
        System.out.println(product);
    }
    
}