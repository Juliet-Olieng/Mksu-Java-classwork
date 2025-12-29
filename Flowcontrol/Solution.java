// If the score is greater than or equal to 50, return "Pass". Otherwise, return "Fail".
public class Solution {
    public static String checkScore(int score) {
        if (score >= 50) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {
        System.out.println(checkScore(55)); // Output: Pass
        System.out.println(checkScore(40)); // Output: Fail
    }
}
class Scores{
    public static void main(String[] args) {
        int scores=45;
        if (scores>=50) {
            System.out.println("pass");
            
        } else {
            System.out.println("fail");
            
        }
    }
    
}
