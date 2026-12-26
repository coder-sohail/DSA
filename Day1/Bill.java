public class Bill {
    public static void main(String[] args) {
        int n = 500;
        int bill = 0;
        if(n<=100){
            bill+=(n*2);
        }
        if(n>100 && n<=200){
            bill+=200;
            n-=100;
            bill+=(n*3);
        }if(n>200 && n<=400){
            bill+=500;
            n-=200;
            bill+=(n*5);
        }if(n>400){
            bill+=1500;
            n-=400;
            bill+=(n*7);
        }
        System.out.println(bill);
    }
}