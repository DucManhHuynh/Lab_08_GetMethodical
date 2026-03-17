import java.util.Scanner;

public class BirthDateTime
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        int year;
        int month;
        int day;
        int hour;
        int minute;
        int maxDay;

        year = SafeInput.getRangedInt(scanner, "Enter birth year", 1950, 2015);
        month = SafeInput.getRangedInt(scanner, "Enter birth month", 1, 12);

        switch(month)
        {
            case 2:
                maxDay = 29;
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                maxDay = 30;
                break;

            default:
                maxDay = 31;
                break;
        }

        day = SafeInput.getRangedInt(scanner, "Enter birth day", 1, maxDay);
        hour = SafeInput.getRangedInt(scanner, "Enter birth hour", 1, 24);
        minute = SafeInput.getRangedInt(scanner, "Enter birth minute", 1, 59);

        System.out.println("\nBirth Date and Time:");
        System.out.println(year + "-" + month + "-" + day + " " + hour + ":" + minute);
    }
}