package model;

import java.util.Objects;

public class ZdravstveniKarton {

	private int id;
	Pacijent pacijent;

	public ZdravstveniKarton(int id, Pacijent pacijent) {
		super();
		this.id = id;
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

	@Override
	public String toString() {
		return "ZdravstveniKarton [pacijent=" + pacijent.getId() + "]";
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
		ZdravstveniKarton other = (ZdravstveniKarton) obj;
		return id == other.id;
	}

}
