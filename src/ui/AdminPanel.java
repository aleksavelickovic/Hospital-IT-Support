package ui;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import model.DomZdravlja;
import model.Korisnik;

import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AdminPanel extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JScrollPane scrollPane;
	public static Korisnik selektovanKorisnik;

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

		String[] col = new String[] { "id", "korisnickoIme", "lozinka", "Ime", "Prezime", "JMBG", "Pol", "Adresa",
				"Broj", "Uloga", "Datum registracije" };
		Object[][] data = getData();

		table = new JTable(data, col); // TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora
//		table.setBackground(new Color(0, 0, 0));
		scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 11, 1208, 386);

		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				selektovanKorisnik = DomZdravlja.getKorisnici()
						.get(Integer.parseInt((String) table.getValueAt(table.getSelectedRow(), 0)));
				System.out.println(selektovanKorisnik); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});
		contentPane.add(scrollPane);

		JButton btnIzmeniKorisnika = new JButton("Izmeni korisnika");
		btnIzmeniKorisnika.setBounds(260, 437, 163, 53);
		contentPane.add(btnIzmeniKorisnika);

		JButton btnObrisiKorisnika = new JButton("Obrisi korisnika");
		btnObrisiKorisnika.setBounds(495, 437, 163, 53);
		contentPane.add(btnObrisiKorisnika);

		JButton btnDodajNovogKorisnika = new JButton("Dodaj novog korisnika");
		btnDodajNovogKorisnika.setBounds(730, 437, 163, 53);
		contentPane.add(btnDodajNovogKorisnika);

		JButton btnDetaljiKorisnika = new JButton("Detalji korisnika");
		btnDetaljiKorisnika.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DetaljiKorisnika detaljiKorisnika = new DetaljiKorisnika();
				detaljiKorisnika.setVisible(true);
			}
		});
		btnDetaljiKorisnika.setBounds(33, 437, 163, 53);
		contentPane.add(btnDetaljiKorisnika);

	}

	public static Object[][] getData() {
		int n = DomZdravlja.getKorisnici().get(1).toString().split(",").length;
		Object[][] data = new Object[DomZdravlja.getKorisnici().size()][n];
		for (int i = 0; i < DomZdravlja.getKorisnici().size(); i++) {
			data[i] = DomZdravlja.getKorisnici().get(i + 1).toString().split(",");
		}
		return data;
	}
}
