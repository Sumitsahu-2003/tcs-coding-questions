import java.util.Scanner;
class tcs2{
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        String x = "";
        while(num!=0){
            x = (num&1)+x;
            num = num>>1;
        }
        x =x.replaceAll("1","3");
        x=x.replaceAll("0","1");
        x=x.replaceAll("3","0");
    
    int answer = Integer.parseInt(x,2);
    System.out.println(answer);
    }
}