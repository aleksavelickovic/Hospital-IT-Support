package model;

import java.time.LocalDateTime;

public class Pacijent extends Korisnik {

	ZdravstveniKarton zdravstveniKarton; // Pored zajednickih osobina svih korisnika, pacijent ima i Zdravstveeni karton

	public Pacijent(int id, String korisnickoIme, String lozinka, String ime, String prezime, String jMBG, Pol pol,
			String adresa, String broj, Uloga uloga, LocalDateTime datumRegistracije,
			ZdravstveniKarton zdravstveniKarton) {
		super(id, korisnickoIme, lozinka, ime, prezime, jMBG, pol, adresa, broj, uloga, datumRegistracije);

		// povezali smo pacijenta i zdravstveni karton
		this.zdravstveniKarton = zdravstveniKarton;
		// povezali smo zdravstveni karton i pacijenta
		if (zdravstveniKarton != null) // mora provera
			zdravstveniKarton.pacijent = this;
	}

	@Override
	public String toString() {
		return id + "," + korisnickoIme + "," + lozinka + "," + ime + "," + prezime + "," + JMBG + "," + pol.ordinal()
				+ "," + adresa + "," + broj + "," + uloga.ordinal() + "," + datumRegistracije;
	}

	public ZdravstveniKarton getZdravstveniKarton() {
		return zdravstveniKarton;
	}

	public void setZdravstveniKarton(ZdravstveniKarton zdravstveniKarton) {
		this.zdravstveniKarton = zdravstveniKarton;
	}

}
