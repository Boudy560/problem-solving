public class Main {
    static void main(String[] args) {
        System.out.println(hasSameLastDigit(5,44,66));
    }

    public static boolean hasSameLastDigit(int number1, int number2, int number3){
        int lastNumber1, lastNumber2, lastNumber3;
        lastNumber1 = number1 % 10;
        lastNumber2 = number2 % 10;
        lastNumber3 = number3 % 10;

        if(isValid(number1) && isValid(number2) && isValid(number3)) {
            if (lastNumber1 == lastNumber2 || lastNumber1 == lastNumber3 ||
                    lastNumber2 == lastNumber3) {
                return true;
            } else {
                return false;
            }
        }else {
            return false;
        }
    }

    public static boolean isValid(int number){
        if (number >= 10 && number <= 1000){
            return true;
        }else {
            return false;
        }
    }
}
