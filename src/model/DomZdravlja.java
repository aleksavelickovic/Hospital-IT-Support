package model;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DomZdravlja {

	private static final String DATE_TIME_FORMAT = "dd.MM.yyyy. HH:mm"; // Ove 2 linije formatiraju datum u csv fajlovima
	@SuppressWarnings("unused")
	private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern(DATE_TIME_FORMAT);

	private static final String DATA_FOLDER = "data";
	private static final Path KORISNICI_PUTANJA = Paths.get(DATA_FOLDER, "korisnici.csv"); // Trazenje putanja na kojoj se csv fajlovi nalaze
	private static final Path TERMINI_PUTANJA = Paths.get(DATA_FOLDER, "termini.csv");
	private static final Path ZDRAVSTVENI_KARTONI_PUTANJA = Paths.get(DATA_FOLDER, "zdravstveniKartoni.csv");
	private static final Path ZDRAVSTVENI_KARTONI_TERMINI_PUTANJA = Paths.get(DATA_FOLDER,
			"zdravstveniKartoniTermini.csv");

	// private static final List<Korisnik> korisniciLista = new ArrayList<>();
	private static final Map<Integer, Korisnik> korisnici = new HashMap<>(); // Kreiranje HashMapa za entitete
	private static final Map<Integer, Termin> termini = new HashMap<>();
	private static final Map<Integer, ZdravstveniKarton> zdravstveniKartoni = new HashMap<>();
	private static ArrayList<String> zdravstveniKartoniTermini = new ArrayList<String>();

	//	public static Uloga trenutnoUlogovanUloga = null;
	//	public static String trenutnoUlogovanIme = null;
	//	public static String trenutnoUlogovanPrezime = null;

	private static Korisnik trenutnoUlogovanKorisnik = null; // Ovde se cuva vrednost trenutno ulogovanog korisnika, koristi se za prikazivanje podacima o istom (npr. poruka dobrodoslice)

	public static void ucitaj() {
		// bitan je redosled metoda
		try {
			ucitajKorisnike();
			ucitajTermine();
			ucitajZdravstveneKartone();
			ucitajZdravstveneKartoneTermine();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	private static void ucitajKorisnike() throws IOException {
		for (String linija : Files.readAllLines(KORISNICI_PUTANJA)) {
			String info[] = linija.split(","); // Kreira liniju, splituje je i iz dobijenog niza parsira podatke o korisnicima

			int id = Integer.parseInt(info[0]);
			String kIme = info[1];
			String lozinka = info[2];
			String ime = info[3];
			String prezime = info[4];
			String JMBG = info[5];
			Pol pol = Pol.values()[Integer.parseInt(info[6])];
			String adresa = info[7];
			String brojTelefona = info[8];
			Uloga uloga = Uloga.values()[Integer.parseInt(info[9])];
			LocalDateTime datumRegistracije = LocalDateTime.parse(info[10]);

			if (uloga.compareTo(Uloga.ADMIN) == 0) { // Pravi instance korisnika u zavisnosti od njihovih uloga
				Admin admin = new Admin(id, kIme, lozinka, ime, prezime, JMBG, pol, adresa, brojTelefona, uloga,
						datumRegistracije);
				korisnici.put(id, admin);
				// korisniciLista.add(admin);
			} else if (uloga.compareTo(Uloga.PACIJENT) == 0) { // Ovde bi za potrebe svoje implementacije izmenio da se zKarton odmah pravi (mozda dodje do dupliranja zKartona)
				Pacijent pacijent = new Pacijent(id, kIme, lozinka, ime, prezime, JMBG, pol, adresa, brojTelefona,
						uloga, datumRegistracije, null);
				korisnici.put(id, pacijent);
			} else if (uloga.compareTo(Uloga.LEKAR) == 0) {
				Lekar lekar = new Lekar(id, kIme, lozinka, ime, prezime, JMBG, pol, adresa, brojTelefona, uloga,
						datumRegistracije);
				korisnici.put(id, lekar);
			}

		}
	}

	private static void ucitajTermine() throws IOException {
		for (String linija : Files.readAllLines(TERMINI_PUTANJA)) {
			String info[] = linija.split(","); // Kreira liniju, splituje je i iz dobijenog niza parsira podatke o terminima

			int id = Integer.parseInt(info[0]);
			LocalDateTime datum = LocalDateTime.parse(info[1]);
			int idLekar = Integer.parseInt(info[2]);
			Status status = Status.values()[Integer.parseInt(info[3])];
			String opis = info[4];

			Lekar lekar = (Lekar) korisnici.get(idLekar);
			Termin termin = new Termin(id, datum, lekar, status, opis);

			termini.put(id, termin);
		}
	}

	private static void ucitajZdravstveneKartone() throws IOException {
		for (String linija : Files.readAllLines(ZDRAVSTVENI_KARTONI_PUTANJA)) {
			String info[] = linija.split(","); // Kreira liniju, splituje je i iz dobijenog niza parsira podatke o Zdravstvenim kartonima

			int id = Integer.parseInt(info[0]);
			int idPacijenta = Integer.parseInt(info[1]);

			Pacijent pacijent = (Pacijent) korisnici.get(idPacijenta);
			ZdravstveniKarton zdravstveniKarton = new ZdravstveniKarton(id, pacijent);
			zdravstveniKartoni.put(id, zdravstveniKarton);
			/*
			 * for(Korisnik korisnik : korisniciLista) { if(korisnik.getId() == idPacijenta)
			 * { Pacijent pacijent = (Pacijent) korisnik; ZdravstveniKarton
			 * zdravstveniKarton = new ZdravstveniKarton(id, pacijent);
			 * zdravstveniKartoniLista.add(zdravstveniKarton) } }
			 */
		}
	}

	private static void ucitajZdravstveneKartoneTermine() throws IOException {
		for (String linija : Files.readAllLines(ZDRAVSTVENI_KARTONI_TERMINI_PUTANJA)) {
			String info[] = linija.split("\\|"); // Escape-ovanje uspravne crte

			int idZdravstvenogKartona = Integer.parseInt(info[0]); // U ovaj ZKarton
			int idTermina = Integer.parseInt(info[1]); // ide ovaj termin

			zdravstveniKartoni.get(idZdravstvenogKartona).idjeviTermina.add(idTermina); // Dodaj termine u ZKarton
			zdravstveniKartoniTermini.add(linija); // Doadaj kombinaciju u ArrayList, radi dalje obrade
		}
		System.out.println(zdravstveniKartoniTermini); // Za debagovanje
	}

	public static void sacuvaj() {
		try {
			sacuvajKorisnike();
			sacuvajZdravstveneKartone();
			sacuvajTermine();
			sacuvajZdravstveneKartoneTermine();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static void sacuvajKorisnike() throws IOException {
		List<String> linije = new ArrayList<>();
		for (Korisnik korisnik : korisnici.values()) { // Cupa vrednosti iz HashMape, i upisuje ih liniju po liniju u fajl
			// String linija = korisnik.getId() + "," + korisnik.getKorisnickoIme() ...
			String linija = String.join(",", String.valueOf(korisnik.getId()), korisnik.getKorisnickoIme(),
					korisnik.getLozinka(), korisnik.getIme(), korisnik.getPrezime(), korisnik.getJMBG(),
					String.valueOf(korisnik.getPol().ordinal()), korisnik.getAdresa(), korisnik.getBroj(),
					String.valueOf(korisnik.getUloga().ordinal()), korisnik.getDatumRegistracije().toString());
			//			DATE_TIME_FORMATTER.format(korisnik.getDatumRegistracije());
			linije.add(linija);
		}

		/*
		 * for(Korisnik korisnik : korisniciLista) { //String linija = korisnik.getId()
		 * + "," + korisnik.getKorisnickoIme() ... String linija = String.join(",",
		 * String.valueOf(korisnik.getId())); }
		 */
		Files.write(KORISNICI_PUTANJA, linije);
	}

	public static void sacuvajKorisnikaTest(Korisnik korisnik) { // Moja metoda koju sam testirao, dovodi do upisivanja 2 ili vise korisnika u isti red
		try {
			File file = new File("data\\korisnici.csv");

			BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
			writer.write(korisnik.toString());
			writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static void sacuvajZdravstveneKartone() throws IOException {
		List<String> linije = new ArrayList<>();
		for (ZdravstveniKarton zKarton : zdravstveniKartoni.values()) { // Cupa vrednosti iz HashMape, i upisuje ih liniju po liniju u fajl
			String linija = String.join(",", String.valueOf(zKarton.getId()),
					String.valueOf(zKarton.getPacijent().getId()));
			linije.add(linija);
		}
		Files.write(ZDRAVSTVENI_KARTONI_PUTANJA, linije);
	}

	private static void sacuvajTermine() throws IOException {
		List<String> linije = new ArrayList<>();
		for (Termin termin : termini.values()) {
			String linija = String.join(",", String.valueOf(termin.getId()), termin.getDatum().toString(),
					String.valueOf(termin.getLekar().getId()), String.valueOf(termin.getStatus().ordinal()),
					termin.getOpis());
			linije.add(linija);
		}
		Files.write(TERMINI_PUTANJA, linije);

	}

	private static void sacuvajZdravstveneKartoneTermine() throws IOException {
		// U fajl zdravstveniKartoniTermini.csv upisuje podatke iz ArrayListe "zdravstveniKartoniTermini"
		Files.write(ZDRAVSTVENI_KARTONI_TERMINI_PUTANJA, zdravstveniKartoniTermini);
	}

	public static Map<Integer, Korisnik> getKorisnici() {
		return korisnici;
	}

	public static Map<Integer, ZdravstveniKarton> getZdravstvenikartoni() {
		return zdravstveniKartoni;
	}

	public static Map<Integer, Termin> getTermini() {
		return termini;
	}

	public static Korisnik getTrenutnoUlogovanKorisnik() {
		return trenutnoUlogovanKorisnik;
	}

	public static void setTrenutnoUlogovanKorisnik(Korisnik trenutnoUlogovanKorisnik) {
		DomZdravlja.trenutnoUlogovanKorisnik = trenutnoUlogovanKorisnik;
	}

	public static ArrayList<String> getZdravstvenikartonitermini() {
		return zdravstveniKartoniTermini;
	}

	public static boolean ulogujSe(String kIme, String lozinka) { // Vraca true ako se korisnikovo Korisnicko ime i lozinka poklapaju, u suprotnom vraca false
		// boolean ulogovan = false;
		for (Korisnik korisnik : korisnici.values()) {
			if (korisnik.getKorisnickoIme().equals(kIme) && korisnik.getLozinka().equals(lozinka)) {
				// ulogovan = true;
				setTrenutnoUlogovanKorisnik(korisnik);
				System.out.println("Tip korisnika " + korisnik.getUloga());
				return true;
			}
		}
		return false;
		// return ulogovan;
	}

}
