import java.util.*;
class tcs13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        int[] arr = new int[n];
        
        // Input array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int d = sc.nextInt();
        int x = sc.nextInt();

        // Replaced while with if-else
        if (d % 2 == 0) {
            for (int i = 0; i < n; i++) {
                if (arr[i] % 2 != 0) {
                    count++;
                }
            }
        } else {
            for (int i = 0; i < n; i++) {
                if (arr[i] % 2 == 0) {
                    count++;
                }
            }
        }

        int fine = count * x;
        System.out.println(fine);
    }
}
