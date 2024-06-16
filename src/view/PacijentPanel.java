package view;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import model.DomZdravlja;
import model.Korisnik;
import model.Lekar;
import model.Pacijent;
import model.Status;
import model.Termin;
import model.Uloga;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.awt.Font;
import com.toedter.calendar.JDayChooser;
import com.toedter.calendar.JMonthChooser;
import com.toedter.calendar.JYearChooser;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeEvent;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

public class PacijentPanel extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tabelaSlobodniTermini;
	private JScrollPane scrollPaneSlobodniTermini;
	private static Termin selektovanSlobodanTermin = null;
	private JTable tabelaLicniTermini;
	private JScrollPane scrollPaneLicniTermini;
	private static Termin selektovanLicniTermin = null;
	private static JDayChooser dayChooser;
	private static JMonthChooser monthChooser;
	private static JYearChooser yearChooser;
	private static JDayChooser dayChooserLicni;
	private static JMonthChooser monthChooserLicni;
	private static JYearChooser yearChooserLicni;
	public static ArrayList<Termin> listaSlobodnihTermina;
	private DefaultTableModel defaultTableModelTermini;
	private DefaultTableModel defaultTableModelLicniTermini;
	private static JLabel lblNajviseZakazanihLekara;
	private JLabel lblSlobodniTermini;
	private JLabel lblNewLabel_2;
	private JButton btnNewButton_3;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_4_2;
	private JTextField textField;
	private JButton btnResetujFilterZa;

	/**
	 * Launch the application.
	 */

	/**
	 * Create the frame.
	 */
	public PacijentPanel() {

		listaSlobodnihTermina = getArray();

		List<String> lekari = new ArrayList<String>();
		for (Korisnik korisnik : DomZdravlja.getKorisnici().values()) {
			if (korisnik.getUloga().compareTo(Uloga.LEKAR) == 0) {
				lekari.add(korisnik.getIme() + " " + korisnik.getPrezime());
			}
		}

		setTitle("Dom Zdravlja");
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
		setBounds(100, 100, 1450, 569); // NE POVECAVAJ VISE SIRINU
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Ulogovani ste kao: " + DomZdravlja.getTrenutnoUlogovanKorisnik().getIme() + " "
				+ DomZdravlja.getTrenutnoUlogovanKorisnik().getPrezime() + " - "
				+ DomZdravlja.getTrenutnoUlogovanKorisnik().getUloga());
		lblNewLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		lblNewLabel.setBounds(775, 506, 520, 15);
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
		btnLogout.setBounds(1305, 502, 122, 23);
		contentPane.add(btnLogout);

		String[] ColTermini = new String[] { "ID", "Lekar", "Datum", "Opis terapije" }; // Redovi tabele Termini
		Object[][] dataTermini = getDataSlobodniTermini();
		defaultTableModelTermini = new DefaultTableModel(dataTermini, ColTermini); // TableModel inicijalizuje podatke tabele

		tabelaSlobodniTermini = new JTable(defaultTableModelTermini); // TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora (Sad radi normalno?)
		tabelaSlobodniTermini.setDefaultEditor(Object.class, null); // Onemogucava direktno editovanje tabele, za editovanje koristimo poseban prozor
		//		table.setModel(defaultTableModel);

		//		table.setBackground(new Color(0, 0, 0));
		scrollPaneSlobodniTermini = new JScrollPane(tabelaSlobodniTermini);

		scrollPaneSlobodniTermini.setBounds(775, 58, 460, 386);

		tabelaSlobodniTermini.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				selektovanSlobodanTermin = DomZdravlja.getTermini()
						.get(tabelaSlobodniTermini.getValueAt(tabelaSlobodniTermini.getSelectedRow(), 0)); // Setuje selektovanTermin na Termin sa onim ID-jem koji je u koloni na koju je kliknuto
				System.out.println(selektovanSlobodanTermin); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});
		contentPane.add(scrollPaneSlobodniTermini);

		String[] ColLicniTermini = new String[] { "ID", "Lekar", "Datum", "Opis terapije", "Status" }; // Redovi tabele Termini
		Object[][] dataLicniTermini = getDataLicniTermini();
		defaultTableModelLicniTermini = new DefaultTableModel(dataLicniTermini, ColLicniTermini); // TableModel inicijalizuje podatke tabele

		tabelaLicniTermini = new JTable(defaultTableModelLicniTermini); // TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora (Sad radi normalno?)
		tabelaLicniTermini.setDefaultEditor(Object.class, null); // Onemogucava direktno editovanje tabele, za editovanje koristimo poseban prozor
		//		table.setModel(defaultTableModel);

		//		table.setBackground(new Color(0, 0, 0));
		scrollPaneLicniTermini = new JScrollPane(tabelaLicniTermini);

		scrollPaneLicniTermini.setBounds(211, 58, 554, 386);

		tabelaLicniTermini.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				selektovanLicniTermin = DomZdravlja.getTermini()
						.get(tabelaLicniTermini.getValueAt(tabelaLicniTermini.getSelectedRow(), 0)); // Setuje selektovanTermin na Termin sa onim ID-jem koji je u koloni na koju je kliknuto
				System.out.println(selektovanLicniTermin); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});

		// Omogućavanje automatskog kreiranja RowSorter za tabelu
		tabelaLicniTermini.setAutoCreateRowSorter(true);

		//		// Create a TableRowSorter and set it to the table
		//		TableRowSorter<TableModel> sorter = new TableRowSorter<>(tabelaLicniTermini.getModel());
		//		tabelaLicniTermini.setRowSorter(sorter);
		//
		//		// Create a RowFilter and set it to the sorter
		//		String tekstZaFilter = "ZAKAZAN"; // replace with your filter text
		//		RowFilter<TableModel, Object> rf = RowFilter.regexFilter(tekstZaFilter, 4); // filter by columns 1, 2, 3, 4
		//		sorter.setRowFilter(rf);

		contentPane.add(scrollPaneLicniTermini);

		//		// Kreiranje TableRowSorter objekta
		//		TableRowSorter<TableModel> sorter = new TableRowSorter<>(tabelaLicniTermini.getModel());
		//
		//		// Postavljanje TableRowSorter objekta za tabelu
		//		tabelaLicniTermini.setRowSorter(sorter);
		//
		//		// Kreiranje više RowFilter objekata
		//		String textForFiltering1 = "ZAKAZAN"; // Tekst za filtriranje za prvi filter
		//		String textForFiltering2 = "OTKAZAN"; // Tekst za filtriranje za drugi filter
		//
		//		RowFilter<TableModel, Object> rf1 = RowFilter.regexFilter(textForFiltering1, 1, 2, 3, 4); // Filtriranje po kolonama 1, 2, 3, 4
		//		RowFilter<TableModel, Object> rf2 = RowFilter.regexFilter(textForFiltering2, 1, 2, 3, 4); // Filtriranje po kolonama 1, 2, 3, 4
		//
		//		// Kombinovanje filtera
		//		List<RowFilter<TableModel, Object>> filters = new ArrayList<RowFilter<TableModel, Object>>();
		//		filters.add(rf1);
		//		filters.add(rf2);
		//		RowFilter<TableModel, Object> compoundRowFilter = RowFilter.andFilter(filters); // Možete koristiti andFilter ili orFilter
		//
		//		// Primena filtera na sorter
		//		sorter.setRowFilter(compoundRowFilter);

		lblSlobodniTermini = new JLabel("Slobodni temini");
		lblSlobodniTermini.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblSlobodniTermini.setHorizontalAlignment(SwingConstants.CENTER);
		lblSlobodniTermini.setBounds(775, 11, 494, 36);
		contentPane.add(lblSlobodniTermini);

		dayChooser = new JDayChooser();
		dayChooser.setBounds(1245, 159, 182, 133);
		dayChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(dayChooser);

		monthChooser = new JMonthChooser();
		monthChooser.setBounds(1245, 128, 124, 20);
		monthChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(monthChooser);

		yearChooser = new JYearChooser();
		yearChooser.setBounds(1379, 128, 48, 20);
		yearChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(yearChooser);

		JLabel lblNewLabel_1 = new JLabel("Prikazi termine za dan:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(1245, 92, 182, 25);
		contentPane.add(lblNewLabel_1);

		JButton btnNewButton = new JButton("Prikazi");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Object[][] newData2 = getDataSlobodniTerminiZaDan();
				defaultTableModelTermini.setDataVector(newData2, ColTermini);
				defaultTableModelTermini.fireTableDataChanged();
			}
		});
		btnNewButton.setBounds(1245, 303, 182, 46);
		contentPane.add(btnNewButton);

		JButton btnNewButton_1 = new JButton("Zakazi termin");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanSlobodanTermin == null) {
					JOptionPane.showMessageDialog(null, "Izaberite termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanSlobodanTermin.getDatum().isAfter(LocalDateTime.now())) {
					DomZdravlja.getZdravstvenikartonitermini()
							.add((((Pacijent) DomZdravlja.getTrenutnoUlogovanKorisnik()).getZdravstveniKarton().getId()
									+ "|" + selektovanSlobodanTermin.getId()));
					selektovanSlobodanTermin.setStatus(Status.ZAKAZAN);
					((Pacijent) DomZdravlja.getTrenutnoUlogovanKorisnik()).getZdravstveniKarton().getIdjeviTermina()
							.add(selektovanSlobodanTermin.getId());
					DomZdravlja.sacuvaj();
					Object[][] newData = getDataSlobodniTermini();
					defaultTableModelTermini.setDataVector(newData, ColTermini);
					defaultTableModelTermini.fireTableDataChanged();
					Object[][] newData2 = getDataLicniTermini();
					defaultTableModelLicniTermini.setDataVector(newData2, ColLicniTermini);
					defaultTableModelLicniTermini.fireTableDataChanged();
					//					dispose();
					//					DomZdravlja.getKorisnici().clear();
					//					DomZdravlja.getTermini().clear();
					//					DomZdravlja.getZdravstvenikartoni().clear();
					//					DomZdravlja.getZdravstvenikartonitermini().clear();
					//					DomZdravlja.ucitaj();
					//					PacijentPanel pacijentPanel = new PacijentPanel();
					//					pacijentPanel.setVisible(true);
				} else {
					JOptionPane.showMessageDialog(null, "Moguce je zakazati samo termin ciji datum nije prosao!",
							"Greska", JOptionPane.ERROR_MESSAGE);

				}
			}
		});
		btnNewButton_1.setBounds(894, 455, 282, 36);
		contentPane.add(btnNewButton_1);

		JLabel lblVasiTemini = new JLabel("Vasi temini");
		lblVasiTemini.setHorizontalAlignment(SwingConstants.CENTER);
		lblVasiTemini.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblVasiTemini.setBounds(211, 11, 554, 36);
		contentPane.add(lblVasiTemini);

		JButton btnNewButton_1_1 = new JButton("Otkazi termin");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanLicniTermin == null) {
					JOptionPane.showMessageDialog(null, "Izaberite termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanLicniTermin.getStatus() == Status.ZAKAZAN
						&& selektovanLicniTermin.getDatum().isAfter(LocalDateTime.now())) {
					selektovanLicniTermin.setStatus(Status.OTKAZAN);
					DomZdravlja.sacuvaj();
					Object[][] newData = getDataLicniTermini();
					defaultTableModelLicniTermini.setDataVector(newData, ColLicniTermini);
					defaultTableModelLicniTermini.fireTableDataChanged();
				} else {
					JOptionPane.showMessageDialog(null,
							"Moguce je otkazati samo zakazan termin ciji datum nije prosao!", "Greska",
							JOptionPane.ERROR_MESSAGE);

				}
			}
		});
		btnNewButton_1_1.setBounds(347, 455, 282, 36);
		contentPane.add(btnNewButton_1_1);

		lblNajviseZakazanihLekara = new JLabel(najviseZakazanihLekara());
		lblNajviseZakazanihLekara.setHorizontalAlignment(SwingConstants.CENTER);
		lblNajviseZakazanihLekara.setBounds(211, 500, 554, 14);
		contentPane.add(lblNajviseZakazanihLekara);

		lblNewLabel_2 = new JLabel("Klikom na polje u zaglavlju mozete sortirati tabelu po istom");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 9));
		lblNewLabel_2.setBounds(211, 41, 554, 14);
		contentPane.add(lblNewLabel_2);

		//		btnNewButton_3 = new JButton("<-- Prikazi sve");
		//		btnNewButton_3.addActionListener(new ActionListener() {
		//			public void actionPerformed(ActionEvent e) {
		//				//				Object[][] newData = getDataLicniTermini(); // TODO ne radi (verovatno zato sto tekst za filtriranje ostaje)
		//				//				defaultTableModelLicniTermini.setDataVector(newData, ColLicniTermini);
		//				//				defaultTableModelLicniTermini.fireTableDataChanged();
		//
		//				dispose(); // TODO ovo radi, jos nisam siguran da li je bug-free.
		//				Login login = new Login();
		//				login.dispose();
		//				PacijentPanel pacijentPanel = new PacijentPanel();
		//				pacijentPanel.setVisible(true);
		//			}
		//		});
		//		btnNewButton_3.setBounds(764, 462, 120, 23);
		//		contentPane.add(btnNewButton_3);

		lblNewLabel_3 = new JLabel("Filtriranje");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNewLabel_3.setBounds(10, 58, 89, 23);
		contentPane.add(lblNewLabel_3);

		lblNewLabel_4 = new JLabel("po lekaru:");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4.setBounds(10, 92, 182, 21);
		contentPane.add(lblNewLabel_4);

		JComboBox<String> comboBox = new JComboBox<String>(new DefaultComboBoxModel<>(lekari.toArray(new String[0])));
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TableRowSorter<TableModel> sorter = new TableRowSorter<>(tabelaLicniTermini.getModel());
				tabelaLicniTermini.setRowSorter(sorter);
				String tekstZaFilter = comboBox.getSelectedItem().toString();
				RowFilter<TableModel, Object> rf = RowFilter.regexFilter(tekstZaFilter, 1); // indices = kolone za filtriranje
				sorter.setRowFilter(rf);
			}
		});
		//		comboBox.setModel(new DefaultComboBoxModel<String>(lekari.toArray(new String())));
		comboBox.setBounds(10, 124, 182, 22);
		contentPane.add(comboBox);

		JLabel lblNewLabel_4_1 = new JLabel("po statusu:");
		lblNewLabel_4_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_4_1.setBounds(10, 157, 182, 21);
		contentPane.add(lblNewLabel_4_1);

		JComboBox<String> comboBox_1 = new JComboBox<String>();
		comboBox_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TableRowSorter<TableModel> sorter = new TableRowSorter<>(tabelaLicniTermini.getModel());
				tabelaLicniTermini.setRowSorter(sorter);
				String tekstZaFilter = comboBox_1.getSelectedItem().toString();
				RowFilter<TableModel, Object> rf = RowFilter.regexFilter(tekstZaFilter, 4); // indices = kolone za filtriranje
				sorter.setRowFilter(rf);
			}
		});
		comboBox_1.setModel(new DefaultComboBoxModel<String>(new String[] { "ZAKAZAN", "OTKAZAN" }));
		comboBox_1.setBounds(10, 189, 182, 22);
		contentPane.add(comboBox_1);

		lblNewLabel_4_2 = new JLabel("po datumu:");
		lblNewLabel_4_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_4_2.setBounds(10, 222, 182, 21);
		contentPane.add(lblNewLabel_4_2);

		dayChooserLicni = new JDayChooser();
		dayChooserLicni.setLocale(new Locale("sr", "RS"));
		dayChooserLicni.setBounds(10, 285, 182, 133);
		contentPane.add(dayChooserLicni);

		monthChooserLicni = new JMonthChooser();
		monthChooserLicni.setLocale(new Locale("sr", "RS"));
		monthChooserLicni.setBounds(10, 254, 124, 20);
		contentPane.add(monthChooserLicni);

		yearChooserLicni = new JYearChooser();
		yearChooserLicni.setLocale(new Locale("sr", "RS"));
		yearChooserLicni.setBounds(144, 254, 48, 20);
		contentPane.add(yearChooserLicni);

		JButton btnNewButton_3_1 = new JButton("Prikazi za izabrani datum");
		btnNewButton_3_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Object[][] newData2 = getDataLicniTerminiZaDan();
				defaultTableModelLicniTermini.setDataVector(newData2, ColLicniTermini);
				defaultTableModelLicniTermini.fireTableDataChanged();
			}
		});
		btnNewButton_3_1.setBounds(10, 421, 182, 23);
		contentPane.add(btnNewButton_3_1);

		JLabel lblNewLabel_4_2_1 = new JLabel("Pretraga po opisu:");
		lblNewLabel_4_2_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4_2_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_4_2_1.setBounds(10, 449, 182, 21);
		contentPane.add(lblNewLabel_4_2_1);

		textField = new JTextField();
		textField.setBounds(10, 471, 182, 20);
		contentPane.add(textField);
		textField.setColumns(10);

		JButton btnZaPretragu = new JButton("Pretrazi");
		btnZaPretragu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (textField.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Unesite tekst za pretragu!", "Greska",
							JOptionPane.ERROR_MESSAGE);
				} else {
					TableRowSorter<TableModel> sorter = new TableRowSorter<>(tabelaLicniTermini.getModel());
					tabelaLicniTermini.setRowSorter(sorter);
					String tekstZaFilter = textField.getText();
					RowFilter<TableModel, Object> rf = RowFilter.regexFilter(tekstZaFilter, 3); // indices = kolone za filtriranje
					sorter.setRowFilter(rf);
				}

			}
		});
		btnZaPretragu.setBounds(60, 496, 89, 23);
		contentPane.add(btnZaPretragu);

		JButton btnResetujFiltere = new JButton("Resetuj");
		btnResetujFiltere.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose(); // TODO ovo radi, jos nisam siguran da li je bug-free.
				Login login = new Login();
				login.dispose();
				PacijentPanel pacijentPanel = new PacijentPanel();
				pacijentPanel.setVisible(true);
			}
		});
		btnResetujFiltere.setBounds(112, 58, 89, 23);
		contentPane.add(btnResetujFiltere);

		btnResetujFilterZa = new JButton("Resetuj filter dana");
		btnResetujFilterZa.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LocalDateTime sada = LocalDateTime.now();
				monthChooser.setMonth(sada.getMonthValue() - 1);
				dayChooser.setDay(sada.getDayOfMonth());
				yearChooser.setYear(sada.getYear());
				Object[][] newData2 = getDataSlobodniTermini();
				defaultTableModelTermini.setDataVector(newData2, ColTermini);
				defaultTableModelTermini.fireTableDataChanged();
			}
		});
		btnResetujFilterZa.setBounds(1245, 360, 182, 46);
		contentPane.add(btnResetujFilterZa);
	}

	//TODO funkcije
	private static Object[][] getDataSlobodniTermini() {
		Collections.sort(listaSlobodnihTermina, new Comparator<Termin>() {
			@Override
			public int compare(Termin t1, Termin t2) {
				return t1.getDatum().compareTo(t2.getDatum());
			}
		});
		Object[][] data = new Object[brojSlobodnihTermina()][4];
		int i = 0;
		for (Termin termin : listaSlobodnihTermina) {
			//			Termin termin = entry.getValue();
			if (termin.getStatus() == Status.SLOBODAN) {
				data[i][0] = termin.getId();
				data[i][1] = termin.getLekar().getIme() + " " + termin.getLekar().getPrezime();
				data[i][2] = termin.getDatum().toString();
				data[i][3] = termin.getOpis();
				i++;
			}

		}

		return data;
	}

	private static Object[][] getDataSlobodniTerminiZaDan() {
		Collections.sort(listaSlobodnihTermina, new Comparator<Termin>() {
			@Override
			public int compare(Termin t1, Termin t2) {
				return t1.getDatum().compareTo(t2.getDatum());
			}
		});
		Object[][] data = new Object[brojSlobodnihTermina()][4];
		int i = 0;
		for (Termin termin : listaSlobodnihTermina) {
			//			Termin termin = entry.getValue();
			if (termin.getStatus() == Status.SLOBODAN) {
				if (termin.getDatum().isAfter(napraviDatumSlobodni())
						&& termin.getDatum().isBefore(LocalDateTime.parse(napraviDatumSlobodni().getYear() + "-"
								+ napraviMesecSlobodni() + "-" + napraviDanSlobodni() + "T23:59"))) {
					data[i][0] = termin.getId();
					data[i][1] = termin.getLekar().getIme() + " " + termin.getLekar().getPrezime();
					data[i][2] = termin.getDatum().toString();
					data[i][3] = termin.getOpis();
					i++;
				}

			}

		}

		return data;
	}

	private static Object[][] getDataLicniTermini() {
		Object[][] data = new Object[(int) ((Pacijent) DomZdravlja.getTrenutnoUlogovanKorisnik()).getZdravstveniKarton()
				.getIdjeviTermina().size()][5];
		int i = 0;
		for (int id : ((Pacijent) DomZdravlja.getTrenutnoUlogovanKorisnik()).getZdravstveniKarton()
				.getIdjeviTermina()) {
			Termin termin = DomZdravlja.getTermini().get(id);
			//			if (termin.getStatus() == Status.SLOBODAN) {
			data[i][0] = termin.getId();
			data[i][1] = termin.getLekar().getIme() + " " + termin.getLekar().getPrezime();
			data[i][2] = termin.getDatum().toString();
			data[i][3] = termin.getOpis();
			data[i][4] = termin.getStatus();
			i++;
			//			}

		}

		return data;
	}

	private static Object[][] getDataLicniTerminiZaDan() {
		Object[][] data = new Object[(int) ((Pacijent) DomZdravlja.getTrenutnoUlogovanKorisnik()).getZdravstveniKarton()
				.getIdjeviTermina().size()][5];
		int i = 0;
		for (int id : ((Pacijent) DomZdravlja.getTrenutnoUlogovanKorisnik()).getZdravstveniKarton()
				.getIdjeviTermina()) {
			Termin termin = DomZdravlja.getTermini().get(id);
			if (termin.getDatum().isAfter(napraviDatum()) && termin.getDatum().isBefore(LocalDateTime
					.parse(napraviDatum().getYear() + "-" + napraviMesec() + "-" + napraviDan() + "T23:59"))) {
				data[i][0] = termin.getId();
				data[i][1] = termin.getLekar().getIme() + " " + termin.getLekar().getPrezime();
				data[i][2] = termin.getDatum().toString();
				data[i][3] = termin.getOpis();
				data[i][4] = termin.getStatus();
				i++;
			}

		}

		return data;
	}

	private static int brojSlobodnihTermina() {
		int broj = 0;
		for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {
			Termin termin = entry.getValue();
			if (termin.getStatus() == Status.SLOBODAN) {
				broj++;
			}
		}
		return broj;
	}

	private static ArrayList<Termin> getArray() {
		ArrayList<Termin> listaTermina = new ArrayList<Termin>();
		for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {
			Termin termin = entry.getValue();
			if (termin.getStatus() == Status.SLOBODAN) {
				listaTermina.add(termin);
			}
		}
		return listaTermina;
	}

	private static String najviseZakazanihLekara() {
		try { // Mora try-catch zbog slucaja da pacijent jos nema zakazanih termina

			// Kreiranje mape koja će čuvati broj termina za svakog lekara.
			Map<String, Integer> brojTerminaPoLekaru = new HashMap<>();

			// Iteracija kroz sve termine trenutno ulogovanog pacijenta.
			for (int id : ((Pacijent) DomZdravlja.getTrenutnoUlogovanKorisnik()).getZdravstveniKarton()
					.getIdjeviTermina()) {
				// Dobavljanje termina na osnovu ID-a.
				Termin termin = DomZdravlja.getTermini().get(id);

				// Provera da li je termin zakazan i da li je datum termina pre trenutnog datuma.
				if (termin.getStatus() == Status.ZAKAZAN && termin.getDatum().isBefore(LocalDateTime.now())) {
					// Kreiranje stringa sa imenom i prezimenom lekara.
					String lekarString = termin.getLekar().getIme() + " " + termin.getLekar().getPrezime();

					// Ažuriranje broja termina za datog lekara u mapi.
					brojTerminaPoLekaru.put(lekarString, brojTerminaPoLekaru.getOrDefault(lekarString, 0) + 1); // getOrDefault() vraca vrednost po kljucu, ako lekar jos uvek ne postoji, vraca nula
				} // + 1 dodaje broj zakazanih termina
			}

			// Pronalaženje lekara sa najviše termina.
			String lekarSaNajviseTermina = Collections.max(brojTerminaPoLekaru.entrySet(), Map.Entry.comparingByValue()) //comparingByValue() vraca odgovarajuci komparator
					.getKey(); // GetKey vraca kljuc najvece vrednosti

			// Vraćanje imena i prezimena lekara sa najviše termina.
			return "Najvise zakazanih termina ste imali kod lekara " + lekarSaNajviseTermina + ".";

		} catch (Exception e) {
			// U slucaju da tema zakazanih termina, vrati jednostavan string
			return "Jos uvek nemate zakazan termin kod nekog lekara, ciji je datum prosao.";
		}

	}

	private static String napraviMesec() {
		String mesec = "" + napraviDatum().getMonthValue();
		if (napraviDatum().getMonthValue() < 10) {
			mesec = "0" + mesec;
		}
		return mesec;
	}

	private static String napraviDan() {
		String dan = "" + napraviDatum().getDayOfMonth();
		if (napraviDatum().getDayOfMonth() < 10) {
			dan = "0" + dan;
		}
		return dan;
	}

	private static LocalDateTime napraviDatum() {
		int godina = yearChooserLicni.getYear();
		String mesec = "" + Integer.parseInt(String.valueOf(monthChooserLicni.getMonth() + 1));
		String dan = "" + dayChooserLicni.getDay();
		if (monthChooserLicni.getMonth() + 1 < 10) {
			mesec = "0" + mesec;
		}
		if (dayChooserLicni.getDay() < 10) {
			dan = "0" + dan;
		}
		String datum = godina + "-" + mesec + "-" + dan + "T00:00";
		return LocalDateTime.parse(datum);
	}

	private static String napraviMesecSlobodni() {
		String mesec = "" + napraviDatumSlobodni().getMonthValue();
		if (napraviDatumSlobodni().getMonthValue() < 10) {
			mesec = "0" + mesec;
		}
		return mesec;
	}

	private static String napraviDanSlobodni() {
		String dan = "" + napraviDatumSlobodni().getDayOfMonth();
		if (napraviDatumSlobodni().getDayOfMonth() < 10) {
			dan = "0" + dan;
		}
		return dan;
	}

	private static LocalDateTime napraviDatumSlobodni() {
		int godina = yearChooser.getYear();
		String mesec = "" + Integer.parseInt(String.valueOf(monthChooser.getMonth() + 1));
		String dan = "" + dayChooser.getDay();
		if (monthChooser.getMonth() + 1 < 10) {
			mesec = "0" + mesec;
		}
		if (dayChooser.getDay() < 10) {
			dan = "0" + dan;
		}
		String datum = godina + "-" + mesec + "-" + dan + "T00:00";
		return LocalDateTime.parse(datum);
	}
}
