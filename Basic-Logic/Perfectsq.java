import java.util.Scanner;
public class Perfectsq {
    static int countSquares(int n){
        int count=0;
       for(int i=1;i*i<n;i++){
            count++;
        } 
       
       return count;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int result=countSquares(n);
        System.out.println(result);
        sc.close();
    }
}
