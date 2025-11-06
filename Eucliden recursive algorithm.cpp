#include <iostream>
using namespace std;

// Рекурсивная реализация алгоритма Евклида для нахождения НОД
int gcd(int a, int b) {
    // Базовый случай: если второе число равно нулю,
    // первое число и есть НОД
    if (b == 0)
        return a;
    
    // Вычисляем НОД рекурсивно, применяя формулу:
    // gcd(a, b) = gcd(b, a % b)
    else
        return gcd(b, a % b);
}

int main() {
    int num1, num2;
    
    cout << "Введите два числа: ";
    cin >> num1 >> num2;
    
    // Вывод результата
    cout << "НOD(" << num1 << ", " << num2 << ") = " << gcd(num1, num2) << endl;
    
    return 0;
}