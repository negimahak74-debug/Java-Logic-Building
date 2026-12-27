import java.util.Scanner;
public class Evenchar {
     public String getEvenCharacters(String s) {
        String str="";
        for(int i=0;i<s.length();i++){
            if(i%2==0){
              str+=s.charAt(i);
            }
        }
        return str;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        Evenchar obj=new Evenchar();
        String result=obj.getEvenCharacters(s);
        System.out.println(result);
    sc.close();
}
    }
