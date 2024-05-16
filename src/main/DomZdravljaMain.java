package main;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import model.DomZdravlja;
import view.Login;

public class DomZdravljaMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		DomZdravlja.ucitaj();
		Login login = new Login();
		login.setVisible(true);
//		LocalDateTime now = LocalDateTime.now();
//		System.out.println(now.getDayOfMonth()+"."+now.getMonthValue()+"."+now.getYear()+" "+now.getHour()+":"+now.getMinute());
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm");
		String DatumIVremeString = now.format(formatter);
		LocalDateTime DatumIVreme = LocalDateTime.parse(DatumIVremeString, formatter);
		System.out.println(DatumIVreme);

	}

}
