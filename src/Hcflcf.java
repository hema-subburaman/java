import java.util.Scanner;

public class Hcflcf {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number1:");
        int a = scan.nextInt();
        System.out.println("Enter a number2:");
        int b = scan.nextInt();
//        int ans = hcf(a,b);
//        System.out.println("HCF of " + a + " and " + b + " is: " + ans);
//    }
//    static int hcf(int a, int b)
//    {
//        int hcf = 1;
//        for(int i = 1; i<=a && i<=b; i++)
//        {
//            if(a%i ==0 && b%i == 0)
//            {
//                hcf = i;
//            }
//
//        }
//        return hcf;
        int num1 = a;
        int num2 = b;
        while(b!=0)
        {
            int temp = b;
            b= a%b;
            a = temp;
        }
        System.out.println("HCF of " +num1 + " and " + num2 + " is :" +a);
        int lcm = (num1*num2)/a;
        System.out.println("LCM of " +num1 + " and " + num2 + " is : " +lcm);
    }
}
