//Дано 6-значное число. Определить является ли сумма первых 3
//цифр равной сумме 3 последних цифр. Реализовать функцию,
//принимающую это число и выводящую на экран ответ.

import java.util.Scanner;

public class SixDigits {
    static public  void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();
        Calculate(digit);

    }
    static public  void Calculate(int n) {
        int firstDigit = n / 100000;
        int secondDigit = (n / 10000) % 10;
        int thirdDigit = (n / 1000) % 10;
        int fourthDigit = (n / 100) % 10;
        int fifthDigit = (n / 10) % 10;
        int sixthDigit = n % 10;
        int sumOfFirstThreeDigits = firstDigit + secondDigit + thirdDigit;
        int sumOfSecondThreeDigits = fourthDigit + fifthDigit + sixthDigit;
        if ( sumOfFirstThreeDigits == sumOfSecondThreeDigits ) System.out.println("равны");
        else System.out.println("Не равны");
    }
}
