public class MatrixDiv{
    public static void main(String[]args){
        int a[][] = {
            {4,6},
            {8,10}
        };
        int b[][] = {
            {2,4},
            {6,2}
        };
        double c[][]=new int[2][2];
        for(int i=0; i < a.length;i++){
            for(int j =0; j < a[0].length; j++){
                c[i][j] = a[i][j] / b[i][j];
            }
        }
        for(int i =0; i < a.length; i++){
            for(int j =0; j < a[0].length; j++){
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}
