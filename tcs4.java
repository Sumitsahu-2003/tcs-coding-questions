import java.util.*;
class tcs4{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0 ; i<n ;i++){
             arr[i] = sc.nextInt();
        }
        int zerocount =0;
        int onecount = 0;
        int twocount = 0;
        for(int i =0 ; i<n ;i++){
        if(arr[i]==0){
            zerocount++;
        }
        else if(arr[i]==1){
            onecount++;
        }else if(arr[i]==2){
            twocount++;
        }
    }
    
        int j = 0;
        while(zerocount > 0){
            arr[j++] = 0;
            zerocount--;
        }
        while(onecount>0){
            arr[j++]=1;
            onecount--;
        }
        while(twocount>0){
            arr[j++]=2;
            twocount--;
        }
    
        for (int i = 0; i < n; i++){
        System.out.println(arr[i]+" ");
    }
}
    }
    

