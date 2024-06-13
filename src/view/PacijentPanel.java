package view;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import model.DomZdravlja;
import model.Pacijent;
import model.Status;
import model.Termin;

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
	public static ArrayList<Termin> listaSlobodnihTermina;
	private DefaultTableModel defaultTableModelTermini;
	private DefaultTableModel defaultTableModelLicniTermini;

	private JLabel lblSlobodniTermini;

	/**
	 * Launch the application.
	 */

	/**
	 * Create the frame.
	 */
	public PacijentPanel() {

		listaSlobodnihTermina = getArray();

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
		setBounds(100, 100, 1166, 569);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Ulogovani ste kao: " + DomZdravlja.getTrenutnoUlogovanKorisnik().getIme() + " "
				+ DomZdravlja.getTrenutnoUlogovanKorisnik().getPrezime() + " - "
				+ DomZdravlja.getTrenutnoUlogovanKorisnik().getUloga());
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setBounds(729, 500, 282, 14);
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
		btnLogout.setBounds(1021, 496, 122, 23);
		contentPane.add(btnLogout);

		String[] ColTermini = new String[] { "ID", "Lekar", "Datum", "Opis terapije" }; // Redovi tabele Termini
		Object[][] dataTermini = getDataSlobodniTermini();
		defaultTableModelTermini = new DefaultTableModel(dataTermini, ColTermini); // TableModel inicijalizuje podatke tabele

		tabelaSlobodniTermini = new JTable(defaultTableModelTermini); // TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora (Sad radi normalno?)
		tabelaSlobodniTermini.setDefaultEditor(Object.class, null); // Onemogucava direktno editovanje tabele, za editovanje koristimo poseban prozor
		//		table.setModel(defaultTableModel);

		//		table.setBackground(new Color(0, 0, 0));
		scrollPaneSlobodniTermini = new JScrollPane(tabelaSlobodniTermini);

		scrollPaneSlobodniTermini.setBounds(491, 58, 460, 386);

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

		scrollPaneLicniTermini.setBounds(10, 58, 460, 386);

		tabelaLicniTermini.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				selektovanLicniTermin = DomZdravlja.getTermini()
						.get(tabelaLicniTermini.getValueAt(tabelaLicniTermini.getSelectedRow(), 0)); // Setuje selektovanTermin na Termin sa onim ID-jem koji je u koloni na koju je kliknuto
				System.out.println(selektovanLicniTermin); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});
		contentPane.add(scrollPaneLicniTermini);

		lblSlobodniTermini = new JLabel("Slobodni temini");
		lblSlobodniTermini.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblSlobodniTermini.setHorizontalAlignment(SwingConstants.CENTER);
		lblSlobodniTermini.setBounds(491, 11, 460, 36);
		contentPane.add(lblSlobodniTermini);

		dayChooser = new JDayChooser();
		dayChooser.setBounds(961, 176, 182, 133);
		dayChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(dayChooser);

		monthChooser = new JMonthChooser();
		monthChooser.setBounds(961, 145, 124, 20);
		monthChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(monthChooser);

		yearChooser = new JYearChooser();
		yearChooser.setBounds(1095, 145, 48, 20);
		yearChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(yearChooser);

		JLabel lblNewLabel_1 = new JLabel("Prikazi termine za dan:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(961, 109, 182, 25);
		contentPane.add(lblNewLabel_1);

		JButton btnNewButton = new JButton("Prikazi");
		btnNewButton.setBounds(971, 320, 169, 46);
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
		btnNewButton_1.setBounds(612, 455, 251, 36);
		contentPane.add(btnNewButton_1);

		JLabel lblVasiTemini = new JLabel("Vasi temini");
		lblVasiTemini.setHorizontalAlignment(SwingConstants.CENTER);
		lblVasiTemini.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblVasiTemini.setBounds(10, 11, 460, 36);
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
		btnNewButton_1_1.setBounds(110, 455, 251, 36);
		contentPane.add(btnNewButton_1_1);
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

	//	private static int brojLicnihTermina() {
	//		int broj = 0;
	//		for (int id : () {
	//
	//			broj++;
	//
	//		}
	//		return broj;
	//	}
}
