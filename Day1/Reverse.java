import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            int n = sc.nextInt();
            int rev=0;
            int digit;
            while(n!=0){
                digit = n%10;
                rev = (rev*10)+digit;
                n/=10;
            }
            System.out.println(rev);
        }catch(Exception e){
            System.out.println(0);
        }
    }
}