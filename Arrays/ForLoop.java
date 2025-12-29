// iteration using for loop
class ForLoop {
    public static void main(String[] args) {
        int [] age={12,4,5,3};
        for (int i = 0; i < age.length; i++) {
            System.out.println(age[i]);
            
        }
    }
}

// using for each
 class ForEach{
    public static void main(String[] args) {
        int []age={12,4,5,3,2};
        for (int i : age) {
            System.out.println(i);
        }
    }    
}
// Write a function to calculate the average of an array of numbers.
// • Return the average of all numbers in the array arr with the size arrSize.

// class Solution{
//     public static double calculateAverage(int []arr,int arrSize){
//         double sum=0;
//         double average;
//         for (int i : arr) {
//            sum +=i;
//            average=sum/arrSize;
//            return average; 
//         }
        

//     }
//         public static void main(String[]args){
//             calculateAverage({10,20,30,40}, 5);
//          System.out.println(average);   
//         }
// }
