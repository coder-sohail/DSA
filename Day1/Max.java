public class Max {
    public static void main(String[] args) {
        int x = 321;
        int rev = 0;
        int digit;
        int ans;
        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;
        if((x>=max-1)&&(x<=min)){
            System.out.println(0);
            ans = 0;
        }else if((x<=max-1)&&(x>=min)){
            while(x!=0){
                digit = x%10;
                rev = (rev*10)+digit;
                x/=10;
            }
            ans = rev;
        }
    }
}
