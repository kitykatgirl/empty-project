public class Calc {
    public static int sum(int a, int b){
        return a + b;
    }
    public static double division(int a, int b){
        return (double) a / b;
    }
    public static boolean isPrime(int number){
        int sqrtNumber = (int)Math.sqrt(number);
        for (int i = 2; i <= sqrtNumber; i++){
            if (number%i == 0){
                return false;
            }
        }
        return true;
    }
}
