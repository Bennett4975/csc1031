import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the upper limit
        int limit = scanner.nextInt();

        // Counter of prime number
        long cnt = 0;

        // Write your code
        boolean prime[] = new boolean[limit + 1];
        for (int i = 0; i <= limit; i++) {
            prime[i] = true;
        }
        prime[0] = false;
        prime[1] = false;
        for (int i = 2; i * i <= limit; i ++) {
            if (prime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    prime[j] = false;
                }
            }
        }
        for (int i = 0; i <= limit; i ++) {
            if (isPrime(prime[i])) {
                cnt += 1;
            }
        }
        // Print the results
        System.out.println(cnt);
    }

    // Function to check if it is prime
    private static boolean isPrime(boolean prime) {
       return prime;
    }
}
