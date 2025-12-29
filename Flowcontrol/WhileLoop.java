// while loop is used to run aspecific code until a certain condition is met. this process continues until the expression is false

import java.util.Scanner;

class WhileLoop {
    // dispay numbers from 1 to 5
    public static void main(String[] args) {
        int i=1, n=5;
        while (i<=n) {
            System.out.println(i);
            i++;
            
        }
    }
}  

// Java program to find the sum of positive numbers
class SumOfPositiveNums{
    public static void main(String[] args) {
    int sum = 0;
    int number = 0;
    Scanner input = new Scanner(System.in);
    do {
    sum += number;
    System.out.println("Enter a number");
    number = input.nextInt();
    } while(number >= 0);
    System.out.println("Sum = " + sum);
   input.close();
    }
}

// Write a function to calculate the factorial of a number.
 class Solution{
    public static int calculateFactorial(int num){
        int n =1;
        for (int i=1; i<=num;i++){
            n *=i;
        }
        return n;
    }
    public static void main(String[] args) {
        int num =5;
        int results=calculateFactorial(num);
         System.out.println("Factorial of " + num + " is: " + results);
    }
 }
