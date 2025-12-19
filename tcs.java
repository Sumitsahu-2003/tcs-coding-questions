import java.util.*;
class tcs{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
       
        int n = sc.nextInt();
        int arr[] = new int[n];
         
        int count = 0;
        for(int i = 0 ; i< n ; i++){
             arr[i] = sc.nextInt();
            if(arr[i] != 0){
                arr[count++] = arr[i];
            }
        }
            for(int j = count ; j<n ; j++){
                arr[j] = 0;
            }
                
            
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+"" );
        }
    }
}