import java.util.Scanner;
public class Sumarr {
    public int arraySum(int arr[]){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Sumarr obj=new Sumarr();
        int result=obj.arraySum(arr);
        System.out.println(result);
        sc.close();
    }
}
