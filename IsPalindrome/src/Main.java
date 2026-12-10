public class Main {
    static void main(String[] args) {


        System.out.println(isPalindrome(-252));


    }
    public static boolean isPalindrome(int number){
        int  revers = 0, getTheLastNumber = 0;
        if(number < 0){
            number = number * -1;
        }
        int saveOriginalNumber = number;

        while (number > 0){
            getTheLastNumber = number % 10;
            number = number / 10;
            revers = (revers * 10) + getTheLastNumber;
        }

            return revers == saveOriginalNumber;


    }

}




