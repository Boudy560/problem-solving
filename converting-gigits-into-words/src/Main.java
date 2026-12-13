public class Main {
    static void main(String[] args) {
        numberToWords(123);
        numberToWords(1010);
        numberToWords(1000);
        numberToWords(100);
        numberToWords(0);
        numberToWords(-12);
    }

            public static int getDigitCount(int number) {

                // If the number is negative, return -1
                if (number < 0) {
                    return -1;
                }

                // Zero contains one digit
                if (number == 0) {
                    return 1;
                }

                int count = 0;

                // Count the digits
                while (number > 0) {
                    number /= 10;
                    count++;
                }

                return count;
            }

            public static int reverse(int number) {

                int lastDigit;
                int reversed = 0;

                while (number != 0) {

                    lastDigit = number % 10;
                    number /= 10;

                    // Build the reversed number
                    reversed = reversed * 10 + lastDigit;
                }

                return reversed;
            }

            public static void numberToWords(int number) {

                // Check for negative numbers
                if (number < 0) {
                    System.out.println("Invalid Value");
                    return;
                }

                // Handle zero separately
                if (number == 0) {
                    System.out.println("Zero");
                    return;
                }

                // Save the original number
                int originalNumber = number;

                // Reverse the number
                int reversedNumber = reverse(number);

                // Count digits before and after reversing
                int originalDigitCount = getDigitCount(originalNumber);
                int reversedDigitCount = getDigitCount(reversedNumber);

                // Extract digits and convert them into words
                while (reversedNumber > 0) {

                    int lastDigit = reversedNumber % 10;

                    String digitWord = switch (lastDigit) {
                        case 0 -> "Zero";
                        case 1 -> "One";
                        case 2 -> "Two";
                        case 3 -> "Three";
                        case 4 -> "Four";
                        case 5 -> "Five";
                        case 6 -> "Six";
                        case 7 -> "Seven";
                        case 8 -> "Eight";
                        case 9 -> "Nine";
                        default -> "Invalid Value";
                    };

                    System.out.println(digitWord);

                    reversedNumber /= 10;
                }

                // Print missing zeros
                for (int i = 0; i < originalDigitCount - reversedDigitCount; i++) {
                    System.out.println("Zero");
                }
            }
    }



