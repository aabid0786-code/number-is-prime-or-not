// check if a number is prime or not
import java.util.*;
public class primeornot {
    public static void main(String[] args) {
        System.out.println("Enter Your Number : ");
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        if( n==2){
            System.out.println("n is prime");
        }
        else {
            boolean isPrime = true;
      //  for ( int i = 2 ; i<=n-1; i++){
       for ( int i = 2 ; i<=Math.sqrt(n); i++){     //Math.sqrt is using for root 
            if ( n%i == 0 ){ // n is a multiple of 1 (i not equal to 1 or self)
                isPrime = false;

            }
        }
        if (isPrime == true ){
            System.out.println("n is prime");
        } else {
            System.out.println("n is not prime");
        }
    }
    
}
}