package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Exercicio1 {

	public static void main(String[] args) throws ParseException {
		
		//Instanciação dos formatadores de data
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		//Conversão de uma String no formato sdf1 para uma data 
		Date d1 = sdf1.parse("15/11/2026");
		
		//Exibição da data com o formatador sdf2
		System.out.println(sdf2.format(d1));

	}

}
