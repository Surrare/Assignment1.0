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
