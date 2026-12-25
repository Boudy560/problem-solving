public class Main {
    static void main(String[] args) {
        System.out.println(getLargestPrime(217));
    }

    public static int getLargestPrime(int number) {

        if (number <= 1) {
            return -1;
        }

        int largestPrime = -1;

        for (int i = 2; i <= number; i++) {

            while (number % i == 0) {

                largestPrime = i;
                number /= i;

            }
        }

        return largestPrime;
    }

}
