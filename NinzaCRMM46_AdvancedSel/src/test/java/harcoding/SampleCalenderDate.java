package harcoding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class SampleCalenderDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Date d= new Date();
		System.out.println(d);
		//want date in format dd-MM-yyyy
		SimpleDateFormat simple=new SimpleDateFormat("dd-MM-yyyy");
		String currentdate = simple.format(d);//will give the current dtae
		System.out.println(currentdate);
		//date after 45 days from current date
		Calendar cal = simple.getCalendar();//open the calender
				cal.add(cal.DAY_OF_MONTH, 45);
		String expectedclosedate = simple.format(cal.getTime());
		System.out.println(expectedclosedate);//date after 45 days
	
	}

}
