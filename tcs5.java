import java.util.Scanner;
class tcs5{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int count =1;
         for(int i =0;i<n-1;i++){
           // int count =1;
            if(arr[i]<arr[i+1]){
                count++;
            }
        }
        System.out.println(count + " ");
    }
}