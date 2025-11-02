//Реализовать блок-схему к задаче.
//• Cоздайте статический метод.
//
//static void step1(double a, double b, double c)
//
//• и вызовите его из метода main. Этот метод решает такую задачу:
//        • Рассчитайте и выведите корни (или один корень) квадратного
//уравнения.
//Если корня нет, то нужно вывести сообщение “корней нет”.
//Параметры (a b c) уравнения нужно вводить в main через тот же
//Scanner и затем передавать в метод:
//step1(double a, double b, double c). Для извлечения Dиспользуйте метод Math.sqrt(discriminant)

import java.util.Scanner;

public class Sqrt {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n1 = scanner.nextInt();
    int n2 = scanner.nextInt();
    int n3 = scanner.nextInt();
    step1(n1,n2,n3);
    }
    public static void step1(double a, double b, double c)
    {
        if (a > 0) {
            double first = Math.sqrt(a);
            System.out.println(first);
        }
        else System.out.println("incorrect");
        if (b > 0) {
            double second = Math.sqrt(b);
            System.out.println(second);
        }
        else System.out.println("incorrect");
        if (c > 0) {
            double third = Math.sqrt(c);
            System.out.println(third);
        }
        else System.out.println("incorrect");

    }
}
