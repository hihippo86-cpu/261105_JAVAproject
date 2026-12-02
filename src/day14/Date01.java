package day14;
import java.util.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Calendar;
public class Date01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date d = new Date();
		System.out.println(d);
		
		Calendar c = Calendar.getInstance(); //추상클래서, new로 객체 생성 불가능
		int year = c.get(Calendar.YEAR); //멤버변수 static final
		System.out.println(year);
		int month = c.get(Calendar.MONTH); //멤버변수 static final
		System.out.println(month+1);
		int day = c.get(Calendar.DAY_OF_MONTH); //멤버변수 static final
		System.out.println(day);
		
		
		LocalDate date = LocalDate.now();
		System.out.println(date);
		
		
		
		LocalDateTime datetime = LocalDateTime.now();
		System.out.println(datetime);
	}

}
