// accessing elements in an array

class ExampleOfArray{
    public static void main(String[] args) {
        int [] age={12,4,5,2,5};
        System.out.println("First Element: " + age[0]);
        System.out.println("Second Element: " + age[1]);
        System.out.println("Third Element: " + age[2]);
    }
}

class array_output
    {
        public static void main(String args[])
        {
            int array_variable [] = new int[10];
        for (int i = 0; i < 10; ++i)
            {
                array_variable[i] = i;
                System.out.print(array_variable[i] + " ");
                i++;
            }
        }
    }

     class multidimention_array
    {
        public static void main(String args[])
        {
            int arr[][] = new int[3][];
            arr[0] = new int[1];
            arr[1] = new int[2];
            arr[2] = new int[3];              
        int sum = 0;
        for (int i = 0; i < 3; ++i)
            for (int j = 0; j < i + 1; ++j)
                    arr[i][j] = j + 1;
        for (int i = 0; i < 3; ++i)
            for (int j = 0; j < i + 1; ++j)
                    sum += arr[i][j];
        System.out.print(sum);    
        }
    }

     class evaluate
    {
        public static void main(String args[])
            {
            int arr[] = new int[] {0 , 1, 2, 3, 4, 5, 6, 7, 8, 9};
            int n = 6;
                n = arr[arr[n] / 2];
            System.out.println(arr[n] / 2);
            }
    }

class array_output1
    {
        public static void main(String args[])
        {
            char array_variable [] = new char[10];
        for (int i = 0; i < 10; ++i)
            {
                array_variable[i] = 'i';
                System.out.print(array_variable[i] + "");
            }
        }
    }

     class array_output2
    {
        public static void main(String args[])
        {
            int array_variable[][] = {{ 1, 2, 3}, { 4 , 5, 6}, { 7, 8, 9}};
            int sum = 0;
            for (int i = 0; i < 3; ++i)
                for (int j = 0; j <  3 ; ++j)
                    sum = sum + array_variable[i][j];
            System.out.print(sum / 5);
                }        }
    
