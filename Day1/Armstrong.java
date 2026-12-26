public class Armstrong {
    public static void main(String[] args) {
        int n = 153;
        int a = n;
        int digit;
        int num = 1;
        int arm = 0;
        String s = Integer.toString(a);
        for (int i = 0; i < s.length(); i++) {
            digit = n%10;
            num = (int) Math.pow(digit, s.length());
            arm+=num;
            num = 1;
            n/=10;
        }
        System.out.println(arm==a);
    }
}