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
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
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
import model.Status;
import model.Termin;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class LekarPanel extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tabelaTermini;
	private JScrollPane scrollPane;
	private static Termin selektovanTermin;
	public static ArrayList<Termin> listaTermina = getArray();
	private static char sortiranje = '0';
	private static String statusZaPrikazivanje = "SVI STATUSI";

	/**
	 * Create the frame.
	 */
	public LekarPanel() {

		//		DomZdravlja.getKorisnici().clear();
		//		DomZdravlja.getTermini().clear();
		//		DomZdravlja.getZdravstvenikartoni().clear();
		//		DomZdravlja.getZdravstvenikartonitermini().clear();
		//		DomZdravlja.ucitaj();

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
		setBounds(100, 100, 646, 652);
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
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(41, 583, 259, 14);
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

		btnLogout.setBounds(310, 579, 110, 23);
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
		btnNapraviTermin.setBounds(10, 531, 225, 41);
		contentPane.add(btnNapraviTermin);

		JButton btnZakazi = new JButton("Zakazi");
		btnZakazi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanTermin == null) {
					JOptionPane.showMessageDialog(null, "Izaberite termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanTermin.getStatus() == Status.SLOBODAN
						&& selektovanTermin.getDatum().isAfter(LocalDateTime.now())) {
					selektovanTermin.setStatus(Status.ZAKAZAN);
					DomZdravlja.sacuvaj();
					Object[][] newData = getData();
					defaultTableModel.setDataVector(newData, testCol);
					defaultTableModel.fireTableDataChanged();
				} else {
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
				if (selektovanTermin == null) {
					JOptionPane.showMessageDialog(null, "Izaberite termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanTermin.getStatus() == Status.ZAKAZAN
						&& selektovanTermin.getDatum().isAfter(LocalDateTime.now())) {
					selektovanTermin.setStatus(Status.OTKAZAN);
					DomZdravlja.sacuvaj();
					Object[][] newData = getData();
					defaultTableModel.setDataVector(newData, testCol);
					defaultTableModel.fireTableDataChanged();
				} else {
					JOptionPane.showMessageDialog(null,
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
				if (selektovanTermin == null) {
					JOptionPane.showMessageDialog(null, "Izaberite termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (selektovanTermin.getDatum().isBefore(LocalDateTime.now())) {
					JOptionPane.showMessageDialog(null, "Moguce je izmeniti samo termin ciji datum nije prosao!",
							"Greska", JOptionPane.ERROR_MESSAGE);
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
				sortiranje = '1';
				Object[][] newData = getData();
				defaultTableModel.setDataVector(newData, testCol); // Inicijalizuj nove podatke

				// Obavesti tabelu da su podaci izmenjeni
				defaultTableModel.fireTableDataChanged();

				//				JOptionPane.showMessageDialog(null, "Termini su sortirani po uzlaznom poretku", "Sortiranje",
				//						JOptionPane.INFORMATION_MESSAGE);

			}
		});
		btnNewButton.setBounds(476, 97, 144, 23);
		contentPane.add(btnNewButton);

		JButton btnSortirajSilazno = new JButton("Sortiraj silazno");
		btnSortirajSilazno.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sortiranje = '2';
				Object[][] newData = getData();
				defaultTableModel.setDataVector(newData, testCol); // Inicijalizuj nove podatke

				// Obavesti tabelu da su podaci izmenjeni
				defaultTableModel.fireTableDataChanged();
			}
		});
		btnSortirajSilazno.setBounds(476, 131, 144, 23);
		contentPane.add(btnSortirajSilazno);

		JLabel lblNewLabel_1 = new JLabel("Sortiranje po datumu:");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(476, 75, 144, 14);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_1_1 = new JLabel("Filtriranje po statusu:");
		lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1.setBounds(476, 165, 144, 14);
		contentPane.add(lblNewLabel_1_1);

		JComboBox<String> comboBox = new JComboBox<String>();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				statusZaPrikazivanje = comboBox.getSelectedItem().toString();
				Object[][] newData = getData();
				defaultTableModel.setDataVector(newData, testCol);
				defaultTableModel.fireTableDataChanged();
			}
		});
		comboBox.setModel(
				new DefaultComboBoxModel<String>(new String[] { "SLOBODAN", "ZAKAZAN", "OTKAZAN", "SVI STATUSI" }));
		comboBox.setSelectedIndex(3);
		comboBox.setBounds(476, 190, 144, 22);
		contentPane.add(comboBox);

		JLabel lblNewLabel_1_2 = new JLabel("Izvestaji:");
		lblNewLabel_1_2.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_2.setBounds(476, 51, 144, 23);
		contentPane.add(lblNewLabel_1_2);

	}

	private static int getSizee() {
		int size = 0;
		for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {
			Termin termin = entry.getValue();
			if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()) {
				size++;
			}
		}

		return size;
	}

	private static Object[][] getData() {
		if (sortiranje == '1') {
			return getDataSortedAscending();
		} else if (sortiranje == '2') {
			return getDataSortedDescending();
		} else {
			Object[][] data = new Object[getSizee()][3];
			int i = 0; // Brojac
			for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {

				Termin termin = entry.getValue();
				if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()) {
					data[i][0] = termin.getId();
					data[i][1] = termin.getDatum();
					data[i][2] = termin.getStatus();
					i++; // Povecava brojac
				}

			}
			return data;
		}

	}

	private static Object[][] getDataSortedAscending() {
		Collections.sort(listaTermina, new Comparator<Termin>() {
			@Override
			public int compare(Termin t1, Termin t2) {
				return t1.getDatum().compareTo(t2.getDatum());
			}
		});
		Object[][] data = new Object[getSizee()][3];
		int i = 0; // Brojac
		for (Termin termin : listaTermina) {

			//			Termin termin = entry.getValue();
			//			if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()) {
			data[i][0] = termin.getId();
			data[i][1] = termin.getDatum();
			data[i][2] = termin.getStatus();
			i++; // Povecava brojac
			//			}

		}
		return data; // Vraca podatke
	}

	private static Object[][] getDataSortedDescending() {
		Collections.sort(listaTermina, new Comparator<Termin>() {
			@Override
			public int compare(Termin t1, Termin t2) {
				return t2.getDatum().compareTo(t1.getDatum());
			}
		});
		Object[][] data = new Object[getSizee()][3];
		int i = 0; // Brojac
		for (Termin termin : listaTermina) {

			//			Termin termin = entry.getValue();
			//			if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()) {
			data[i][0] = termin.getId();
			data[i][1] = termin.getDatum();
			data[i][2] = termin.getStatus();
			i++; // Povecava brojac
			//			}

		}
		return data; // Vraca podatke
	}

	private static ArrayList<Termin> getArray() {
		ArrayList<Termin> listaDatuma = new ArrayList<Termin>();
		for (Map.Entry<Integer, Termin> entry : DomZdravlja.getTermini().entrySet()) {
			Termin termin = entry.getValue();
			if (termin.getLekar() == DomZdravlja.getTrenutnoUlogovanKorisnik()) {
				listaDatuma.add(termin);
			}
		}
		return listaDatuma;
	}

	public static Termin getSelektovanTermin() {
		return selektovanTermin;
	}

	public static void setSelektovanTermin(Termin selektovanTermin) {
		LekarPanel.selektovanTermin = selektovanTermin;
	}
}
