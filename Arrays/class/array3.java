// 3D array
public class Array3 {
    public static void main(String[] args) {
        int sum=0;
        int score[][][]={
           { {10,20,30},
            {40,50,60}
        },

            {
                {90,70,30},
            {40,80,60}
        }

        };
        for (int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                for(int k=0;k<3;k++){
                System.out.print(" " +score[i][j][k]);
                sum+=score[i][j][k];
            }
            System.out.println();
            }
           System.out.println();
        }System.out.println("the sum is "+sum);
                    }
        
        
    }
    

