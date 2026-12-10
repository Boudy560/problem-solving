public class Main {
    static void main(String[] args) {

        System.out.println(hasSharedDigit(65,56));
    }

    public static boolean hasSharedDigit(int number1, int number2){
       //Declaration Variable
        int ones1, ones2, tens1, tens2;
        ones1 = number1 % 10;
        tens1 = number1 / 10;
        ones2 = number2 % 10;
        tens2 = number2 / 10;

        if(number1 >= 10 && number1 <= 99 &&
            number2 >= 10 && number2 <= 99){
            if(ones1 == ones2 || tens1 == tens2 ||
                    ones1 == tens2 || tens1 == ones2){
                return true ;
            }else{
                return false;
            }

        } else {
            return false;
        }

    }
}
