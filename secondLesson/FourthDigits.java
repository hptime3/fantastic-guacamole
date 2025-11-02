import java.util.Scanner;

//Дано 4-ехзначное число, нужно определить сколько цифр числа
//будут больше 5. Написать функцию, принимающую число и
//выводящую на экран количество этих цифр.

public class FourthDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int counter = 0;
        int digit = scanner.nextInt();
        calculateOfDigits(digit,counter);
    }
    public static void calculateOfDigits(int digit, int counter) {
        int firstDigit = digit / 1000;
        int secondDigit = (digit / 100) % 10;
        int thirdDigit = (digit / 10) % 10;
        int fourthDigit = digit % 10;
        if (firstDigit > 5) counter += 1;
        if (secondDigit > 5) counter += 1;
        if (thirdDigit > 5) counter +=1;
        if (fourthDigit > 5) counter +=1;
        System.out.println(counter);
    }
}
