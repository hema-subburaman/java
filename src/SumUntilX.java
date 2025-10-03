import java.util.Scanner;

public class SumUntilX {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String input;
        int sum = 0;
        System.out.println("Enter numbers(type 'x' to stop):");
        while (true)
        {

            input = scan.next();
            if(input.equalsIgnoreCase("x")) {
                break;
            }
            sum += Integer.valueOf(input);
        }
        System.out.println("Sum: " +sum);
    }
}
