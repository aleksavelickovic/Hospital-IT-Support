package model;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class Korisnik {

	protected int id;
	protected String korisnickoIme;
	protected String lozinka;
	protected String ime;
	protected String prezime;
	protected String JMBG;
	protected Pol pol;
	protected String adresa;
	protected String broj;
	protected Uloga uloga;
	protected LocalDateTime datumRegistracije;

	public Korisnik(int id, String korisnickoIme, String lozinka, String ime, String prezime, String jMBG, Pol pol,
			String adresa, String broj, Uloga uloga, LocalDateTime datumRegistracije) {
		super();
		this.id = id;
		this.korisnickoIme = korisnickoIme;
		this.lozinka = lozinka;
		this.ime = ime;
		this.prezime = prezime;
		JMBG = jMBG;
		this.pol = pol;
		this.adresa = adresa;
		this.broj = broj;
		this.uloga = uloga;
		this.datumRegistracije = datumRegistracije;
	}

	@Override
	public String toString() { // Radi dalje obrade (cuvanja/ucitavanja) ToString izgleda kao u CSV fajlu:
		return id + "," + korisnickoIme + "," + lozinka + "," + ime + "," + prezime + "," + JMBG + "," + pol.ordinal()
				+ "," + adresa + "," + broj + "," + uloga.ordinal() + "," + datumRegistracije;
	}

	// geteri i seteri
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getKorisnickoIme() {
		return korisnickoIme;
	}

	public void setKorisnickoIme(String korisnickoIme) {
		this.korisnickoIme = korisnickoIme;
	}

	public String getLozinka() {
		return lozinka;
	}

	public void setLozinka(String lozinka) {
		this.lozinka = lozinka;
	}

	public String getIme() {
		return ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getPrezime() {
		return prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public String getJMBG() {
		return JMBG;
	}

	public void setJMBG(String jMBG) {
		JMBG = jMBG;
	}

	public Pol getPol() {
		return pol;
	}

	public void setPol(Pol pol) {
		this.pol = pol;
	}

	public String getAdresa() {
		return adresa;
	}

	public void setAdresa(String adresa) {
		this.adresa = adresa;
	}

	public String getBroj() {
		return broj;
	}

	public void setBroj(String broj) {
		this.broj = broj;
	}

	public Uloga getUloga() {
		return uloga;
	}

	public void setUloga(Uloga uloga) {
		this.uloga = uloga;
	}

	public LocalDateTime getDatumRegistracije() {
		return datumRegistracije;
	}

	public void setDatumRegistracije(LocalDateTime datumRegistracije) {
		this.datumRegistracije = datumRegistracije;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	// korisnik1.equals(korisnik2)
	@Override
	public boolean equals(Object obj) { // Komparator (Override-ovana) equals metoda
		// korsnik2 = korisnik1
		// korisnik1.equals(korisnik2)
		if (this == obj)
			return true;
		// korisnik1.equals(null)
		if (obj == null)
			return false;
		// korisnik1.equals(termin1)
		if (getClass() != obj.getClass())
			return false;
		Korisnik other = (Korisnik) obj;
		return id == other.id;
	}

}
