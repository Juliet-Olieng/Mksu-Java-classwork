import java.util.Scanner;

class Employee{
    String name;
    double salary;
    Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }
    void displayDetails(){
        System.out.println("Name:" +name);
        System.out.println("Salary:" +salary);
    }
}
class SalaryCalculator{
    double caculateBonus(double salary){
        double bonus =0.1*salary;
        return bonus;
    }
    double Tax(double salary){
        double tax=0.3*salary;
        return tax;
    }
}

public class MainApp2 {
    public static void main(String[] args) {
      Scanner scanner=new Scanner(System.in);
      System.out.println("Enter name and salary");
      Employee emplo=new Employee("Juliet",60000.00 );
      emplo.displayDetails(); 
      
      SalaryCalculator calc=new SalaryCalculator();
      double Bonus=calc.caculateBonus(60000.0);
      double Tax=calc.Tax(60000.0);
      System.out.println("Bonus:"+Bonus);
      System.out.println("Tax:" +Tax);
    }  
}

