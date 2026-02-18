/* Evan Tuck
2/17/2026
CIS145 Fibonacci */

import java.util.Scanner;
 
public class ComputeFibonacci {
    public static int count = 0;  // Static counter added
/** Main method */
    public static void main(String[] args) {
// Create a Scanner
Scanner input = new Scanner(System.in);
System.out.print("Enter an index for a Fibonacci number: ");
int index = input.nextInt();

// Find and display the Fibonacci number
System.out.println("The Fibonacci number at index " + index + " is " + fib(index));
System.out.println("The fib method was invoked is " + count + " time(s)."); // print the count
input.close();
   }

	/** The method for finding the Fibonacci number */ 
    public static long fib(long index) 
    { 
        count++; // increase the value of the counter every time the method starts
        if (index == 0) // Base case
return 0;
else if (index == 1) // Base case	base case
	return 1;
else // Reduction and recursive calls
	return fib(index - 1) + fib(index - 2);	
	}
}
