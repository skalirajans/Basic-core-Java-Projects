package intern.basic;

import java.util.Random;
import java.util.Scanner;
public class Random_numberGuessing {
    public static void main(String []args){
        System.out.println("Welcome to the guessing game \n Enter a number :");
        Random r=new Random();
        int randomnumber=r.nextInt(100);
        boolean flag = false;
        int count=1;
        while(!flag){
            Scanner s=new Scanner(System.in);
            int number=s.nextInt();
            if(count==5){
                System.out.println("you reached maximum try again next time\ncorrect number is : "+randomnumber);
                break;
            }
            if(randomnumber == number){
                System.out.println("Wow you pick the correct number");
                flag=true;
            } else {
                System.out.println("Oops ! you pick a wrong number");
                System.out.println("Try Again ");
                count++;
            }
        }


    }
}
