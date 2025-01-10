package view;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.DomZdravlja;
import model.Korisnik;
import model.Pacijent;
import model.Status;
import model.Termin;
import model.Uloga;
import model.ZdravstveniKarton;
import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowFocusListener;

public class AdminPanel extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tabelaKorisnici;
	private JTable tabelaZKartoni;
	private JTable tabelaTermini;
	private JScrollPane scrollPaneKorisnici;
	private JScrollPane scrollPaneZKartoni;
	private JScrollPane scrollPaneTermini;
	private static Korisnik selektovanKorisnik; // Cuvamo entitet koji korisnik izabere u tabeli korisnici, pocetna vrednost null
	private static ZdravstveniKarton selektovanZKarton; // Cuvamo entitet koji korisnik izabere u tabeli Zdravstveni kartoni, pocetna vrednost null
	private static Termin selektovanTermin; // Cuvamo entitet izabran u tabeli termini, pocetna vrednost null

	/**
	 * Create the frame.
	 */
	public AdminPanel() {

		//		DomZdravlja.getKorisnici().clear();
		//		DomZdravlja.getTermini().clear();
		//		DomZdravlja.getZdravstvenikartoni().clear();
		//		DomZdravlja.getZdravstvenikartonitermini().clear();
		//		DomZdravlja.ucitaj();

		setTitle("Dom Zdravlja - Administratorski panel");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Prepustamo handling operacije windowlistener-u
		setResizable(false); // Onemogucava promenu velicine prozora
		addWindowListener((WindowListener) new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent we) { // Pitamo korisnika da li je siguran da zeli da zatvori aplikaciju
				String[] dugmad = { "Da", "Ne" }; // Objekat(niz) koji sadrzi dugmad za opcije, postavljamo ga u konstruktor
				int PromptResult = JOptionPane.showOptionDialog(null,
						"Da li ste sigurni da zelite da zatvorite aplikaciju?", "Izlazak", JOptionPane.DEFAULT_OPTION,
						JOptionPane.YES_NO_OPTION, null, dugmad, dugmad[1]);
				if (PromptResult == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
			}
		});

		setBounds(100, 100, 1279, 590);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		//		String[] col = new String[] { "id", "korisnickoIme", "lozinka", "Ime", "Prezime", "JMBG", "Pol", "Adresa",
		//				"Broj", "Uloga", "Datum registracije" };
		String[] testCol = new String[] { "ID", "Ime", "Prezime", "Uloga" }; // Redovi tabele korisnici
		Object[][] data = getData();

		DefaultTableModel defaultTableModel = new DefaultTableModel(data, testCol); // TableModel inicijalizuje podatke tabele

		tabelaKorisnici = new JTable(defaultTableModel); // TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora (Sad radi normalno?)
		tabelaKorisnici.setDefaultEditor(Object.class, null); // Onemogucava direktno editovanje tabele, za editovanje koristimo poseban prozor
		//		table.setModel(defaultTableModel);

		//		table.setBackground(new Color(0, 0, 0));
		scrollPaneKorisnici = new JScrollPane(tabelaKorisnici);

		scrollPaneKorisnici.setBounds(10, 40, 404, 386);

		tabelaKorisnici.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				selektovanKorisnik = DomZdravlja.getKorisnici().get(
						Integer.parseInt((String) tabelaKorisnici.getValueAt(tabelaKorisnici.getSelectedRow(), 0))); // Setuje selektovanog korisnika na onoga ciji je ID u koloni na koju je kliknuto
				System.out.println(selektovanKorisnik); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});
		tabelaKorisnici.addKeyListener(new KeyAdapter() { // Nije konzistentno
			@Override
			public void keyPressed(KeyEvent e) {
				selektovanKorisnik = DomZdravlja.getKorisnici().get(
						Integer.parseInt((String) tabelaKorisnici.getValueAt(tabelaKorisnici.getSelectedRow(), 0)));
				System.out.println(selektovanKorisnik); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});
		tabelaKorisnici.setAutoCreateRowSorter(true); // Omogucava sortiranje po svim poljima
		contentPane.add(scrollPaneKorisnici);

		// TABELA ZA ZDRAVSTVENE KARTONE

		String[] testColZkarton = new String[] { "ID", "Pacijent" }; // Redovi tabele Zdravstveni kartoni
		Object[][] dataZkarton = getDataZkarton();
		DefaultTableModel defaultTableModelZkarton = new DefaultTableModel(dataZkarton, testColZkarton); // TableModel inicijalizuje podatke tabele

		tabelaZKartoni = new JTable(defaultTableModelZkarton); // TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora (Sad radi normalno?)
		tabelaZKartoni.setDefaultEditor(Object.class, null); // Onemogucava direktno editovanje tabele, za editovanje koristimo poseban prozor
		//		table.setModel(defaultTableModel);

		//		table.setBackground(new Color(0, 0, 0));
		scrollPaneZKartoni = new JScrollPane(tabelaZKartoni);

		scrollPaneZKartoni.setBounds(424, 40, 337, 386);

		tabelaZKartoni.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				selektovanZKarton = DomZdravlja.getZdravstvenikartoni()
						.get(tabelaZKartoni.getValueAt(tabelaZKartoni.getSelectedRow(), 0)); // Setuje selektovanZKarton na zKarton sa onim ID-jem koji je u koloni na koju je kliknuto
				System.out.println(selektovanZKarton); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});

		tabelaZKartoni.setAutoCreateRowSorter(true); //Omogucava sortiranje po svim poljima
		contentPane.add(scrollPaneZKartoni);

		// TABELA ZA TERMINE

		String[] ColTermini = new String[] { "ID", "Lekar", "Datum", "Status" }; // Redovi tabele Termini
		Object[][] dataTermini = getDataTermini();
		DefaultTableModel defaultTableModelTermini = new DefaultTableModel(dataTermini, ColTermini); // TableModel inicijalizuje podatke tabele

		tabelaTermini = new JTable(defaultTableModelTermini); // TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora (Sad radi normalno?)
		tabelaTermini.setDefaultEditor(Object.class, null); // Onemogucava direktno editovanje tabele, za editovanje koristimo poseban prozor
		//		table.setModel(defaultTableModel);

		//		table.setBackground(new Color(0, 0, 0));
		scrollPaneTermini = new JScrollPane(tabelaTermini);

		scrollPaneTermini.setBounds(771, 40, 484, 386);

		tabelaTermini.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				selektovanTermin = DomZdravlja.getTermini()
						.get(tabelaTermini.getValueAt(tabelaTermini.getSelectedRow(), 0)); // Setuje selektovanTermin na Termin sa onim ID-jem koji je u koloni na koju je kliknuto
				System.out.println(selektovanTermin); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});

		tabelaTermini.setAutoCreateRowSorter(true); // Omogucava sortiranje po svim poljima
		contentPane.add(scrollPaneTermini);

		// AZURIRA TABELE NAKON BILO KOJE IZMENE
		addWindowFocusListener(new WindowFocusListener() {
			public void windowGainedFocus(WindowEvent e) {
				Object[][] newData = getData();
				defaultTableModel.setDataVector(newData, testCol); // Inicijalizuj nove podatke

				// Obavesti tabelu da su podaci izmenjeni
				defaultTableModel.fireTableDataChanged();

				Object[][] newDataZkarton = getDataZkarton();
				defaultTableModelZkarton.setDataVector(newDataZkarton, testColZkarton); // Inicijalizuj nove podatke
				defaultTableModel.fireTableDataChanged();

				Object[][] newDataTermini = getDataTermini();
				defaultTableModelTermini.setDataVector(newDataTermini, ColTermini); // Inicijalizuj nove podatke
				defaultTableModel.fireTableDataChanged();

			}

			public void windowLostFocus(WindowEvent e) {
			}
		});

		JLabel lblKorisnici = new JLabel("Korisnici");
		lblKorisnici.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblKorisnici.setHorizontalAlignment(SwingConstants.CENTER);
		lblKorisnici.setBounds(10, 11, 404, 23);
		contentPane.add(lblKorisnici);

		JButton btnIzmeniKorisnika = new JButton("Izmeni korisnika");
		btnIzmeniKorisnika.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanKorisnik == null) { // Sprecava korisnika da zaboravi da selektuje entitet
					JOptionPane.showMessageDialog(null, "Izaberite korisnika!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanKorisnik == DomZdravlja.getTrenutnoUlogovanKorisnik()) { // Sprecava korisnika da izmeni samog sebe
					JOptionPane.showMessageDialog(null, "Ne mozete izmeniti samog sebe!", "Greska",
							JOptionPane.ERROR_MESSAGE);
				} else {
					IzmenaKorisnika IzmenaKorisnika = new IzmenaKorisnika(); // Kreira klasu prozora

					IzmenaKorisnika.korImeField.setText(selektovanKorisnik.getKorisnickoIme()); // Setuje tekst u poljima za izmenu na trenutne podatke selektovanog korisnika
					IzmenaKorisnika.lozinkaField.setText(selektovanKorisnik.getLozinka());
					IzmenaKorisnika.imeField.setText(selektovanKorisnik.getIme());
					IzmenaKorisnika.prezimeField.setText(selektovanKorisnik.getPrezime());
					IzmenaKorisnika.jmbgField.setText(selektovanKorisnik.getJMBG());
					IzmenaKorisnika.adresaField.setText(selektovanKorisnik.getAdresa());
					IzmenaKorisnika.brojTelefonaField.setText(selektovanKorisnik.getBroj());

					IzmenaKorisnika.setVisible(true); // Prikazuje prozor
				}
			}
		});
		btnIzmeniKorisnika.setBounds(10, 480, 201, 34);
		contentPane.add(btnIzmeniKorisnika);

		JButton btnObrisiKorisnika = new JButton("Obrisi korisnika");
		btnObrisiKorisnika.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanKorisnik == null) { // Sprecava korisnika da zaboravi da selektuje entitet
					JOptionPane.showMessageDialog(null, "Izaberite korisnika!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanKorisnik == DomZdravlja.getTrenutnoUlogovanKorisnik()) { // Sprecava korisnika da obrise samog sebe
					JOptionPane.showMessageDialog(null, "Ne mozete obrisati samog sebe!", "Greska",
							JOptionPane.ERROR_MESSAGE);
				} else {
					String[] dugmad = { "Da", "Ne" };
					int PromptResult = JOptionPane.showOptionDialog(null,
							"Da li ste sigurni da zelite da obrisete ovog korisnika?", "Brisanje",
							JOptionPane.DEFAULT_OPTION, JOptionPane.YES_NO_OPTION, null, dugmad, dugmad[1]);
					if (PromptResult == JOptionPane.YES_OPTION) {
						if (selektovanKorisnik.getUloga().compareTo(Uloga.PACIJENT) == 0) { // Ako je korisnik bio pacijent, moramo da obrisemo i njegov Zdravstveni Karton
							for (Iterator<Entry<Integer, ZdravstveniKarton>> it = DomZdravlja.getZdravstvenikartoni() // Iteriranje kroz hashMapu, it = iterator kroz zdravstvene kartone
									.entrySet().iterator(); it.hasNext();) { // Uslov: it.hasNext provereava da li postoji naredni zKarton
								Entry<Integer, ZdravstveniKarton> entry = it.next(); // Dobavlja naredni zKarton
								ZdravstveniKarton zdravstveniKarton = entry.getValue(); // Postavlja zkarton na osnovu vrendosti iz entry-a

								// Ako je ID od pacijenta od zdravstvenog kartona jednak ID-ju selektovanog korisnika
								if (zdravstveniKarton.getPacijent().getId() == selektovanKorisnik.getId()) {
									for (int id : zdravstveniKarton.getIdjeviTermina()) { // Naredni kod oslobadja termine korisnika
										Termin termin = DomZdravlja.getTermini().get(id);
										if (termin.getDatum().isAfter(LocalDateTime.now()) // Ako datum termina nije prosao i isti je ZAKAZAN
												&& termin.getStatus() == Status.ZAKAZAN) {
											termin.setStatus(Status.SLOBODAN); // Oslobodi termin
										}
										// Naredni kod ommogucava pravilno cuvanje podataka u fajlove tako sto brise sve termine iz Liste ZdravstveniKartonitermini
										Iterator<String> iterator = DomZdravlja.getZdravstvenikartonitermini()
												.iterator(); // Inicijalizuje iterator
										while (iterator.hasNext()) {
											String listEntry = iterator.next();
											if (Integer.parseInt(listEntry // Ako je u Listi ID jednak IDju zdravstvenog kartona
													.split("\\|")[0]) == ((Pacijent) AdminPanel.getSelektovanKorisnik())
															.getZdravstveniKarton().getId()) {
												iterator.remove(); // Obrisi ga iz liste
											} // Da ovaj kod ne postoji, program ne bi radio nakon brisanja, zato sto bi se u zdravstveniKartoniTermini.csv i dalje cuvao ID obrisanog zKartona
										}

									}
									// Obrisi zKarton iz mape
									it.remove();
								}

							}
						}
						DomZdravlja.getKorisnici().remove(selektovanKorisnik.getId()); // Brisemo korisnika
						DomZdravlja.sacuvaj(); // Cuvamo promene
					}
				}
			}
		});
		btnObrisiKorisnika.setBounds(213, 480, 201, 34);
		contentPane.add(btnObrisiKorisnika);

		JButton btnDodajNovogKorisnika = new JButton("Dodaj novog korisnika");
		btnDodajNovogKorisnika.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DodavanjeKorisnika dodavanjeKorisnika = new DodavanjeKorisnika(); // Kreira instancu klase prozora
				dodavanjeKorisnika.setVisible(true); // Otvara prozor
			}
		});
		btnDodajNovogKorisnika.setBounds(213, 437, 201, 34);
		contentPane.add(btnDodajNovogKorisnika);

		JButton btnDetaljiKorisnika = new JButton("Detalji korisnika");
		btnDetaljiKorisnika.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanKorisnik == null) { // Sprecava korisnika da zaboravi da selektuje entitet
					JOptionPane.showMessageDialog(null, "Izaberite korisnika!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else {
					DetaljiKorisnika detaljiKorisnika = new DetaljiKorisnika(); // Instancira
					detaljiKorisnika.setVisible(true); // Prikazuje/Otvara
				}
			}
		});
		btnDetaljiKorisnika.setBounds(10, 437, 201, 34);
		contentPane.add(btnDetaljiKorisnika);

		JLabel lblZdravstveniKartoni = new JLabel("Zdravstveni kartoni");
		lblZdravstveniKartoni.setHorizontalAlignment(SwingConstants.CENTER);
		lblZdravstveniKartoni.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblZdravstveniKartoni.setBounds(424, 11, 337, 23);
		contentPane.add(lblZdravstveniKartoni);

		JButton btnObrisiZkarton = new JButton("Obrisi zdravstveni karton");
		btnObrisiZkarton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanZKarton == null) { // Sprecava korisnika da zaboravi da selektuje entitet
					JOptionPane.showMessageDialog(null, "Izaberite zdravstveni karton!", "Greska",
							JOptionPane.ERROR_MESSAGE);
				} else {
					String[] dugmad = { "Da", "Ne" };
					int PromptResult = JOptionPane.showOptionDialog(null, // Potvrdno pitanje za brisanje zkartona
							"Da li ste sigurni da zelite da obrisete ovaj zdravstveni karton?" + System.lineSeparator()
									+ "UPOZORENJE: Ova radnja ce obrisati i pacijenta koji je vlasnik ovog kartona!",
							"Brisanje", JOptionPane.DEFAULT_OPTION, JOptionPane.YES_NO_OPTION, null, dugmad, dugmad[1]);
					// "\r\n"
					if (PromptResult == JOptionPane.YES_OPTION) {
						for (int id : selektovanZKarton.idjeviTermina) { // Oslobadjamo termine
							Termin termin = DomZdravlja.getTermini().get(id);
							DomZdravlja.getZdravstvenikartonitermini()
									.remove(selektovanZKarton.getId() + "|" + termin.getId());
							if (termin.getDatum().isAfter(LocalDateTime.now())
									&& termin.getStatus() == Status.ZAKAZAN) {
								termin.setStatus(Status.SLOBODAN);
							}
						}
						DomZdravlja.getKorisnici().remove(selektovanZKarton.getPacijent().getId()); //obrisi pacijenta
						DomZdravlja.getZdravstvenikartoni().remove(selektovanZKarton.getId()); // Obrisi zKarton
						DomZdravlja.sacuvaj(); // Cuvamo promene
					}
				}
			}
		});
		btnObrisiZkarton.setBounds(481, 480, 219, 34);
		contentPane.add(btnObrisiZkarton);

		JLabel lblNewLabel = new JLabel("Ulogovani ste kao: " + DomZdravlja.getTrenutnoUlogovanKorisnik().getIme() + " "
				+ DomZdravlja.getTrenutnoUlogovanKorisnik().getPrezime() + " -  "
				+ DomZdravlja.getTrenutnoUlogovanKorisnik().getUloga());
		lblNewLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		lblNewLabel.setBounds(401, 526, 734, 16);
		//		lblNewLabel.setText();
		contentPane.add(lblNewLabel);

		JButton btnLogout = new JButton("Izlogujte se");
		btnLogout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] dugmad = { "Da", "Ne" };
				int PromptResult = JOptionPane.showOptionDialog(null,
						"Da li ste sigurni da zelite da se odjavite sa sistema?", "Odjava", JOptionPane.DEFAULT_OPTION,
						JOptionPane.YES_NO_OPTION, null, dugmad, dugmad[1]);
				if (PromptResult == JOptionPane.YES_OPTION) {
					dispose();
					Login login = new Login();
					login.setVisible(true);
				}
			}
		});
		btnLogout.setBounds(1145, 522, 110, 23);
		contentPane.add(btnLogout);

		JLabel lblTermini = new JLabel("Termini");
		lblTermini.setHorizontalAlignment(SwingConstants.CENTER);
		lblTermini.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblTermini.setBounds(771, 11, 484, 23);
		contentPane.add(lblTermini);

		JButton btnPrikaziOpisTerapije = new JButton("Prikazi opis terapije");
		btnPrikaziOpisTerapije.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanTermin == null) { // Sprecava korisnika da zaboravi da selektuje entitet
					JOptionPane.showMessageDialog(null, "Izaberite Termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else {
					OpisTerapije opisTerapije = new OpisTerapije();
					opisTerapije.setVisible(true);
				}

			}
		});
		btnPrikaziOpisTerapije.setBounds(912, 437, 202, 34);
		contentPane.add(btnPrikaziOpisTerapije);

		JButton btnIzmeniTermin = new JButton("Izmeni termin");
		btnIzmeniTermin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanTermin == null) { // Sprecava korisnika da zaboravi da selektuje entitet
					JOptionPane.showMessageDialog(null, "Izaberite Termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanTermin.getDatum().isBefore(LocalDateTime.now())) { // Sprecava korisnika da menja termin koji je vec prosao
					JOptionPane.showMessageDialog(null, "Moguce je menjati samo termin ciji datum nije prosao!",
							"Greska", JOptionPane.ERROR_MESSAGE);
				} else {
					IzmenaTermina izmenaTermina = new IzmenaTermina();
					izmenaTermina.setVisible(true);
				}

			}
		});
		btnIzmeniTermin.setBounds(771, 437, 131, 34);
		contentPane.add(btnIzmeniTermin);

		JButton btnObrisiTermin = new JButton("Obrisi termin");
		btnObrisiTermin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// TODO Logika za brisanje termina
				if (selektovanTermin == null) { // Sprecava korisnika da zaboravi da selektuje entitet
					JOptionPane.showMessageDialog(null, "Izaberite termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else {
					String[] dugmad = { "Da", "Ne" };
					int PromptResult = JOptionPane.showOptionDialog(null,
							"Da li ste sigurni da zelite da obrisete ovaj termin?", "Brisanje",
							JOptionPane.DEFAULT_OPTION, JOptionPane.YES_NO_OPTION, null, dugmad, dugmad[1]);
					if (PromptResult == JOptionPane.YES_OPTION) {
						DomZdravlja.getTermini().remove(selektovanTermin.getId()); // Obrisi termin
						System.out.println(DomZdravlja.getZdravstvenikartonitermini() // Obrisi termin iz liste ZdravstveniKartonitermini
								.remove(dobaviIDZKartona() + "|" + getSelektovanTermin().getId()));
						DomZdravlja.sacuvaj(); // Cuvamo promene
					}
				}
			}
		});
		btnObrisiTermin.setBounds(1124, 437, 131, 34);
		contentPane.add(btnObrisiTermin);

		JButton btnPrikaziListuTermina = new JButton("Prikazi listu termina");
		btnPrikaziListuTermina.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanZKarton == null) { // Sprecava korisnika da zaboravi da selektuje entitet
					JOptionPane.showMessageDialog(null, "Izaberite zdravstveni karton!", "Greska",
							JOptionPane.ERROR_MESSAGE);
				} else {
					ListaTermina listaTermina = new ListaTermina();
					listaTermina.setVisible(true);
				}

			}
		});
		btnPrikaziListuTermina.setBounds(481, 437, 219, 34);
		contentPane.add(btnPrikaziListuTermina);

		//		JButton btnOsvezi = new JButton("Osvezi");
		//		btnOsvezi.addActionListener(new ActionListener() {
		//			public void actionPerformed(ActionEvent e) {
		//				Object[][] newData = getData();
		//		        defaultTableModel.setDataVector(newData, testCol);
		//
		//		        // Notify the table that the data has changed
		//		        defaultTableModel.fireTableDataChanged();
		//			}
		//		});
		//		btnOsvezi.setBounds(374, 443, 89, 23);
		//		contentPane.add(btnOsvezi);

	}

	private static Object[][] getData() {
		Object[][] data = new Object[DomZdravlja.getKorisnici().size()][4]; // Kreira se niz objekata sa brojem kolona jednakim broju korisnika, a brojem redova 3
		int i = 0; // Brojac
		for (Map.Entry<Integer, Korisnik> entry : DomZdravlja.getKorisnici().entrySet()) { // Iterira kroz Hashmapu korisnika
			Korisnik korisnik = entry.getValue(); // Postavlja korisnika na osnovu vrednosti iz entry-a
			data[i][0] = korisnik.toString().split(",")[0]; // Setuje podatke za svaki red u tabeli
			data[i][1] = korisnik.toString().split(",")[3];
			data[i][2] = korisnik.toString().split(",")[4];
			data[i][3] = korisnik.getUloga();
			i++; // Povecava brojac
		}
		return data; // Vraca podatke
	}

	private static Object[][] getDataZkarton() {
		Object[][] data = new Object[DomZdravlja.getZdravstvenikartoni().size()][2]; // Kreira se niz objekata sa brojem kolona jednakim broju zdravstvenih kartona, a brojem redova 2
		int i = 0; // Brojac
		for (Map.Entry<Integer, ZdravstveniKarton> entry : DomZdravlja.getZdravstvenikartoni().entrySet()) { // Iterira kroz Hashmapu zdravstvenih kartona
			ZdravstveniKarton zKarton = entry.getValue(); // Postavlja zKarton na osnovu vrednosti iz entry-a
			data[i][0] = zKarton.getId(); // Setuje podatke za svaki red u tabeli                //Moze i zKarton.toString().split(",")[0];
			data[i][1] = zKarton.getPacijent().getIme() + "  " + zKarton.getPacijent().getPrezime() + " (ID: "
					+ zKarton.getPacijent().getId() + ")"; // Setuje 2 red na osnovu Imena, Prezimena i ID-ja pacijenta
			i++; // Povecava brojac
		}
		return data; // Vraca podatke
	}

	private static Object[][] getDataTermini() {
		Object[][] data = new Object[DomZdravlja.getTermini().size()][4];
		int i = 0;
		for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {
			Termin termin = entry.getValue();
			data[i][0] = termin.getId();
			data[i][1] = termin.getLekar().getIme() + " " + termin.getLekar().getPrezime() + " (ID: "
					+ termin.getLekar().getId() + ")"; // Setuje 2 red na osnovu Imena, Prezimena i ID-ja lekara
			data[i][2] = termin.getDatum().toString();
			data[i][3] = termin.getStatus();
			i++;
		}

		return data;
	}

	private static int dobaviIDZKartona() { // Pomocna metoda potrebna za rad sa ArrayList zdravstveniKarotniTermini
		ArrayList<Pacijent> pacijenti = new ArrayList<Pacijent>();
		for (Korisnik korisnik : DomZdravlja.getKorisnici().values()) {
			if (korisnik.getUloga() == Uloga.PACIJENT) { // Pravimo listu pacijenata
				pacijenti.add((Pacijent) korisnik);
			}

			for (Pacijent pacijent : pacijenti) { // Iteriramo kroz listu pacijenata
				ZdravstveniKarton zKarton = pacijent.getZdravstveniKarton(); // Postavljamo zKarton na osnovu zKartona pacijenta
				if (zKarton != null) { // null check sprecava pucanje programa
					for (int idtermina : zKarton.getIdjeviTermina()) { // Iteriramo kroz ID-jeve termina u ZKarotnu
						if (idtermina == selektovanTermin.getId()) { // Ako je ID termina jednak ID-ju selektovanog termina
							return zKarton.getId(); // Vrati ID zKartona
						}
					}
				}
			}
		}
		return 0;
	}

	// Getter i i setteri
	public JTable getTable() {
		return tabelaKorisnici;
	}

	public void setTable(JTable table) {
		this.tabelaKorisnici = table;
	}

	public static Korisnik getSelektovanKorisnik() {
		return selektovanKorisnik;
	}

	public static void setSelektovanKorisnik(Korisnik selektovanKorisnik) {
		AdminPanel.selektovanKorisnik = selektovanKorisnik;
	}

	public static ZdravstveniKarton getSelektovanZKarton() {
		return selektovanZKarton;
	}

	public static void setSelektovanZKarton(ZdravstveniKarton selektovanZKarton) {
		AdminPanel.selektovanZKarton = selektovanZKarton;
	}

	public static Termin getSelektovanTermin() {
		return selektovanTermin;
	}

	public static void setSelektovanTermin(Termin selektovanTermin) {
		AdminPanel.selektovanTermin = selektovanTermin;
	}
}
