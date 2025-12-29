// for each is used to iterate through elements of an array, arrayLiat and a collection
class ForEach {
    public static void main(String[] args) {
        // create an array
        int [] numbers={3,9,5,-5};
        // loop
        for (int number :numbers) {
            System.out.println(number);
            
        }
    }  
}

// calculate the sum of all elements of an array
class SumOfArray {
    public static void main(String[] args) {
        int[] numbers={3,4,5,-5,0,12};
        int sum =0;
        for(int number:numbers){
            sum += number;
        }
        System.out.println("sum = "+sum);
    }   
}
//Challenge:
// Write a function to calculate the sum of elements in a list.
//  Return the sum of all elements in the array arr.
//  For example, if arr[] = {10, 20, 30, 40, 50} and arrSize = 5, the expected output is 150.  

class Solution {
    public static int calculateSum(int[] arr, int arrSize) {
        int sum = 0;
        for (int i = 0; i < arrSize; i++) {
            sum += arr[i];
        }
        return sum;
    }

    // Example test
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int arrSize = 5;
        int sumForLoop = calculateSum(arr, arrSize);
 // Expected: 150
        System.out.println("Sum: " + sumForLoop); // Expected: 150
    }
}
