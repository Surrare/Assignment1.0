import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Task 1
        System.out.println("Task 1");
        System.out.print("enter:");
        int n1 = scan.nextInt();
        printDigits(n1);

        // Task 2
        System.out.println("\nTask 2");
        System.out.print("Entry1:");
        int size2fish = scan.nextInt();
        int[] arr2 = new int[size2fish];
        System.out.print("Entry2 (elements separated by space):");
        fillArray(scan, arr2, 0); // Recursive input
        double avg = findAverage(arr2, 0, 0);
        System.out.println("Average is:" + avg);

        // Task 3
        System.out.println("\nTask 3");
        System.out.print("Enter for prime/check:");
        int n3 = scan.nextInt();
        String primeResult = checkPrime(n3, 2);
        System.out.println(primeResult);

        // Task 4
        System.out.println("\nTask 4");
        System.out.print("Enter:");
        int n4 = scan.nextInt();
        int fact = findFactorial(n4);
        System.out.println("Factorial is:" + fact);

        // Task 5
        System.out.println("\nTask 5");
        System.out.print("Enter");
        int n5 = scan.nextInt();
        System.out.println("Fibonacci number:" + findFib(n5));

        // Task 6
        System.out.println("\nTask 6");
        System.out.print("Enter base (a) and exponent (n):");
        int a = scan.nextInt();
        int b = scan.nextInt();
        System.out.println("Result:" + findPower(a, b));

        // Task 7
        System.out.println("\nTask 7");
        System.out.print("Enter number of max elements of arr7:");
        int size7 = scan.nextInt();
        int[] arr7 = new int[size7];
        System.out.print("Enter the elements:");
        fillArray(scan, arr7, 0); // Recursive input
        System.out.print("Reversed array:");
        reverseArray(arr7, 0);
        System.out.println();

        // Task 8
        System.out.println("\nTask 8");
        System.out.print("impostorcheck:");
        String str8 = scan.next();
        System.out.println("Result:" + checkAllDigits(str8, 0));

        // Task 9
        System.out.println("\nTask 9");
        System.out.print("Enter string:");
        String str9 = scan.next();
        int count = countChars(str9);
        System.out.println("Total characters:" + count);

        // Task 10
        System.out.println("\nTask 10");
        System.out.print("Enter two numbers for GCD:");
        int num1 = scan.nextInt();
        int num2 = scan.nextInt();
        System.out.println("GCD is:" + gcd(num1, num2));
    }

    public static void fillArray(Scanner scan, int[] arr, int index) {
        if (index < arr.length) {
            arr[index] = scan.nextInt();
            fillArray(scan, arr, index + 1);
        }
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
            sum = sum + arr[i];
            return findAverage(arr, i + 1, sum);
        }
    }

    // Task 3
    public static String checkPrime(int num, int div) {
        if (num <= 1) {
            return "Composite";
        } else if (div == num) {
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
            return num * findFactorial(num - 1);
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
            reverseArray(arr, index + 1);
            System.out.print(arr[index] + " ");
        }
    }

    // Task 8
    public static String checkAllDigits(String str, int index) {
        if (index == str.length()) {
            return "Yes";
        } else {
            char c = str.charAt(index);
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