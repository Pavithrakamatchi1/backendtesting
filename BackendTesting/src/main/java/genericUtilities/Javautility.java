package genericUtilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class Javautility {
	public int getRandomnumber() {
		Random random=new Random();
		int ranDomnumber=random.nextInt(5000);
		return ranDomnumber;
	}
   public String getSystemdateYYYYMMDD() {
	   java.util.Date dateobj=new java.util.Date();
	   
	   SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
	   String date=sdf.format(dateobj);
	   return date;
}
 public String getRequiredDateYYYYDDMM(int days) {
		

		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqDate=sim.format(cal.getTime());
		return reqDate;
 }
}