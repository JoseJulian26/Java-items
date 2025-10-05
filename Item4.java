import java.util.Scanner;

public class Item4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number to check if it's a happy number:");
        int input = scanner.nextInt();

        if (isHappy(input)) {
            System.out.printf("%d is a happy number\n", input);
        } else {
            System.out.printf("%d is not a happy number\n", input);
        }
        scanner.close();
    }
    public static boolean isHappy(int number) {
        int slow = number;
        int fast = number;

        do {
            slow = sumOfSquares(slow);                    
            fast = sumOfSquares(sumOfSquares(fast));       
        } while (slow != fast);

        return slow == 1;  
    }
    public static int sumOfSquares(int num) {
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            sum += digit * digit;
            num /= 10;
        }
        return sum;
    }
}



