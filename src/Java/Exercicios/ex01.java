package Java.Exercicios;

import java.util.Scanner;

public class ex01 {
    public static void main(String[] args) {
        Scanner readNumber = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int number = readNumber.nextInt();

        for (int i = number; i != 0; i--) {
            System.out.println(i);
        }

    }
}
