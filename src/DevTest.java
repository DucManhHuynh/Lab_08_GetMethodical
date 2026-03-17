import java.util.Scanner;
public class DevTest
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        String mNumber = SafeInput.getRegExString(in, "Enter UC Student M number", "^(M|m)\\d{8}$"
        );

        System.out.println("M number: " + mNumber);
    }
}