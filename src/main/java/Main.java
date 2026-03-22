import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // task 1
        System.out.println("Enter number for task 1:");
        int n1 = scan.nextInt();
        printDigits(n1);

        // task 2
        System.out.println("Task 2: average of array");
        int[] arr1 = {3, 2, 4, 1};
        double avg = findAverage(arr1, 0, 0);
        System.out.println("Average is: " + avg);

        // task 3
        System.out.println("Enter number to check prime:");
        int n3 = scan.nextInt();
        String primeResult = checkPrime(n3, 2);
        System.out.println(primeResult);

        // task 4
        System.out.println("Enter number for factorial:");
        int n4 = scan.nextInt();
        int fact = findFactorial(n4);
        System.out.println(fact);

        // task 5
        System.out.println("Enter number for fibonacci:");
        int n5 = scan.nextInt();
        System.out.println(findFib(n5));

        // task 6
        System.out.println("Enter a and n for power:");
        int a = scan.nextInt();
        int b = scan.nextInt();
        System.out.println(findPower(a, b));

        // task 7
        System.out.println("Task 7: reverse array");
        int[] arr2 = {1, 4, 6, 2};
        reverseArray(arr2, 0);
        System.out.println();

        // task 8
        System.out.println("Enter string to check digits:");
        String str1 = scan.next();
        System.out.println(checkAllDigits(str1, 0));

        // task 9
        System.out.println("Enter string to count characters:");
        String str2 = scan.next();
        int count = countChars(str2);
        System.out.println(count);

        // task 10
        System.out.println("Enter two numbers for GCD:");
        int num1 = scan.nextInt();
        int num2 = scan.nextInt();
        System.out.println(gcd(num1, num2));
    }

    // Task 1
    public static void printDigits(int num) {
        if (num < 10) {
            System.out.println(num);
        } else {
            printDigits(num / 10);
            System.out.println(num % 10);
        }
    }

    // Task 2
    public static double findAverage(int[] arr, int i, int sum) {
        if (i == arr.length) {
            double finalAvg = (double) sum / arr.length;
            return finalAvg;
        } else {
            sum = sum + arr[i]; // add to sum
            return findAverage(arr, i + 1, sum);
        }
    }

    // Task 3
    public static String checkPrime(int num, int div) {
        if (num == 1 || num == 0) {
            return "Composite";
        } else if (div == num) { // checked all numbers up to num
            return "Prime";
        } else if (num % div == 0) {
            return "Composite";
        } else {
            return checkPrime(num, div + 1);
        }
    }

    // Task 4
    public static int findFactorial(int num) {
        if (num == 0 || num == 1) {
            return 1;
        } else {
            int result = num * findFactorial(num - 1);
            return result;
        }
    }

    // Task 5
    public static int findFib(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return findFib(n - 1) + findFib(n - 2);
        }
    }

    // Task 6
    public static int findPower(int a, int n) {
        if (n == 0) {
            return 1;
        } else {
            return a * findPower(a, n - 1);
        }
    }

    // Task 7
    public static void reverseArray(int[] arr, int index) {
        if (index < arr.length) {
            reverseArray(arr, index + 1); // go to next
            System.out.print(arr[index] + " ");
        }
    }

    // Task 8
    public static String checkAllDigits(String str, int index) {
        if (index == str.length()) {
            return "Yes";
        } else {
            char c = str.charAt(index);
            // check if it is a number
            if (Character.isDigit(c)) {
                return checkAllDigits(str, index + 1);
            } else {
                return "No";
            }
        }
    }

    // Task 9
    public static int countChars(String str) {
        if (str.equals("")) {
            return 0;
        } else {
            // cut the first letter off
            String newStr = str.substring(1);
            return 1 + countChars(newStr);
        }
    }

    // Task 10
    public static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            int remainder = a % b;
            return gcd(b, remainder);
        }
    }
}