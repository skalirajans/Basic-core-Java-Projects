package intern.basic;

import java.util.Scanner;

public class Factorial {

    public static int factorial(int number){
        if(number==0 ||number==1){
            return 1;
        }
        return number*factorial(number-1);
    }

    public static void main(String []args){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a number");
        int number=s.nextInt();
        if(number<0){
            System.out.println("Enter a correct number");
        }
        else{
            System.out.println("Factorial of the number : "+factorial(number));
        }
    }
}
