/*************************************************************************
* Assignment 3: Recursion! 
* for CSCI 271-001 Spring 2026
*
* Author: Ali Abdur-Rashid
* OS: macOS Darwin 15.7.3
* Compiler: javac 25.0.1
* Date: Febuary 25, 2026
*
* Purpose:
* This program demonstrates recursive problem-solving in Java by performing 
* six different tasks involving strings, arrays, and integers, and analyzes 
* the runtime complexity of each recursive function.
**************************************************************************/

/*******************************************************************
* I declare and confirm the following:
* - I have not discussed this program code with anyone other than my
* instructor or the teaching assistants assigned to this course.
* - I have not used programming code obtained from someone else,
* or any unauthorised sources, including the Internet, either
* modified or unmodified.
* - If any source code or documentation used in my program was
* obtained from other sources, like a text book or course notes,
* I have clearly indicated that with a proper citation in the
* comments of my program.
* - I have not designed this program in such a way as to defeat or
* interfere with the normal operation of the supplied grading code.
*
* Ali Abdur-Rashid
********************************************************************/
import java.util.Scanner;

public class RecursionAssignment {

    /*
     ======================================================
     Question 1: Recursive String Length
     Runtime Analysis:
     Let n be the length of the string.

     Recurrence Relation:
     T(n) = T(n - 1) + c

     Solving:
     T(n) = O(n)

     Space Complexity:
     O(n) due to recursive call stack.
     ======================================================
    */
    public static int length(String s) {
        if (s.equals("")) {
            return 0;
        }
        return 1 + length(s.substring(1));
    }

    /*
     ======================================================
     Question 2: Count Character Occurrences Recursively
     Runtime Analysis:
     Let n be the length of the string.

     Recurrence Relation:
     T(n) = T(n - 1) + c

     Solving:
     T(n) = O(n)

     Space Complexity:
     O(n)
     ======================================================
    */
    public static int countChar(String s, char c) {
        if (s.equals("")) {
            return 0;
        }
        int count = (s.charAt(0) == c) ? 1 : 0;
        return count + countChar(s.substring(1), c);
    }

    /*
     ======================================================
     Question 3: Find Maximum in Array Recursively
     Runtime Analysis:
     Let n be the size of the array.

     Recurrence Relation:
     T(n) = T(n - 1) + c

     Solving:
     T(n) = O(n)

     Space Complexity:
     O(n)
     ======================================================
    */
    public static int max(int[] A, int n) {
        if (n == 1) {
            return A[0];
        }
        return Math.max(A[n - 1], max(A, n - 1));
    }

    /*
     ======================================================
     Question 4: Count Digit Occurrences in a Number
     Runtime Analysis:
     Let n be the number of digits in N.

     Recurrence Relation:
     T(n) = T(n - 1) + c

     Solving:
     T(n) = O(n)

     Space Complexity:
     O(n)
     ======================================================
    */
    public static int countDigit(long n, int d) {
        if (n == 0) {
            return 0;
        }
        int count = (n % 10 == d) ? 1 : 0;
        return count + countDigit(n / 10, d);
    }

    /*
     ======================================================
     Question 5: Reverse a String Recursively
     Runtime Analysis:
     Let n be the length of the string.

     Recurrence Relation:
     T(n) = T(n - 1) + c

     Note:
     String concatenation causes copying,
     making the actual time complexity O(n^2).

     Space Complexity:
     O(n)
     ======================================================
    */
    public static String reverse(String s) {
        if (s.equals("")) {
            return "";
        }
        return reverse(s.substring(1)) + s.charAt(0);
    }

    /*
     ======================================================
     Question 6: Sum of Even Integers in Array Recursively
     Runtime Analysis:
     Let n be the size of the array.

     Recurrence Relation:
     T(n) = T(n - 1) + c

     Solving:
     T(n) = O(n)

     Space Complexity:
     O(n)
     ======================================================
    */
    public static int sumEven(int[] A, int n) {
        if (n == 0) {
            return 0;
        }
        int sum = (A[n - 1] % 2 == 0) ? A[n - 1] : 0;
        return sum + sumEven(A, n - 1);
    }

    /*
     ======================================================
     MAIN METHOD
     Handles all input/output only.
     ======================================================
    */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Question 1
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        System.out.println("Length of string = " + length(s));

        // Question 2
        System.out.print("Enter a character to count: ");
        char c = sc.next().charAt(0);
        sc.nextLine(); // clear buffer
        System.out.println("Occurrences of '" + c + "' = " + countChar(s, c));

        // Question 3
        System.out.print("Enter number of integers: ");
        int n = sc.nextInt();
        int[] A = new int[n];

        System.out.println("Enter the integers:");
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
        }
        System.out.println("Maximum value = " + max(A, n));

        // Question 4
        System.out.print("Enter a number N: ");
        long num = sc.nextLong();
        System.out.print("Enter digit D: ");
        int d = sc.nextInt();
        System.out.println("Digit occurrences = " + countDigit(num, d));

        // Question 5
        sc.nextLine(); // clear buffer
        System.out.println("Reversed string = " + reverse(s));

        // Question 6
        System.out.println("Sum of even numbers = " + sumEven(A, n));
    }
}