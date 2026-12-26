import java.util.Scanner;
public class Evenoddarr {
    public int[] countOddEven(int[] arr){
    
        int even=0;
        int odd=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
         return new int[]{odd,even};
        }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int[] arr=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            Evenoddarr obj= new Evenoddarr();
            int[] result=obj.countOddEven(arr);
            System.out.println(result[0]);
            System.out.println(result[1]);
            sc.close();
        }
}
