import java.util.Scanner;

class Person{
    String name;
    int age;
    // constructor
    Person(String name,int age){
        this.name=name;
        this.age=age;

    }
// method to dispay person details
void dispay(){
    System.out.println("Name:" +name);
    System.out.println("age:"+age);
} 
}
class Calculator{
    // method to add and subtract two numbers
    int add(int a,int b){
        int sum =a+b;
        return sum;
    }
    int subtract(int x, int y){
        int subtact=y-x;
        return subtact;

    }
}
// main application 
 public class MainApp {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        // taking object input from person class
        System.out.println("Enter name and age");
        String name =scanner.nextLine();
        int age = scanner.nextInt();
        Person person=new Person(name,age);
        person.dispay();
        System.out.println("Enter num1 and num2");
        int num1 =scanner.nextInt();
        int num2 =scanner.nextInt();
        
        Calculator calc=new Calculator();
        int sum=calc.add(num1,num2 );
        int minus =calc.subtract(num1,num2);
        System.out.println(sum);
        System.out.println(minus);

    }    
}