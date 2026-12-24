
import java.util.Scanner;
class PrimeNumber{
    static boolean isPrime(int n){
        boolean isPrime=true;
        if(n<=1){
            isPrime=false;
        }
        for(int i=2;i<n;i++){
            if(n%i==0){
                isPrime=false;
                break;
            }
            
        }
        return isPrime;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean result=isPrime(n);
        System.out.println(result);
        sc.close();
    }
}