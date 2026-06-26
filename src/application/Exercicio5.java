package application;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Exercicio5 {

	public static void main(String[] args) {
		
		Date d1 = new Date();
		
		SimpleDateFormat sdfUS = new SimpleDateFormat("MM/dd/yyyy");
		
		System.out.println("Data atual no formato norte-americano: " + sdfUS.format(d1));

	}

}
