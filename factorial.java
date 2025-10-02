import java.util.Scanner;
class Main {
    public static int factorial(int n){
        if (n==0)
            return 1;

        return n*factorial(n-1); 
    }

    public static void main(String args[]){

        int number=6;

        System.out.println("Number is: "+number);

        if (number<0){
            System.out.println("ERROR");
            System.exit(1);
        }
        int result = factorial(number);

        System.out.println("Factorial is: "+result);
    }
}