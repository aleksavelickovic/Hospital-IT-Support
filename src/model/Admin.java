package model;

import java.time.LocalDateTime;

public class Admin extends Korisnik {

	public Admin(int id, String korisnickoIme, String lozinka, String ime, String prezime, String jMBG, Pol pol,
			String adresa, String broj, Uloga uloga, LocalDateTime datumRegistracije) {
		super(id, korisnickoIme, lozinka, ime, prezime, jMBG, pol, adresa, broj, uloga, datumRegistracije);
		// TODO Auto-generated constructor stub
	}

}
