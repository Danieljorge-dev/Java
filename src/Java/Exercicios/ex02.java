package Java.Exercicios;

import java.util.Scanner;

public class ex02 {
    public static void main(String[] args) {
        Scanner readNumber = new Scanner(System.in);

        int counter = 0;
        int sum = 1;

        System.out.println("Enter an integer and positive: ");
        int number = readNumber.nextInt();

        while (counter <= number) {
            sum += counter;
            counter++;

        }
        System.out.println("The sum of all numbers from 1 to " + number + " is: " + sum);
    }
}