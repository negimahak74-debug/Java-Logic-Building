import java.util.Scanner;
public class TransMat {
    public int[][] transpose(int[][] mat) {
        int trans[][]=new int[mat[0].length][mat.length];
        for(int i=0;i<mat.length;i++){
          for(int j=0;j<mat[0].length;j++){
            trans[j][i]=mat[i][j];
          }
        }
        return trans;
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
TransMat obj=new TransMat();
int[][] result=obj.transpose(mat);
for(int i=0;i<result.length;i++){
    for(int j=0;j<result[0].length;j++){
        System.out.print(result[i][j]+" ");
    }
    System.out.println();
}
sc.close();
}
}
