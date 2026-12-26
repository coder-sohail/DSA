public class Bill2 {
    public static void main(String[] args) {
        int n = 500;
        if(n<=100){
            System.out.println("Bill: "+ n*2);
        }else if(n<=200){
            System.out.println("Bill: "+ (200 + (n-100)*3));
        }else if(n<=400){
            System.out.println("Bill: "+ (500 + (n-200)*5));
        }else if(n>400){
            System.out.println("Bill: "+ (1500 + (n-400)*7));
        }
    }    
}