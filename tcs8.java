import java.util.*;
class tcs8{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String str = sc.next();
        int count =0 ; int max = 0;
        for(int i =0;i<str.length();i++){
            if(i%n==0){
                max = Math.max(count,max);
                count = 0;
            }
           if(str.charAt(i)=='a'){
            count++;
           }

        }
        max = Math.max(count , max);
        System.out.print(max + " ");
        
    }
}