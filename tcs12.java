import java.util.*;
class tcs12{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc. nextInt();
        int r = sc.nextInt();
        int sum =0;
        int answer = 0;
        int nit = 0;
        int product1 = 0;
        while(n>0){
            nit = n%10;
            sum = sum + nit;
            n=n/10;
        }
        int product = sum*r;
        while(product>0){
            product1 = product%10;
            answer = answer + product1;
            product = product/10;
        }
        System.out.println(answer);
    }
}