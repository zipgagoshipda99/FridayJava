import java.time.LocalDate;

public class DateTest {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        LocalDate laterDate = date.plusDays(67);
        System.out.println(laterDate);
        System.out.println(laterDate.getDayOfWeek());

    }
}
