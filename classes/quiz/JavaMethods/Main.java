 class box
    {
        int width;
        int height;
        int length;
        int volume;
        void volume(int height, int length, int width)
        {
             volume = width*height*length;
        }
    }    
    class Prameterized_method
    {
        public static void main(String args[])
        {
            box obj = new box();
            obj.height = 1;
            obj.length = 5;
            obj.width = 5;
            obj.volume(3,2,1);
            System.out.println(obj.volume);        
        }
     }

     class equality
    {
        int x;
        int y;
        boolean isequal()
        {
            return(x == y);  
        }
    }    
    class Output
    {
        public static void main(String args[])
        {
            equality obj = new equality();
            obj.x = 5;
            obj.y = 5;
            System.out.println(obj.isequal());
        }
    }

    class box1
    {
        int width;
        int height;
        int length;
        int volume;
        void volume()
        {
             volume = width*height*length;
        }
    }    
    class Output1
    {
        public static void main(String args[])
        {
            box1 obj = new box1();
            obj.height = 1;
            obj.length = 5;
            obj.width = 5;
            obj.volume();
            System.out.println(obj.volume);        
        }
    }

class Output2 {

    // Method with variable number of arguments (varargs)
    public static int sum(int ...x) {
        int total = 0;  // initialize total
        for (int i : x) {
            total += i;  // add each argument
        }
        return total;
    }

    public static void main(String args[]) {    
        System.out.println(sum(10));            // Output: 10
        System.out.println(sum(10, 20));        // Output: 30
        System.out.println(sum(10, 20, 30));    // Output: 60
        System.out.println(sum(10, 20, 30, 40));// Output: 100
    }
}

 class area
    {
        int width;
        int length;
        int volume;
        area()
        {
           width=5;
           length=6;
        }
        void volume()
        {
             volume = width*length*height;
        }
    }    
    class cons_method
    {
        public static void main(String args[])
        {
            area obj = new area();
            obj.volume();
            System.out.println(obj.volume);        
        }
    }
