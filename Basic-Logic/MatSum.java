import java.util.Scanner;
public class MatSum {
    public int sumOfMatrix(int[][] mat) {
        int sum=0;
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                sum+=mat[i][j];
            }
        }
          return sum;
}
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int m=sc.nextInt();
    int mat[][]=new int[n][m];
    for(int i=0;i<n;i++){
    for(int j=0;j<m;j++){
        mat[i][j]=sc.nextInt();
    }
    }
    MatSum obj=new MatSum();
    int result=obj.sumOfMatrix(mat);
    System.out.println(result);
    sc.close();
}
}
