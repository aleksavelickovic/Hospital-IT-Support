package view;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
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
	private JTable table;
	private JScrollPane scrollPane;
	protected static Korisnik selektovanKorisnik;

	/**
	 * Create the frame.
	 */
	public AdminPanel() {

		setTitle("Dom Zdravlja - Administratorski panel");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

		addWindowListener((WindowListener) new WindowAdapter() { // Moj nacin TODO objasi kako tacno radi
			@Override
			public void windowClosing(WindowEvent we) {
				String[] dugmad = { "Da", "Ne" };
				int PromptResult = JOptionPane.showOptionDialog(null,
						"Da li ste sigurni da zelite da zatvorite aplikaciju?", "Izlazak", JOptionPane.DEFAULT_OPTION,
						JOptionPane.YES_NO_OPTION, null, dugmad, dugmad[1]);
				if (PromptResult == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
			}
		});

		setBounds(100, 100, 1244, 565);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		//		String[] col = new String[] { "id", "korisnickoIme", "lozinka", "Ime", "Prezime", "JMBG", "Pol", "Adresa",
		//				"Broj", "Uloga", "Datum registracije" };
		String[] testCol = new String[] { "ID", "Ime", "Prezime" };
		Object[][] data = getData();
		DefaultTableModel defaultTableModel = new DefaultTableModel(data, testCol);

		table = new JTable(defaultTableModel); // TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora (Sad
												// radi normalno?)
												//		table.setModel(defaultTableModel);

		//		table.setBackground(new Color(0, 0, 0));
		scrollPane = new JScrollPane(table);

		scrollPane.setBounds(10, 40, 300, 386);

		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				selektovanKorisnik = DomZdravlja.getKorisnici()
						.get(Integer.parseInt((String) table.getValueAt(table.getSelectedRow(), 0)));
				System.out.println(selektovanKorisnik); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});
		table.addKeyListener(new KeyAdapter() { // Nije konzistentno
			@Override
			public void keyPressed(KeyEvent e) {
				selektovanKorisnik = DomZdravlja.getKorisnici()
						.get(Integer.parseInt((String) table.getValueAt(table.getSelectedRow(), 0)));
				System.out.println(selektovanKorisnik); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});
		contentPane.add(scrollPane);

		addWindowFocusListener(new WindowFocusListener() {
			public void windowGainedFocus(WindowEvent e) {
				Object[][] newData = getData();
				defaultTableModel.setDataVector(newData, testCol);

				// Notify the table that the data has changed
				defaultTableModel.fireTableDataChanged();
			}

			public void windowLostFocus(WindowEvent e) {
			}
		});

		JLabel lblKorisnici = new JLabel("Korisnici");
		lblKorisnici.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblKorisnici.setHorizontalAlignment(SwingConstants.CENTER);
		lblKorisnici.setBounds(97, 11, 110, 18);
		contentPane.add(lblKorisnici);

		JButton btnIzmeniKorisnika = new JButton("Izmeni korisnika");
		btnIzmeniKorisnika.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				IzmenaKorisnika IzmenaKorisnika = new IzmenaKorisnika();
				
				IzmenaKorisnika.korImeField.setText(selektovanKorisnik.getKorisnickoIme());
				IzmenaKorisnika.lozinkaField.setText(selektovanKorisnik.getLozinka());
				IzmenaKorisnika.imeField.setText(selektovanKorisnik.getIme());
				IzmenaKorisnika.prezimeField.setText(selektovanKorisnik.getPrezime());
				IzmenaKorisnika.jmbgField.setText(selektovanKorisnik.getJMBG());
				IzmenaKorisnika.adresaField.setText(selektovanKorisnik.getAdresa());
				IzmenaKorisnika.brojTelefonaField.setText(selektovanKorisnik.getBroj());
				
				IzmenaKorisnika.setVisible(true);
			}
		});
		btnIzmeniKorisnika.setBounds(10, 480, 131, 34);
		contentPane.add(btnIzmeniKorisnika);

		JButton btnObrisiKorisnika = new JButton("Obrisi korisnika");
		btnObrisiKorisnika.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] dugmad = { "Da", "Ne" };
				int PromptResult = JOptionPane.showOptionDialog(null,
						"Da li ste sigurni da zelite da obrisete ovog korisnika?", "Brisanje",
						JOptionPane.DEFAULT_OPTION, JOptionPane.YES_NO_OPTION, null, dugmad, dugmad[1]);
				if (PromptResult == JOptionPane.YES_OPTION) {
					if (selektovanKorisnik.getUloga().compareTo(Uloga.PACIJENT) == 0) {
						for (Iterator<Entry<Integer, ZdravstveniKarton>> it = DomZdravlja.getZdravstvenikartoni() // Iteriranje kroz hashMapu, it = iterator kroz zdravstvene kartone
								.entrySet().iterator(); it.hasNext();) { // Uslov: it.hasNext provereava da li postoji naredni zKarton
							Entry<Integer, ZdravstveniKarton> entry = it.next(); // Dobavlja naredni zKarton
							ZdravstveniKarton zdravstveniKarton = entry.getValue(); // Postavlja zkarton na osnovu vrendosti iz entry-a

							// Ako je ID od pacijenta od zdravstvenog kartona jednak ID-ju selektovanog korisnika
							if (zdravstveniKarton.getPacijent().getId() == selektovanKorisnik.getId()) {
								// Obrisi zKarton iz mape
								it.remove();
							}

						}
					}
					DomZdravlja.getKorisnici().remove(selektovanKorisnik.getId());
					DomZdravlja.sacuvaj();
				}
			}
		});
		btnObrisiKorisnika.setBounds(147, 480, 163, 34);
		contentPane.add(btnObrisiKorisnika);

		JButton btnDodajNovogKorisnika = new JButton("Dodaj novog korisnika");
		btnDodajNovogKorisnika.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DodavanjeKorisnika dodavanjeKorisnika = new DodavanjeKorisnika();
				dodavanjeKorisnika.setVisible(true);
			}
		});
		btnDodajNovogKorisnika.setBounds(147, 437, 164, 34);
		contentPane.add(btnDodajNovogKorisnika);

		JButton btnDetaljiKorisnika = new JButton("Detalji korisnika");
		btnDetaljiKorisnika.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanKorisnik == null) {
					JOptionPane.showMessageDialog(null, "Izaberite korisnika!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else {
					DetaljiKorisnika detaljiKorisnika = new DetaljiKorisnika();
					detaljiKorisnika.setVisible(true);
				}
			}
		});
		btnDetaljiKorisnika.setBounds(10, 437, 131, 34);
		contentPane.add(btnDetaljiKorisnika);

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

	public static Object[][] getData() {
		Object[][] data = new Object[DomZdravlja.getKorisnici().size()][3];
		int i = 0;
		for (Map.Entry<Integer, Korisnik> entry : DomZdravlja.getKorisnici().entrySet()) {
			Korisnik korisnik = entry.getValue();
			data[i][0] = korisnik.toString().split(",")[0];
			data[i][1] = korisnik.toString().split(",")[3];
			data[i][2] = korisnik.toString().split(",")[4];
			i++;
		}
		return data;
	}

	public JTable getTable() {
		return table;
	}

	public void setTable(JTable table) {
		this.table = table;
	}

}
