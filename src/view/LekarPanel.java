package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import model.DomZdravlja;
import model.Korisnik;
import model.Pacijent;
import model.Status;
import model.Termin;
import model.Uloga;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import com.toedter.calendar.JMonthChooser;
import com.toedter.calendar.JYearChooser;
import javax.swing.JSpinner;
import com.toedter.calendar.JDayChooser;
import javax.swing.SpinnerNumberModel;

public class LekarPanel extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tabelaTermini;
	private JScrollPane scrollPane;
	private static JComboBox<String> comboBox;
	private static JComboBox<String> comboBoxPacijenti;
	private static Termin selektovanTermin;
	private static JMonthChooser monthChooserOd;
	private static JDayChooser dayChooserOd;
	private static JYearChooser yearChooserOd;
	private static JSpinner spinnerSatiOd;
	private static JSpinner spinnerMinutiOd;
	private static JMonthChooser monthChooserDo;
	private static JDayChooser dayChooserDo;
	private static JYearChooser yearChooserDo;
	private static JSpinner spinnerSatiDo;
	private static JSpinner spinnerMinutiDo;
	public static ArrayList<Termin> listaTermina;
	private static char sortiranje = '0'; // 0 - bez sortiranja, 1 - uzlazno, 2 - silazno
	private static String statusZaPrikazivanje = "SVI STATUSI"; // Status za prikazivanje u tabeli
	private static int kalendarAktivan = 0; // 0 - kalendar nije aktivan, 1 - kalendar je aktivan, prikazuj samo termine iz tog perioda

	/**
	 * Create the frame.
	 */
	public LekarPanel() {

		//		DomZdravlja.getKorisnici().clear();
		//		DomZdravlja.getTermini().clear();
		//		DomZdravlja.getZdravstvenikartoni().clear();
		//		DomZdravlja.getZdravstvenikartonitermini().clear();
		//		DomZdravlja.ucitaj();
		//		ArrayList<Termin> listaTermina = getArray();
		listaTermina = getArray();
		LocalDateTime sada = LocalDateTime.now();

		List<String> pacijenti = new ArrayList<String>();
		for (Korisnik korisnik : DomZdravlja.getKorisnici().values()) {
			if (korisnik.getUloga().compareTo(Uloga.PACIJENT) == 0) {
				pacijenti.add(korisnik.getId() + " " + korisnik.getIme() + " " + korisnik.getPrezime());
			}
		}

		setTitle("Dom Zdravlja - Lekarski panel");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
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
		setBounds(100, 100, 934, 663);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);

		setContentPane(contentPane);

		String[] testCol = new String[] { "ID", "Datum", "Status" }; // Redovi tabele korisnici
		Object[][] data = getData();

		DefaultTableModel defaultTableModel = new DefaultTableModel(data, testCol); // TableModel inicijalizuje podatke tabele

		tabelaTermini = new JTable(defaultTableModel); // TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora (Sad radi normalno?)
		tabelaTermini.setDefaultEditor(Object.class, null); // Onemogucava direktno editovanje tabele, za editovanje koristimo poseban prozor
		//		table.setModel(defaultTableModel);

		//		table.setBackground(new Color(0, 0, 0));
		tabelaTermini.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				selektovanTermin = DomZdravlja.getTermini()
						.get(tabelaTermini.getValueAt(tabelaTermini.getSelectedRow(), 0)); // Setuje selektovanog korisnika na onoga ciji je ID u koloni na koju je kliknuto
				System.out.println(selektovanTermin); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});

		addWindowFocusListener(new WindowFocusListener() {
			public void windowGainedFocus(WindowEvent e) {

				Object[][] newData = getData();
				defaultTableModel.setDataVector(newData, testCol); // Inicijalizuj nove podatke

				// Obavesti tabelu da su podaci izmenjeni
				defaultTableModel.fireTableDataChanged();

			}

			public void windowLostFocus(WindowEvent e) {
			}
		});

		scrollPane = new JScrollPane(tabelaTermini);

		scrollPane.setBounds(10, 50, 456, 427);

		contentPane.add(scrollPane);
		JLabel lblNewLabel = new JLabel("Ulogovani ste kao: " + DomZdravlja.getTrenutnoUlogovanKorisnik().getIme() + " "
				+ DomZdravlja.getTrenutnoUlogovanKorisnik().getPrezime() + " -  "
				+ DomZdravlja.getTrenutnoUlogovanKorisnik().getUloga());
		lblNewLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		lblNewLabel.setBounds(476, 596, 308, 19);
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

		btnLogout.setBounds(794, 592, 110, 23);
		contentPane.add(btnLogout);

		JLabel lblNewLabel1 = new JLabel("Vasi termini");
		lblNewLabel1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel1.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel1.setBounds(10, 11, 452, 28);
		contentPane.add(lblNewLabel1);

		JButton btnNapraviTermin = new JButton("Napravi termin");
		btnNapraviTermin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DodavanjeTerminaLekar dodavanjeTerminaLekar = new DodavanjeTerminaLekar();
				dodavanjeTerminaLekar.setVisible(true);
			}
		});
		btnNapraviTermin.setBounds(10, 574, 456, 41);
		contentPane.add(btnNapraviTermin);

		JButton btnZakazi = new JButton("Zakazi za pacijenta:");
		btnZakazi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanTermin == null) { // Sprerava korisnika da zakaze termin ako nije selektovan nijedan pacijent
					JOptionPane.showMessageDialog(null, "Izaberite termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanTermin.getStatus() == Status.SLOBODAN // Sprerava korisnika da zakaze termin ako je selektovan termin zakazan ili otkazan
						&& selektovanTermin.getDatum().isAfter(LocalDateTime.now())) {
					DomZdravlja.getZdravstvenikartonitermini() // Dodaje termin u listu termina pacijenta
							.add(((Pacijent) DomZdravlja.getKorisnici().get(
									Integer.parseInt(comboBoxPacijenti.getSelectedItem().toString().split(" ")[0])))
									.getZdravstveniKarton().getId() + "|" + selektovanTermin.getId());
					selektovanTermin.setStatus(Status.ZAKAZAN); // Menja status termina u zakazan
					DomZdravlja.sacuvaj(); // Cuva izmene
					Object[][] newData = getData(); // Azuriranje tabele
					defaultTableModel.setDataVector(newData, testCol);
					defaultTableModel.fireTableDataChanged();
				} else { // Ako je datum termina prosao, ponovo iskace poruka o gresci
					JOptionPane.showMessageDialog(null,
							"Moguce je zakazati samo slobodan termin ciji datum nije prosao!", "Greska",
							JOptionPane.ERROR_MESSAGE);

				}
			}
		});
		btnZakazi.setBounds(10, 488, 225, 41);
		contentPane.add(btnZakazi);

		JButton btnOtkazi = new JButton("Otkazi");
		btnOtkazi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanTermin == null) { // Sprerava korisnika da otkaze termin ako nije selektovan nijedan
					JOptionPane.showMessageDialog(null, "Izaberite termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanTermin.getStatus() == Status.ZAKAZAN // Sprerava korisnika da otkaze termin ako je selektovan termin otkazan ili slobodan
						&& selektovanTermin.getDatum().isAfter(LocalDateTime.now())) {
					selektovanTermin.setStatus(Status.OTKAZAN); // Menja status termina u otkazan
					DomZdravlja.sacuvaj(); // Cuva izmene
					Object[][] newData = getData(); // Azuriranje tabele
					defaultTableModel.setDataVector(newData, testCol);
					defaultTableModel.fireTableDataChanged();
				} else {
					JOptionPane.showMessageDialog(null, // Ako je datum termina prosao, ponovo iskace poruka o gresci
							"Moguce je otkazati samo zakazan termin ciji datum nije prosao!", "Greska",
							JOptionPane.ERROR_MESSAGE);

				}
			}
		});
		btnOtkazi.setBounds(245, 488, 221, 41);
		contentPane.add(btnOtkazi);

		JButton btnIzmeniTermin = new JButton("Izmeni Termin");
		btnIzmeniTermin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanTermin == null) { // Sprerava korisnika da izmeni termin ako nije selektovan nijedan
					JOptionPane.showMessageDialog(null, "Izaberite termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanTermin.getDatum().isBefore(LocalDateTime.now())) { // Sprerava korisnika da izmeni termin ako je datum termina prosao
					JOptionPane.showMessageDialog(null, "Moguce je izmeniti samo termin ciji datum nije prosao!",
							"Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanTermin.getStatus() != Status.SLOBODAN) { // Sprerava korisnika da izmeni termin ako je termin zakazan ili otkazan
					JOptionPane.showMessageDialog(null, "Moguce je izmeniti samo slobodan termin!", "Greska",
							JOptionPane.ERROR_MESSAGE);
				} else {
					IzmenaTerminaLekar izmenaTerminaLekar = new IzmenaTerminaLekar();
					izmenaTerminaLekar.setVisible(true);
				}
			}
		});
		btnIzmeniTermin.setBounds(245, 531, 221, 41);
		contentPane.add(btnIzmeniTermin);

		JButton btnNewButton = new JButton("Sortiraj uzlazno");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sortiranje = '1'; // Postavljanje sortiranja na uzlazno
				Object[][] newData = getData();
				defaultTableModel.setDataVector(newData, testCol); // Inicijalizuj nove podatke

				// Obavesti tabelu da su podaci izmenjeni
				defaultTableModel.fireTableDataChanged();

				//				JOptionPane.showMessageDialog(null, "Termini su sortirani po uzlaznom poretku", "Sortiranje",
				//						JOptionPane.INFORMATION_MESSAGE);

			}
		});
		btnNewButton.setBounds(476, 97, 198, 23);
		contentPane.add(btnNewButton);

		JButton btnSortirajSilazno = new JButton("Sortiraj silazno");
		btnSortirajSilazno.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sortiranje = '2'; // Postavljanje sortiranja na silazno
				Object[][] newData = getData();
				defaultTableModel.setDataVector(newData, testCol); // Inicijalizuj nove podatke

				// Obavesti tabelu da su podaci izmenjeni
				defaultTableModel.fireTableDataChanged();
			}
		});
		btnSortirajSilazno.setBounds(476, 131, 198, 23);
		contentPane.add(btnSortirajSilazno);

		JLabel lblNewLabel_1 = new JLabel("Sortiranje po datumu:");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(476, 75, 198, 14);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_1_1 = new JLabel("Filtriranje po statusu:");
		lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1.setBounds(476, 165, 198, 14);
		contentPane.add(lblNewLabel_1_1);

		comboBox = new JComboBox<String>();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				statusZaPrikazivanje = comboBox.getSelectedItem().toString(); // Postavljanje statusa za prikazivanje na izabrani status
				Object[][] newData = getData(); // Azuriranje tabele
				defaultTableModel.setDataVector(newData, testCol);
				defaultTableModel.fireTableDataChanged();
			}
		});
		comboBox.setModel(
				new DefaultComboBoxModel<String>(new String[] { "SLOBODAN", "ZAKAZAN", "OTKAZAN", "SVI STATUSI" }));
		comboBox.setSelectedIndex(3);
		comboBox.setBounds(476, 190, 198, 22);
		contentPane.add(comboBox);

		JLabel lblNewLabel_1_2 = new JLabel("Izvestaji:");
		lblNewLabel_1_2.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_2.setBounds(476, 51, 198, 23);
		contentPane.add(lblNewLabel_1_2);

		JLabel lblNewLabel_1_1_1 = new JLabel("Od:");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1_1.setBounds(476, 223, 198, 29);
		contentPane.add(lblNewLabel_1_1_1);

		monthChooserOd = new JMonthChooser();
		monthChooserOd.setBounds(476, 263, 113, 20);
		monthChooserOd.setLocale(new Locale("sr", "RS")); // Postavljanje lokalizacije
		contentPane.add(monthChooserOd);

		yearChooserOd = new JYearChooser();
		yearChooserOd.setBounds(599, 263, 75, 20);
		yearChooserOd.setLocale(new Locale("sr", "RS")); // Postavljanje lokalizacije
		contentPane.add(yearChooserOd);

		JLabel lblNewLabel_2 = new JLabel("Sati:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_2.setBounds(476, 460, 30, 14);
		contentPane.add(lblNewLabel_2);

		spinnerSatiOd = new JSpinner();
		spinnerSatiOd.setModel(new SpinnerNumberModel(0, 0, 23, 1));
		spinnerSatiOd.setBounds(516, 457, 59, 20);
		spinnerSatiOd.setValue(sada.getHour());
		contentPane.add(spinnerSatiOd);

		JLabel lblNewLabel_2_1 = new JLabel("Minuta:");
		lblNewLabel_2_1.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblNewLabel_2_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_2_1.setBounds(575, 460, 45, 14);
		contentPane.add(lblNewLabel_2_1);

		spinnerMinutiOd = new JSpinner();
		spinnerMinutiOd.setModel(new SpinnerNumberModel(0, 0, 59, 1));
		spinnerMinutiOd.setBounds(615, 457, 59, 20);
		spinnerMinutiOd.setValue(sada.getMinute());
		contentPane.add(spinnerMinutiOd);

		JLabel lblNewLabel_1_1_1_1 = new JLabel("Do:");
		lblNewLabel_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1_1_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1_1_1.setBounds(706, 223, 198, 29);
		contentPane.add(lblNewLabel_1_1_1_1);

		monthChooserDo = new JMonthChooser();
		monthChooserDo.setBounds(706, 263, 113, 20);
		monthChooserDo.setLocale(new Locale("sr", "RS")); // Postavljanje lokalizacije
		contentPane.add(monthChooserDo);

		JLabel lblNewLabel_2_2 = new JLabel("Sati:");
		lblNewLabel_2_2.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblNewLabel_2_2.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_2_2.setBounds(706, 460, 30, 14);
		contentPane.add(lblNewLabel_2_2);

		spinnerSatiDo = new JSpinner();
		spinnerSatiDo.setModel(new SpinnerNumberModel(0, 0, 23, 1));
		spinnerSatiDo.setBounds(746, 457, 59, 20);
		spinnerSatiDo.setValue(sada.getHour());
		contentPane.add(spinnerSatiDo);

		JLabel lblNewLabel_2_1_1 = new JLabel("Minuta:");
		lblNewLabel_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblNewLabel_2_1_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_2_1_1.setBounds(805, 460, 45, 14);
		contentPane.add(lblNewLabel_2_1_1);

		spinnerMinutiDo = new JSpinner();
		spinnerMinutiDo.setModel(new SpinnerNumberModel(0, 0, 59, 1));
		spinnerMinutiDo.setBounds(845, 457, 59, 20);
		spinnerMinutiDo.setValue(sada.getMinute());
		contentPane.add(spinnerMinutiDo);

		JButton btnPrikaziIzvestajeU = new JButton("Prikazi izvestaj o terminima u datom periodu");
		btnPrikaziIzvestajeU.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				kalendarAktivan = 1; // Postavljanje kalendarAktivan na 1
				Object[][] newData = getData(); // Azuriranje tabele
				defaultTableModel.setDataVector(newData, testCol);
				defaultTableModel.fireTableDataChanged();
			}
		});
		btnPrikaziIzvestajeU.setBounds(540, 488, 324, 41);
		contentPane.add(btnPrikaziIzvestajeU);

		JButton btnResetujIzborPerioda = new JButton("Resetuj izbor perioda");
		btnResetujIzborPerioda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				kalendarAktivan = 0; // Postavljanje kalendarAktivan na 0
				Object[][] newData = getData(); // Azuriranje tabele
				defaultTableModel.setDataVector(newData, testCol);
				defaultTableModel.fireTableDataChanged();
				monthChooserOd.setMonth(sada.getMonthValue() - 1); // Resetovanje vrendosti selektora na sadasnje vrednosti
				dayChooserOd.setDay(sada.getDayOfMonth());
				yearChooserOd.setYear(sada.getYear());
				spinnerSatiOd.setValue(sada.getHour());
				spinnerMinutiOd.setValue(sada.getMinute());
				monthChooserDo.setMonth(sada.getMonthValue() - 1);
				dayChooserDo.setDay(sada.getDayOfMonth());
				yearChooserDo.setYear(sada.getYear());
				spinnerSatiDo.setValue(sada.getHour());
				spinnerMinutiDo.setValue(sada.getMinute());
			}
		});
		btnResetujIzborPerioda.setBounds(540, 531, 324, 41);
		contentPane.add(btnResetujIzborPerioda);

		dayChooserOd = new JDayChooser();
		dayChooserOd.setBounds(476, 294, 198, 155);
		dayChooserOd.setLocale(new Locale("sr", "RS")); // Postavljanje lokalizacije 
		contentPane.add(dayChooserOd);

		dayChooserDo = new JDayChooser();
		dayChooserDo.setBounds(706, 294, 198, 155);
		dayChooserDo.setLocale(new Locale("sr", "RS")); // Postavljanje lokalizacije
		contentPane.add(dayChooserDo);

		yearChooserDo = new JYearChooser();
		yearChooserDo.setBounds(829, 263, 75, 20);
		yearChooserDo.setLocale(new Locale("sr", "RS")); // Postavljanje lokalizacije
		contentPane.add(yearChooserDo);

		JLabel lblNewLabel_1_2_1 = new JLabel("Trenutni datum:");
		lblNewLabel_1_2_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_2_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1_2_1.setBounds(706, 50, 198, 39);
		contentPane.add(lblNewLabel_1_2_1);

		JLabel lblNewLabel_1_2_1_1 = new JLabel("Vreme logovanja:");
		lblNewLabel_1_2_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1_2_1_1.setBounds(706, 135, 198, 44);
		contentPane.add(lblNewLabel_1_2_1_1);

		JLabel lblNewLabel_1_2_1_2 = new JLabel(LocalDateTime.now().toString().substring(0, 10));
		lblNewLabel_1_2_1_2.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_1_2_1_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_2_1_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1_2_1_2.setBounds(706, 97, 198, 23);
		contentPane.add(lblNewLabel_1_2_1_2);

		JLabel lblNewLabel_1_2_1_2_1 = new JLabel(LocalDateTime.now().toString().substring(11, 16));
		lblNewLabel_1_2_1_2_1.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_1_2_1_2_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_2_1_2_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1_2_1_2_1.setBounds(706, 190, 198, 23);
		contentPane.add(lblNewLabel_1_2_1_2_1);

		comboBoxPacijenti = new JComboBox<String>(new DefaultComboBoxModel<>(pacijenti.toArray(new String[0])));
		comboBoxPacijenti.setBounds(10, 531, 225, 41);
		contentPane.add(comboBoxPacijenti);

	}

	private static int getSizee() { // Metoda koja vraca broj termina lekara, radi ispis u tabelu
		int size = 0;
		for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {
			Termin termin = entry.getValue();
			if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()) {
				size++;
			}
		}

		return size;
	}

	private static Object[][] getData() { // Metoda koja vraca podatke za tabelu
		if (sortiranje == '1') { // Ako je sortiranje postavljeno na uzlazno
			return getDataSortedAscending(); // Poziva metodu za sortiranje uzlazno
		} else if (sortiranje == '2') { // Ako je sortiranje postavljeno na silazno
			return getDataSortedDescending(); // Poziva metodu za sortiranje silazno
		} else { // Ako sortiranje nije postavljeno, idemo dalje
			if (kalendarAktivan == 1) { // Ako je kalendarAktivan postavljen na 1
				Object[][] data = new Object[getSizee()][3];
				int i = 0; // Brojac
				if (statusZaPrikazivanje.equals("SVI STATUSI") != true) {
					for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {

						Termin termin = entry.getValue();
						if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()
								&& termin.getStatus().toString().equals(comboBox.getSelectedItem().toString())) {
							if (termin.getDatum().isAfter(napraviDatumOd()) // Prikazuj samo temine u datom vremenskom okviru i statusu
									&& termin.getDatum().isBefore(napraviDatumDo())) {
								data[i][0] = termin.getId();
								data[i][1] = termin.getDatum();
								data[i][2] = termin.getStatus();
								i++;
							}
						}

					}
				} else if ((statusZaPrikazivanje.equals("SVI STATUSI") == true)) { // Bez filtriranja po statusu
					for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {

						Termin termin = entry.getValue();
						if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()) {
							if (termin.getDatum().isAfter(napraviDatumOd())
									&& termin.getDatum().isBefore(napraviDatumDo())) {
								data[i][0] = termin.getId();
								data[i][1] = termin.getDatum();
								data[i][2] = termin.getStatus();
								i++;
							}
						}

					}
				}

				return data;
			} else if (kalendarAktivan == 0) { // Ako kalendarAktivan nije postavljen na 1
				Object[][] data = new Object[getSizee()][3];
				int i = 0; // Brojac
				if (statusZaPrikazivanje.equals("SVI STATUSI") != true) { // Filtriranje po statusu
					for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {

						Termin termin = entry.getValue();
						if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()
								&& termin.getStatus().toString().equals(comboBox.getSelectedItem().toString())) {
							data[i][0] = termin.getId();
							data[i][1] = termin.getDatum();
							data[i][2] = termin.getStatus();
							i++; // Povecava brojac
						}

					}
				} else if (statusZaPrikazivanje.equals("SVI STATUSI") == true) {
					for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {

						Termin termin = entry.getValue();
						if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()) { // Bez filtriranja, osim po ulogovanom lekaru
							data[i][0] = termin.getId();
							data[i][1] = termin.getDatum();
							data[i][2] = termin.getStatus();
							i++; // Povecava brojac
						}

					}
				}

				return data;
			}
		}
		return null; // Program nikad nece doci do ove tacke, ali mora da postoji return

	}

	private static Object[][] getDataSortedAscending() { // Ista prica kao u GetData, samo sa sortiranjem
		Collections.sort(listaTermina, new Comparator<Termin>() { // Sortira uzlazno
			@Override
			public int compare(Termin t1, Termin t2) {
				return t1.getDatum().compareTo(t2.getDatum());
			}
		});
		if (kalendarAktivan == 1) {
			Object[][] data = new Object[getSizee()][3];
			int i = 0; // Brojac
			if (statusZaPrikazivanje.equals("SVI STATUSI") != true) {
				for (Termin termin : listaTermina) { // Ovaj put iterira kroz listu termina, sortiranu uzlazno
					if (termin.getStatus().toString().equals(comboBox.getSelectedItem().toString())) {
						if (termin.getDatum().isAfter(napraviDatumOd())
								&& termin.getDatum().isBefore(napraviDatumDo())) {
							data[i][0] = termin.getId();
							data[i][1] = termin.getDatum();
							data[i][2] = termin.getStatus();
							i++;
						}
					}

				}
			} else if (statusZaPrikazivanje.equals("SVI STATUSI") == true) {
				for (Termin termin : listaTermina) {
					if (termin.getDatum().isAfter(napraviDatumOd()) && termin.getDatum().isBefore(napraviDatumDo())) {
						data[i][0] = termin.getId();
						data[i][1] = termin.getDatum();
						data[i][2] = termin.getStatus();
						i++;
					}

				}
			}
			return data;
		} else {
			Object[][] data = new Object[getSizee()][3];
			int i = 0; // Brojac
			if (statusZaPrikazivanje.equals("SVI STATUSI") != true) {
				for (Termin termin : listaTermina) {
					if (termin.getStatus().toString().equals(comboBox.getSelectedItem().toString())) {

						data[i][0] = termin.getId();
						data[i][1] = termin.getDatum();
						data[i][2] = termin.getStatus();
						i++;

					}

				}
			} else if (statusZaPrikazivanje.equals("SVI STATUSI") == true) {
				for (Termin termin : listaTermina) {

					data[i][0] = termin.getId();
					data[i][1] = termin.getDatum();
					data[i][2] = termin.getStatus();
					i++;

				}
			}
			return data;
		}

	}

	private static Object[][] getDataSortedDescending() { // Ista prica kao u GetData, samo sa sortiranjem
		Collections.sort(listaTermina, new Comparator<Termin>() { // Sortira silazno
			@Override
			public int compare(Termin t1, Termin t2) {
				return t2.getDatum().compareTo(t1.getDatum());
			}
		});
		if (kalendarAktivan == 1) {
			Object[][] data = new Object[getSizee()][3];
			int i = 0;
			if (statusZaPrikazivanje.equals("SVI STATUSI") != true) {
				for (Termin termin : listaTermina) { // Ovaj put iterira kroz listu termina, sortiranu silazno
					if (termin.getStatus().toString().equals(comboBox.getSelectedItem().toString())) {
						if (termin.getDatum().isAfter(napraviDatumOd())
								&& termin.getDatum().isBefore(napraviDatumDo())) {
							data[i][0] = termin.getId();
							data[i][1] = termin.getDatum();
							data[i][2] = termin.getStatus();
							i++;
						}

					}

				}
			} else if (statusZaPrikazivanje.equals("SVI STATUSI") == true) {
				for (Termin termin : listaTermina) {
					if (termin.getDatum().isAfter(napraviDatumOd()) && termin.getDatum().isBefore(napraviDatumDo())) {
						data[i][0] = termin.getId();
						data[i][1] = termin.getDatum();
						data[i][2] = termin.getStatus();
						i++;
					}

				}
			}

			return data; // Vraca podatke
		} else {
			Object[][] data = new Object[getSizee()][3];
			int i = 0;
			if (statusZaPrikazivanje.equals("SVI STATUSI") != true) {
				for (Termin termin : listaTermina) {
					if (termin.getStatus().toString().equals(comboBox.getSelectedItem().toString())) {
						data[i][0] = termin.getId();
						data[i][1] = termin.getDatum();
						data[i][2] = termin.getStatus();
						i++;
					}

				}
			} else if (statusZaPrikazivanje.equals("SVI STATUSI") == true) {
				for (Termin termin : listaTermina) {
					data[i][0] = termin.getId();
					data[i][1] = termin.getDatum();
					data[i][2] = termin.getStatus();
					i++;

				}
			}

			return data;
		}
	}

	private static ArrayList<Termin> getArray() {
		ArrayList<Termin> listaTermina = new ArrayList<Termin>();
		for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {
			Termin termin = entry.getValue();
			if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()) {
				listaTermina.add(termin);
			}
		}
		return listaTermina;
	}

	private static LocalDateTime napraviDatumOd() {
		int godina = yearChooserOd.getYear();
		String mesec = "" + Integer.parseInt(String.valueOf(monthChooserOd.getMonth() + 1));
		String dan = "" + dayChooserOd.getDay();
		String sat = "" + spinnerSatiOd.getValue();
		String minut = "" + spinnerMinutiOd.getValue();
		if (monthChooserOd.getMonth() + 1 < 10) {
			mesec = "0" + mesec;
		}
		if (dayChooserOd.getDay() < 10) {
			dan = "0" + dan;
		}
		if (Integer.parseInt(spinnerSatiOd.getValue().toString()) < 10) {
			sat = "0" + sat;
		}
		if (Integer.parseInt(spinnerMinutiOd.getValue().toString()) < 10) {
			minut = "0" + minut;
		}
		String datum = godina + "-" + mesec + "-" + dan + "T" + sat + ":" + minut;
		return LocalDateTime.parse(datum);
	}

	private static LocalDateTime napraviDatumDo() {
		int godina = yearChooserDo.getYear();
		String mesec = "" + Integer.parseInt(String.valueOf(monthChooserDo.getMonth() + 1));
		String dan = "" + dayChooserDo.getDay();
		String sat = "" + spinnerSatiDo.getValue();
		String minut = "" + spinnerMinutiDo.getValue();
		if (monthChooserDo.getMonth() + 1 < 10) {
			mesec = "0" + mesec;
		}
		if (dayChooserDo.getDay() < 10) {
			dan = "0" + dan;
		}
		if (Integer.parseInt(spinnerSatiDo.getValue().toString()) < 10) {
			sat = "0" + sat;
		}
		if (Integer.parseInt(spinnerMinutiDo.getValue().toString()) < 10) {
			minut = "0" + minut;
		}
		String datum = godina + "-" + mesec + "-" + dan + "T" + sat + ":" + minut;
		return LocalDateTime.parse(datum);
	}

	public static Termin getSelektovanTermin() {
		return selektovanTermin;
	}

	public static void setSelektovanTermin(Termin selektovanTermin) {
		LekarPanel.selektovanTermin = selektovanTermin;
	}
}
