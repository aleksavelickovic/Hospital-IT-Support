package model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Termin {
	
	private int id; 
	private LocalDateTime datum;
	Lekar lekar;
	
	public Termin(int id, LocalDateTime datum, Lekar lekar) {
		super();
		this.id = id;
		this.datum = datum;
		// povezujemo termin i lekara
		this.lekar = lekar;
		// povezujemo lekara i termin
		if(lekar != null)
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
		if(lekar != null)
			lekar.termini.add(this);
	}

	@Override
	public String toString() {
		return "Termin [id=" + id + ", datum=" + datum + ", lekar=" + lekar.getId() + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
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
