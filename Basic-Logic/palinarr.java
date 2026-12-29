import java.util.Scanner;
public class palinarr {
   public static boolean isPalindrome(int[] arr) {
      boolean  isPalindrome=true;
    int[] brr=new int[arr.length];
    int j=0;
    for(int i=arr.length-1;i>=0;i--){
      brr[j]=arr[i];
      j++;
    }
    for(int i=0;i<arr.length;i++){
    if(brr[i]!=arr[i]){
      isPalindrome=false;
    }
    else{
      isPalindrome=true;
    }
   }
   return isPalindrome;
}
public static void main(String[] args){
   Scanner sc=new Scanner(System.in);
   int n=sc.nextInt();
   int[] arr=new int[n];
   for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
   }
   boolean result=isPalindrome(arr);
   System.out.println(result);
   sc.close();
}


    
}
