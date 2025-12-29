// Array in 1 dimension
public class Array{
   public static void main(String[] args) {
      // declare and initialize an array
      int [] scores={10,20,30,40,50,60};
      // scores[0];
      System.out.println("first element " + scores[0]);
      System.out.println("first element " + scores[1]);
      System.out.println("first element " + scores[2]);
      System.out.println("first element " + scores[3]);
      // using for loop
      for(int i=0; i<5;i++){
         System.out.println(scores[i]);
      }
      // using length
System.out.println("using length");
 int sum=0;
      for(int i=0; i<scores.length;i++){
         System.out.println(scores[i]);
   sum+=scores[i];
      }
      System.out.println("sum is "+sum);
      // declare and initialize an array called price 
// values=20.5,50,30,3.5
   double[] prices = {20.5, 50, 30, 3.5};


   } 
}

