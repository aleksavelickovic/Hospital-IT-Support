package model;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Lekar extends Korisnik {

	final Set<Termin> termini = new HashSet<Termin>();

	public Lekar(int id, String korisnickoIme, String lozinka, String ime, String prezime, String jMBG, Pol pol,
			String adresa, String broj, Uloga uloga, LocalDateTime datumRegistracije) {
		super(id, korisnickoIme, lozinka, ime, prezime, jMBG, pol, adresa, broj, uloga, datumRegistracije);

	}

	public Collection<Termin> getTermini() {
		return Collections.unmodifiableCollection(termini);
	}

	@Override
	public String toString() {
		return id + "," + korisnickoIme + "," + lozinka + "," + ime + "," + prezime + "," + JMBG + "," + pol.ordinal()
				+ "," + adresa + "," + broj + "," + uloga.ordinal() + "," + datumRegistracije;
	}

	public void addTermin(Termin termin) {
		this.termini.add(termin);
		if (termin != null) {
			termin.lekar = this;
		}
	}

	public void addAllTermini(Collection<Termin> termini) {
		this.termini.addAll(termini);
		for (Termin termin : this.termini) {
			termin.lekar = this;
		}
	}

	public void removeTermin(Termin termin) {
		termin.lekar = null;
		this.termini.remove(termin);
	}

	public void removeAllTermine() {
		for (Termin termin : this.termini) {
			termin.lekar = null;
		}
		this.termini.clear();
	}
}
