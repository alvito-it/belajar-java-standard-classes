package alvitogamestore.classes;

import java.util.Calendar;
import java.util.Date;

public class DateApp {
    public static void main(String[] args) {
//        Date date = new Date();
//        System.out.println(date);

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, 2003);
        calendar.set(Calendar.MONTH, Calendar.JANUARY);
//        calendar.set(Calendar.MONTH, -7);
        calendar.set(Calendar.DATE, 2);
        calendar.set(Calendar.HOUR_OF_DAY, 18);

        Date date = calendar.getTime();
        System.out.println(date);
    }
}
