//• Создайте класс TaskA. • Реализовать блок-схему к каждой задаче.
//        • В методе main введите число с консоли через объект типа Scanner.
//
//        Пример: Scanner scanner = new Scanner(System.in);В классе TaskA
//
//создайте статические методы
//static void step1(int number)
//static void step2(int number, int power)
//static void step3(int a, int b, int c)
//• и вызовите их из метода main. Эти методы решают такие задачи:
//        1. Проверить делится ли число на 3, если да, то вывести на экран – “число
//делится на 3”, проверить делится ли число на 2, если да вывести на экран –
//        “число делится на 2”, иначе вывести – “число не делится ни на 2, ни на 3” .
//        2. Возвести число, введенное с клавиатуры в степень и вывести на экран.
//        3. Определить минимальное из 3 чисел и вывести его на экран.


import java.util.Scanner;

public class DivThreeTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int pow = scanner.nextInt();
        int c = scanner.nextInt();
        step1(n);
        step2(n,pow);
        step3(n,pow,c);
    }
    public static void step1(int number) {
        if (number % 3 == 0) {
            System.out.println("Делится на 3");
            if (number % 2 == 0) System.out.println("Делится на 2");
        }
        else System.out.println("Не на 2 ни на 3");
    }
    public static void step2(int number, int power) {
        System.out.println(Math.pow(number, power));
    }
    public static void step3(int a, int b, int c) {
        int min = 0;
        min = Math.min(a,b);
        min = Math.min(min,c);
        System.out.println(min);
    }
}
