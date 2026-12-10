public class Pr {
    static void main(String[] args) {
        printFactors(32);
    }
    public static void printFactors(int num){
        if(num < 1){
            System.out.print("Invalid Value");
        }else{
            for(int i = 1; i <= num / 2; i++){
                if(num % i ==0){
                    System.out.println(i);
                }
            }
            System.out.print(num);
        }
    }
}
