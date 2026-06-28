package application;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Exercicio6 {

	public static void main(String[] args) {
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Date d1 = new Date(System.currentTimeMillis());
		
		Calendar cal = Calendar.getInstance();
		cal.setTime(d1);
		cal.add(Calendar.DAY_OF_MONTH, 7);
		
		d1 = cal.getTime();
		
		System.out.println("Data de vencimento: " + sdf.format(d1));
	}

}
