package Java.Exercicios;

import java.util.Scanner;

public class ex03 {
    public static void main(String[] args) {
        Scanner readNumber = new Scanner(System.in);

        System.out.println("Enter a number to do the multiplication of 1 to 10: ");
        int number = readNumber.nextInt();

        for (int i = 1; i <= 10; i++) {
            int sum = number * i;

            System.out.println(number + " x " + i + " = " + sum);
        }
    }
}
