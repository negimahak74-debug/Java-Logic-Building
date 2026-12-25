import java.util.Scanner;
public class Sumcubes {
    int sumOfSeries(int n){
        int sum=0;
        for(int i=1;i<=n;i++){
            sum+=Math.pow(i,3);
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Sumcubes obj=new Sumcubes();
        int result=obj.sumOfSeries(n);
        System.out.println(result);
        sc.close();
    }
    
}
