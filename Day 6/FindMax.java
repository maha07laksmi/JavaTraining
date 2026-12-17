public class FindMax{
    public static void main(String[]args){
        int a[][] = {
            {23,76},
            {30,40},
            {82,95}
        };
        for(int j=0; j<a[0].length;j++){
            int max = 0;
            for(int i=0;i<a.length;i++){
                if(a[i][j]>max){
                    max = a[i][j];
                }
            }
        System.out.println("Maximum number is :" + max);
    }
}
}