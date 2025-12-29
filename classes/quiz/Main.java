import java.util.Scanner;
class ThisKeyword {
    private int a = 4;
    private int b = 1;  
                                                                                                           
void getSum(int a, int b) {
    this.a = a;                                                                                                
    this.b = b;
    System.out.println(this.a + this.b);
    }
}

public class Main {
public static void main(String args[]) {
    ThisKeyword T = new ThisKeyword();
    T.getSum(3, 5);
          }
}
class box
    {
        int width;
        int height;
        int length;
    }
    class mainclass
    {
        public static void main(String args[])
        {        
             box obj = new box();
             obj.width = 10;
             obj.height = 2;
             obj.length = 10;
             int y = obj.width * obj.height * obj.length;
             System.out.print(y);
        }
    }

     class box1
    {
        int width;
        int height;
        int length;
    }
    class mainclass1
    {
        public static void main(String args[])
        {  
            box1 obj1=new box1();  
            box1 obj2 = new box1();
            obj1.height = 1;
            obj1.length = 2;
            obj1.width = 1;
            obj2 = obj1;
            System.out.println(obj2.height);
        }
    }

     class box2
   {
        int width;
        int height;
        int length;
   }
    class mainclass2
    {
        public static void main(String args[])
        {        
            box2 obj = new box2();
            System.out.println(obj);
        }
    }

    class main_class
    {
        public static void main(String args[])
        {
            int x = 9;
            if (x == 9)
            {
                int x = 8;
                System.out.println(x);
            }
        }
    }