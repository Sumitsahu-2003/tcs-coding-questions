import java.util.*;
class tcs10{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
       // int n = sc.nextInt();
        String str = sc.next();
        System.out.println("enter value of l:");
        int l = sc.nextInt();
        int count=0;
        int max =0;
       // System.out.println("enter value of l:")
       for(int i =0 ;i<str.length();i++){
        if(i%l == 0){
            max = Math.max(count,max);//it breaks the string into parts 
            count = 0;

        }
        if(str.charAt(i)=='a'){// it compares the broke part with character 
            count++;
        }
       }
       max = Math.max(count,max);
       System.out.println(max);
    }
}