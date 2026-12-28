import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        inputThenPrintSumAndAverage();
    }

    public static void inputThenPrintSumAndAverage(){
        Scanner scanner = new Scanner(System.in);
        int sum =0 ;
        double avg ;
        int numberOfLooping = 0;

        while(true){

            try{
                System.out.println("Enter the number");
                int getNumberFromUser= Integer.parseInt(scanner.nextLine());
                sum += getNumberFromUser ;
                numberOfLooping++;
            }catch (NumberFormatException e){
                break;
            }

        }
        if(numberOfLooping > 0){
            avg = (double) sum / numberOfLooping ;
        }else {
            avg = 0;
        }

        System.out.println("SUM = " + sum + " AVG = " + Math.round(avg));
    }
}
