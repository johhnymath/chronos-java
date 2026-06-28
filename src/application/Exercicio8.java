package application;

import java.time.Instant;
import java.util.Calendar;
import java.util.Date;

public class Exercicio8 {

	public static void main(String[] args) {
		
		Date d1 = Date.from(Instant.parse("2025-12-25T08:30:00Z"));
		Calendar cal = Calendar.getInstance();
		
		cal.setTime(d1);
		int ano = cal.get(Calendar.YEAR);
		int mes = 1 + cal.get(Calendar.MONTH);
		int diaMes = cal.get(Calendar.DAY_OF_MONTH);
		int diaSemana = cal.get(Calendar.DAY_OF_WEEK);
		
		System.out.println("Ano do evento: " + ano);
		System.out.println("Mês do evento: " + mes);
		System.out.println("Dia do mês do evento: " + diaMes);
		System.out.println("Dia da semana do evento: " + diaSemana);
		
	}

}
