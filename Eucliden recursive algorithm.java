import java.util.Scanner;

public class Main {
    // Метод для вычисления НОД двумя числами
    public static int gcd(int a, int b) {
        // Базовый случай: если второе число равно нулю,
        // первое число и есть НОД
        if (b == 0)
            return a;
        
        // Вычисляем НОД рекурсивно, применяя формулу:
        // gcd(a, b) = gcd(b, a % b)
        else
            return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Создаем объект сканера для чтения ввода
        
        System.out.print("Введите два числа: ");
        int num1 = scanner.nextInt(); // Читаем первое число
        int num2 = scanner.nextInt(); // Читаем второе число
        
        // Выводим результат
        System.out.println("НОД(" + num1 + ", " + num2 + ") = " + gcd(num1, num2));
        
        scanner.close(); // Закрываем сканер
    }
}