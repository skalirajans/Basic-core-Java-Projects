package intern.basic;

import java.util.Scanner;

public class Simple_calci {
    public static void main(String []args){
        Scanner s = new Scanner(System.in);
        System.out.println("Welcome to Calculator \n Enter your first number :");
        int number1 = s.nextInt();
        System.out.println("Enter the Symbol: ");
        s.nextLine();
        char c=s.next().trim().charAt(0);
        System.out.println("Enter your second number");
        int number2=s.nextInt();
        ArithmaticOperatoers operation=new ArithmaticOperatoers();

        if(c=='+'){
            operation.addition(number1,number2);
        }

        else if (c=='-'){
            operation.subtraction(number1,number2);
        }
        else if(c=='*'){
            operation.multiply(number1,number2);
        } else if (c =='/') {
            operation.division(number1,number2);
        }
        s.close();
    }
}

class ArithmaticOperatoers{

    char c;

    public void addition(int number1, int number2) {
        System.out.println(number1+number2);
    }

    public void subtraction(int number1, int number2) {
        System.out.println(number1-number2);
    }


    public void multiply(int number1, int number2) {
        System.out.println(number1*number2);
    }

    public void division(int number1, int number2) {
        try{
            System.out.println(number1/number2);
        } catch (Exception e) {
            System.err.println("you cant divide a number by 0 \n"+e);
        }
    }
}
