import java.util.*;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tests = sc.nextInt();

        for (int t = 0; t < tests; t++) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            int sum = 0;
            int zeroes = 0;
            for (int j = 0; j < n; j++) {
                arr[j] = sc.nextInt();
                if(arr[j] == 0) zeroes++;
                else{
                    sum += arr[j]-1;
                }
            }

            if(n-sum <= 1){
                System.out.println(n-zeroes);
            }
            else{
                System.out.println(n+1-sum-zeroes);
            }

        }
    }
}