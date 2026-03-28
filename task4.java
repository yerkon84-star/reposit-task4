package ads.assigment1;
import java.util.Scanner;
public class task4 {



        /*
         * Task 4
        * Time Complexity: O(n)
         * The function is called n times (once per element).         *
        * Space Complexity: O(n)
         * Due to recursion call stack.
    */
        public static void reversePrint(int n, Scanner scanner) {
            if (n == 0) {
                return;
            }

            int number = scanner.nextInt(); // читаем ч

            reversePrint(n - 1, scanner); // рекурсивный вызов

            System.out.print(number + " "); // ПОСЛЕ  reverse
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter N: ");
            int n = scanner.nextInt();

            System.out.println("Enter numbers:");

            reversePrint(n, scanner);

            scanner.close();
        }

}
