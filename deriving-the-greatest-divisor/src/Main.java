public class Main {
    static void main(String[] args) {
        System.out.println(getGreatestCommonDivisor(30,12));
    }
    public static int getGreatestCommonDivisor(int first, int second) {

        // Check if numbers are valid
        if (first < 10 || second < 10) {
            return -1;
        }

        // Find the minimum number
        int min = Math.min(first, second);

        // Find the greatest common divisor
        for (int i = min; i >= 1; i--) {

            if (first % i == 0 && second % i == 0) {
                return i;
            }
        }

        return -1;
    }
}

