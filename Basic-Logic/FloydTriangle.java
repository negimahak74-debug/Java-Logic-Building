import java.util.Scanner;
public class FloydTriangle {
    public void printFloydTriangle(int n) {
       int num=1;
       for(int i=0;i<=n;i++){
         for(int j=0;j<i;j++){
            System.out.print(num+" ");
             num++;
         }
        
         System.out.println();
       }
    }
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    FloydTriangle obj=new FloydTriangle();
    obj.printFloydTriangle(n);
    sc.close();
}
}