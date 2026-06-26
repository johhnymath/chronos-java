package application;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class Exercicio4 {

	public static void main(String[] args) {
		
		Date d1 = new Date();
		
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		sdf2.setTimeZone(TimeZone.getTimeZone("GMT"));
		
		System.out.println("Hora Local do Acesso: " + sdf1.format(d1));
		System.out.println("Hora Local de Londres: " + sdf2.format(d1));
	}

}
