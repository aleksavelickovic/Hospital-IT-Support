package model;

import java.util.ArrayList;
import java.util.Objects;

public class ZdravstveniKarton {

	private int id;
	Pacijent pacijent;
	public ArrayList<Integer> idjeviTermina; // ID-jevi termina koji se nalaze u ovom ZKartonu

	public ZdravstveniKarton(int id, Pacijent pacijent) {
		super();
		this.id = id;
		this.idjeviTermina = new ArrayList<Integer>(); // Ova Lista se popunjava prilikom ucitavanja zdravstveniKartoniTermini.csv
		// zdravstveni karton povezan sa pacijentom
		this.pacijent = pacijent;
		// pacijent povezan sa zdravstvenim kartonom
		if (pacijent != null)
			pacijent.zdravstveniKarton = this;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Pacijent getPacijent() {
		return pacijent;
	}

	public void setPacijent(Pacijent pacijent) {
		this.pacijent = pacijent;
	}

	public ArrayList<Integer> getIdjeviTermina() {
		return idjeviTermina;
	}

	public void setIdjeviTermina(ArrayList<Integer> idjeviTermina) {
		this.idjeviTermina = idjeviTermina;
	}

	@Override
	public String toString() { //radi cuvanja
		return id + "," + pacijent;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) { //equals metoda
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ZdravstveniKarton other = (ZdravstveniKarton) obj;
		return id == other.id;
	}

}
