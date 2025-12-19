import java.util.*;
class tcs3{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    String str = sc.next();
    //int result =1;
    int n = sc.nextInt();
    String arr[] = {"monday","tuesday","wednesday","thrushday","friday","saturday","sunday"};
    int result = 1;
    for(int i=0 ; i<n ;i++){
    if(arr[i].equals(str)){
    //int result = 1;
    int rem = 6 - i;
     n = n-rem;
    break;}
    }
    if(n>0){
        result += n/7;
    }
    System.out.println(result);
    
    //System.out.println(result);
}
    }