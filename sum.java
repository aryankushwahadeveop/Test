// import com.sun.tools.javac.Main;
// package  com.company;
import java.util.Scanner;

class SumInput{

    public static void main(String[] args) {

        System.out.println("taking input from user");
        Scanner sc= new  Scanner(System.in);
        int a= sc.nextInt();

        System.out.print("enter number 1:");
        int b= sc.nextInt();

        System.out.print("enter number 2:");
        int sum=a+b;

        System.out.print("sum of two input number is: ");
        System.out.print(sum);
    
    }    
}