import java.util.Scanner;

public class Leapyear {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int year = scan.nextInt();
        boolean ans = isleapyear(year);
        System.out.println(ans);

    }
    static boolean isleapyear(int year)
    {
        if(year%100==0)
        {
            if(year%400==0)
            {
                return true;
            }
            else {
                return false;
            }
        }
        else {
            if(year%4==0)
            {
                return true;
            }
            return false;
        }
    }
}
