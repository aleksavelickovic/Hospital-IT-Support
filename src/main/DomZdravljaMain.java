package main;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;

import model.DomZdravlja;
import model.ZdravstveniKarton;
import view.Login;

@SuppressWarnings("unused")
public class DomZdravljaMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//		DomZdravlja.ucitaj();
		Login login = new Login();
		login.setVisible(true);

		// Debagovanje
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm");
		String DatumIVremeString = now.format(formatter);
		LocalDateTime DatumIVreme = LocalDateTime.parse(DatumIVremeString, formatter);
		System.out.println("Trenutni datum i vreme: " + DatumIVreme);

		int poslednjiIdKorisnici = Collections.max(DomZdravlja.getKorisnici().keySet());
		System.out.println("Poslednji ID korisnika: " + poslednjiIdKorisnici);

		int poslednjiIdZKartoni = Collections.max(DomZdravlja.getZdravstvenikartoni().keySet());
		System.out.println("Poslednji ID zdravstvenih kartona: " + poslednjiIdZKartoni);

		int poslednjiIdTermini = Collections.max(DomZdravlja.getTermini().keySet());
		System.out.println("Poslednji ID termina: " + poslednjiIdTermini);

		//		System.out.println(DomZdravlja.getTermini().get(DomZdravlja.getZdravstvenikartoni().get(1).idjeviTermina.get(0))
		//				.getOpis());

		//		for (ZdravstveniKarton zkarton : DomZdravlja.getZdravstvenikartoni().values()) { // TODO Ovako pristupas zdravstvenom kartonu "Preko pacijenta"
		//			if (zkarton.getPacijent().getId() == 12) {
		//				System.out.println(DomZdravlja.getTermini().get(zkarton.idjeviTermina.get(0)).getOpis());
		//			}
		//		}

		//		System.out.println(DomZdravlja.getKorisnici().get(1).getDatumRegistracije().isAfter(LocalDateTime.now()));
		//		System.out.println(LocalDateTime.now().isAfter(DomZdravlja.getKorisnici().get(1).getDatumRegistracije()));

	}

}
