import java.util.*;
public class Functions4 {
    public static void printFactorial(int a){
        int fact = 1;
        if(a>1){
            while(a>1){
                fact*=a;
                a--;
            }
        }
        System.out.println(fact);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        printFactorial(a);
    }
}
