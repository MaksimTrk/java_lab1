import java.util.Scanner;



public class MaxOnesPrime {
    
    // Метод перевірки простоти числа
    public static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // Метод для підрахунку кількості одиниць у двійковій формі
    public static int countOnes(int num) {
        int count = 0;
        while (num > 0) {
            count += (num & 1); // додаємо 1, якщо останній біт = 1
            num >>= 1; // зсуваємо вправо
        }
        return count;
    }
 
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
int n;

System.out.print("Введiть n: ");

        while (!sc.hasNextInt()) {
            System.out.println("Помилка! Будь ласка, введiть цiле число.");
            sc.next(); 
        }

        n = sc.nextInt();
        System.out.println("Ви ввели число: " + n);
        sc.close();

        int bestPrime = -1;
        int maxOnes = -1;

        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                int ones = countOnes(i);
                if (ones > maxOnes) {
                    maxOnes = ones;
                    bestPrime = i;
                }
            }
        }

        if (bestPrime != -1) {
            System.out.println("Просте число з максимальною кiлькiстю 1 у двiйковiй формi: " + bestPrime);
            System.out.println("Його двiйковий вигляд: " + Integer.toBinaryString(bestPrime));
            System.out.println("Кiлькiсть одиниць: " + maxOnes);
        } else {
            System.out.println("Простих чисел менших або рiвних " + n + " немає.");
        }
    }
}

