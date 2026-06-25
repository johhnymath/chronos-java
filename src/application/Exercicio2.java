package application;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class Exercicio2 {

	public static void main(String[] args) {
		
		//Instanciação do formatador de data, usando o GMT como o padrão para o horário.
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
		
		//Intanciação da data que representa 1 dia e 12 horas após o início do Epoch
		Date d1 = new Date(1000L * 60L * 60L * 36L );
		
		//Exibição na tela com o formatador sdf
		System.out.println(sdf.format(d1));

	}

}
