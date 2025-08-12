public class PrimeNumber {

    static void primeNumber(int num){
        int c=2;
        while(c*c<num){
            if(num%c==0){
                System.out.println("Not a prime number");
                return;
            }
            c++;


        }
        System.out.println("Prime Number");


    }
    public static void main(String[] args) {
        primeNumber(16);
    }
}
