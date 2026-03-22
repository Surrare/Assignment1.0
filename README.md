# Assignment 1: Recursion

**Student:** Ulgaisyn Daulet
**Group:** IT-2502

## Objective
The goal of this assignment is to solve 10 different algorithmic problems using only recursion in Java language. Using loops is forbidden(`for`, `while`, `do-while`).
<img width="858" height="1848" alt="Снимок экрана_20260322_224925-1" src="https://github.com/user-attachments/assets/ad787873-f319-467a-9796-e9378158c5a1" />
<img width="838" height="1802" alt="Снимок экрана_20260322_225109" src="https://github.com/user-attachments/assets/a09fdf5e-9195-46cd-a038-dcbc2afbe808" />
<img width="837" height="1463" alt="Снимок экрана_20260322_225127-1" src="https://github.com/user-attachments/assets/43c19f15-e883-450c-bcc2-d9c7513445dd" />




---

## Task 1: Print Digits
**Description:** A program that takes an integer as input and
prints every digit of the given number on a separate line.

**Explanation:** The first case stops the recursion if the number is less than 10, printing that single digit. When the number is larger, it recursively calls itself with num/10 to cut off the last digit,then it prints num%10 to show last digit.
**Code:**
```java
    public static void printDigits(int num) {
        if (num < 10) {
            System.out.println(num);
        } else {
            printDigits(num / 10);
            System.out.println(num % 10);
        }
    }
Here are the rest of the tasks formatted exactly like your example, with the explanations simplified to match your style.

````
## Task 2: Average of Elements
**Description:** A recursive function to calculate the sum of the elements, then compute the average using the result.

**Explanation:** The base case is when `i` equals the length of the array, it divides the sum by the length to get the average. In other cases, it adds the current element to the sum and recursively calls the method for the next index.
**Code:**
```java
    public static double findAverage(int[] arr, int i, int sum) {
        if (i == arr.length) {
            double finalAvg = (double) sum / arr.length;
            return finalAvg;
        } else {
            sum = sum + arr[i]; 
            return findAverage(arr, i + 1, sum);
        }
    }
````

## Task 3: Prime Number Check

**Description:** A recursive function that checks whether a number n is prime.

**Explanation:** The first base case returns "Composite" if the number is 1 or less. If the divisor reaches the number, it returns "Prime". If the number is perfectly divisible by the divisor, it returns "Composite". Otherwise, it recursively calls itself with the next divisor.
**Code:**

```java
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
```

## Task 4: Factorial

**Description:** A recursive function that calculates n\! (factorial).

**Explanation:** If the number is 0 or 1, the recursion stops and returns 1. Otherwise, it multiplies the number by the recursive call of the number minus one to build the factorial.
**Code:**

```java
    public static int findFactorial(int num) {
        if (num == 0 || num == 1) {
            return 1;
        } else {
            return num * findFactorial(num - 1);
        }
    }
```


## Task 5: Fibonacci Number

**Description:** A recursive function to find the n-th Fibonacci number.

**Explanation:** If n is 0 or 1, it just returns 0 or 1. If not, it recursively adds the results of the function called with n-1 and n-2 to calculate the current Fibonacci number.
**Code:**

```java
    public static int findFib(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return findFib(n - 1) + findFib(n - 2);
        }
    }
```

## Task 6: Power Function

**Description:** A recursive function that returns a to the power of n.

**Explanation:** When the power n is 0, it stops and returns 1 because anything to the power of 0 is 1. For other cases, it multiplies the base a by the recursive call with n-1.
**Code:**

```java
    public static int findPower(int a, int n) {
        if (n == 0) {
            return 1;
        } else {
            return a * findPower(a, n - 1);
        }
    }
```

## Task 7: Reverse Output

**Description:** A recursive function that reads and prints the numbers in reverse order without using another array.

**Explanation:** The method recursively calls itself to go to the next index until it reaches the array's end. After the recursive call, it prints the current element, which makes it print everything in reverse on the way back.
**Code:**

```java
    public static void reverseArray(int[] arr, int index) {
        if (index < arr.length) {
            reverseArray(arr, index + 1); 
            System.out.print(arr[index] + " ");
        }
    }
```


## Task 8: Check Digits in String

**Description:** A recursive function that checks whether the string contains only digits. Return "Yes" if all characters are digits, otherwise return "No".

**Explanation:** It stops and returns "Yes" if the index reaches the string length. It gets the character at the current index, and if it's a digit, it recursively calls itself for the next index. If it finds a letter, it returns "No".
**Code:**

```java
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
```


## Task 9: Count Characters in a String

**Description:** A recursive function that counts the number of characters in a given string.

**Explanation:** If the string is empty, it returns 0. Otherwise, it removes the first letter using substring and adds 1 to the recursive call of the rest of the string.
**Code:**

```java
    public static int countChars(String str) {
        if (str.equals("")) {
            return 0;
        } else {
            String newStr = str.substring(1);
            return 1 + countChars(newStr);
        }
    }
```


## Task 10: Greatest Common Divisor (GCD)

**Description:** A recursive function that finds the GCD of two numbers using the Euclidean Algorithm.

**Explanation:** The base case is when b is 0, it stops and returns a. Otherwise, it calculates the remainder of a divided by b, and recursively calls the method with b and the remainder.
**Code:**

```java
    public static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            int remainder = a % b;
            return gcd(b, remainder);
        }
    }
```
