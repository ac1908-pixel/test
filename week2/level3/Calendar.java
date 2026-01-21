import java.util.*;

class MyCalendar {

    public static boolean leap(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year = sc.nextInt();
        int month = sc.nextInt();   // 1–12
        month--;                   // convert to 0–11

        int[] days = {
            31, leap(year) ? 29 : 28, 31, 30,
            31, 30, 31, 31,
            30, 31, 30, 31
        };

        String[] monthNames = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };

        // Zeller’s congruence
        int d = 1;
        int y0 = year - (14 - (month + 1)) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = (month + 1) + 12 * ((14 - (month + 1)) / 12) - 2;
        int d0 = (d + x + 31 * m0 / 12) % 7;

        // Header
        System.out.println(monthNames[month] + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // Initial spacing
        for (int i = 0; i < d0; i++) {
            System.out.print("    ");
        }

        // Print days
        int dayOfWeek = d0;
        for (int day = 1; day <= days[month]; day++) {
            System.out.printf("%4d", day);
            dayOfWeek++;

            if (dayOfWeek == 7) {
                dayOfWeek = 0;
                System.out.println();
            }
        }
    }
}
