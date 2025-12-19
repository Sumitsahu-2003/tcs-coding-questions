import java.util.Scanner;
class tcs6{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.next;
        int result = 1;
        while(n>0){
            int result = result*(n%10);
            int n = n/10;
        }
        System.out.println(result+ " ")
    }
}