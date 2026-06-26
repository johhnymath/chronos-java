package application;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;

public class Exercicio3 {

	public static void main(String[] args) {
		
		
		SimpleDateFormat smt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String APIDate = "2025-08-20T14:30:00Z";
		
		Date d1 = Date.from(Instant.parse(APIDate));
		
		System.out.println("Data-hora Local: " + smt.format(d1));
	}

}
