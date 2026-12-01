import java.util.GregorianCalendar;
public class Calendar {
    public static void main(String[] args) {
        GregorianCalendar calendar = new GregorianCalendar();
        System.out.println("Current date and time: " + calendar.getTime());
        System.out.println("Year: " + calendar.get(GregorianCalendar.YEAR));
        System.out.println("Month: " + calendar.get(GregorianCalendar.MONTH));
        System.out.println("Day of Month: " + calendar.get(GregorianCalendar.DAY_OF_MONTH));
        calendar.setTimeInMillis(123456789L);
        System.out.println("Updated date and time: " + calendar.getTime());
    }
}
