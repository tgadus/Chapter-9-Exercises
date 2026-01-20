import java.util.GregorianCalendar;

public class Exercise9_5 {
  public static void main(String[] args) {

    // Task 1: Display the current year, month, and day
    GregorianCalendar calendar = new GregorianCalendar();

    int year = calendar.get(GregorianCalendar.YEAR);
    int month = calendar.get(GregorianCalendar.MONTH); // 0-based
    int day = calendar.get(GregorianCalendar.DAY_OF_MONTH);

    System.out.println("Current date:");
    System.out.println("Year: " + year);
    System.out.println("Month: " + (month + 1)); // convert to 1-based
    System.out.println("Day: " + day);

    // Task 2: Set time to 1234567898765L and display year, month, day
    calendar.setTimeInMillis(1234567898765L);

    int newYear = calendar.get(GregorianCalendar.YEAR);
    int newMonth = calendar.get(GregorianCalendar.MONTH);
    int newDay = calendar.get(GregorianCalendar.DAY_OF_MONTH);

    System.out.println("\nDate for 1234567898765L:");
    System.out.println("Year: " + newYear);
    System.out.println("Month: " + (newMonth + 1));
    System.out.println("Day: " + newDay);
  }
}