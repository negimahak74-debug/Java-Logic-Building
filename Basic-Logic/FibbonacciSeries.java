import java.util.Scanner;
public class FibbonacciSeries {
    static int  nthFibonacci(int n) {
        int firstnum=0;
        int secoundnum=1;
        int sum=0;
        for(int i=0;i<n;i++){
            sum=firstnum+secoundnum;
            firstnum=secoundnum;
            secoundnum=sum;
        }
    
    return  firstnum;
}
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the number");
        int n=sc.nextInt();
        int fiboseries=nthFibonacci(n);
        System.out.println(fiboseries);
        sc.close();
}
}

