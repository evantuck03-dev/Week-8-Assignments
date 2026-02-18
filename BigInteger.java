/* Evan Tuck
2/17/2026
CS 145
Lab Prog Assignment 7: Recursion */

import java.util.Scanner; //import scanner for user input

public class BigInteger {
      static int factorial(int x) {          // static method that returns the factorial of x
    if (x > 1) {                             // checks if value is greater than 1
      return x * factorial(x - 1);           // return x * the result of calling factorial with x-1 (recursion)
    } else {                                 //execute if x is 1 or less
      return 1;                              //stops recursion
    }
  }
  public static void main(String[] args) { 
    Scanner input = new Scanner(System.in);                            //creating scanner object to read from input
    System.out.print("Enter an integer: ");
    int n = input.nextInt();                                           // store input in variable n

    System.out.println("Factorial of " + 5 + " is " + factorial(n));   // call the factorial method and print result
  }
}
