import java.util.Scanner;
public class Exceptsum {
    public int sumExceptFirstLast(int[] arr) {
    int sum=0;
    for(int i=1;i<arr.length-1;i++){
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
     Exceptsum obj=new Exceptsum();
     int result=obj.sumExceptFirstLast(arr);
     System.out.println(result);
     sc.close();
}
    }
