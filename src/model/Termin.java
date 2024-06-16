package model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Termin {

	private int id;
	Lekar lekar;
	private LocalDateTime datum;
	Status status;
	String opis; // Opis terapije

	public Termin(int id, LocalDateTime datum, Lekar lekar, Status status, String opis) {
		super();
		this.id = id;
		this.datum = datum;
		this.status = status;
		this.opis = opis;
		// povezujemo termin i lekara
		this.lekar = lekar;
		// povezujemo lekara i termin
		if (lekar != null)
			lekar.termini.add(this);

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDateTime getDatum() {
		return datum;
	}

	public void setDatum(LocalDateTime datum) {
		this.datum = datum;
	}

	public Lekar getLekar() {
		return lekar;
	}

	public void setLekar(Lekar lekar) {
		this.lekar = lekar;
		if (lekar != null)
			lekar.termini.add(this);
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public String getOpis() {
		return opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	@Override
	public String toString() {
		return id + "," + lekar + "," + datum + "," + status + "," + opis;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) { // equals metoda
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Termin other = (Termin) obj;
		return id == other.id;
	}

}
