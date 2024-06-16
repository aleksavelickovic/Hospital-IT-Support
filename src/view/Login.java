package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.DomZdravlja;
import model.Uloga;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField korImeField;
	private JTextField LozinkaField;
	private JLabel lblNewLabel_1;
	private JButton btnOtkazi;

	/**
	 * Launch the application.
	 */
	//	public static void main(String[] args) {
	//		EventQueue.invokeLater(new Runnable() {
	//			public void run() {
	//				try {
	//					Login frame = new Login();
	//					frame.setVisible(true);
	//				} catch (Exception e) {
	//					e.printStackTrace();
	//				}
	//			}
	//		});
	//	}

	/**
	 * Create the frame.
	 */
	public Login() {
		// U naredne 4 linije brisemo sve podatke iz kolekcija kako bi se izbeglo dupliranje podataka
		DomZdravlja.getKorisnici().clear();
		DomZdravlja.getTermini().clear();
		DomZdravlja.getZdravstvenikartoni().clear();
		DomZdravlja.getZdravstvenikartonitermini().clear();
		DomZdravlja.ucitaj(); // Ucitavamo podatke iz fajlova i kreiramo objekte

		setResizable(false); // Onemogucava promenu velicine prozora
		setTitle("Prijava na sistem");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		addWindowListener((WindowListener) new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent we) {
				potvrdaZaOtkazLogina(); // Pozivamo metodu za potvrdu otkaza logina
			}
		});
		setBounds(100, 100, 417, 261);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Korisnicko ime:");
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setForeground(new Color(0, 0, 0));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel.setBounds(10, 51, 101, 30);
		contentPane.add(lblNewLabel);

		korImeField = new JTextField();
		korImeField.setBounds(121, 56, 270, 20);
		contentPane.add(korImeField);
		korImeField.setColumns(10);

		JLabel lblLozinka = new JLabel("Lozinka:");
		lblLozinka.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLozinka.setForeground(Color.BLACK);
		lblLozinka.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblLozinka.setBounds(10, 104, 101, 30);
		contentPane.add(lblLozinka);

		LozinkaField = new JTextField();
		LozinkaField.setColumns(10);
		LozinkaField.setBounds(121, 109, 270, 20);
		contentPane.add(LozinkaField);

		lblNewLabel_1 = new JLabel("Dobrodosli, molimo Vas ulogujte se:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 19));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(10, 11, 381, 29);
		contentPane.add(lblNewLabel_1);

		JButton btnPrijava = new JButton("Prijava");
		btnPrijava.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String korisnickoIme = korImeField.getText();
				String lozinka = LozinkaField.getText();

				if (korisnickoIme.equals("") || lozinka.equals("")) { // Provera da li su polja prazna
					JOptionPane.showMessageDialog(null, "Popunite sva polja!", "Greska", JOptionPane.ERROR_MESSAGE);

				} else if (DomZdravlja.ulogujSe(korisnickoIme, lozinka)) { // Ako metoda ulogujSe vrati true, logujemo korisnika, prikazujemo poruku dobrodislice, zatvaramo login prozor i otvaramo odgovarajuci panel
					JOptionPane.showMessageDialog(null,
							"Dobrodosli " + DomZdravlja.getTrenutnoUlogovanKorisnik().getIme() + " "
									+ DomZdravlja.getTrenutnoUlogovanKorisnik().getPrezime() + "\nVasa uloga je: "
									+ DomZdravlja.getTrenutnoUlogovanKorisnik().getUloga(),
							"Prijava Uspesna!", JOptionPane.INFORMATION_MESSAGE);
					dispose(); //Login.this.dispose();
					if (DomZdravlja.getTrenutnoUlogovanKorisnik().getUloga().equals(Uloga.ADMIN)) {
						AdminPanel adminPanel = new AdminPanel();
						adminPanel.setVisible(true);
					} else if (DomZdravlja.getTrenutnoUlogovanKorisnik().getUloga().equals(Uloga.LEKAR)) {
						LekarPanel lekarPanel = new LekarPanel();
						lekarPanel.setVisible(true);
					} else if (DomZdravlja.getTrenutnoUlogovanKorisnik().getUloga().equals(Uloga.PACIJENT)) {
						PacijentPanel pacijentPanel = new PacijentPanel();
						pacijentPanel.setVisible(true);
					}

				} else {
					JOptionPane.showMessageDialog(null, "Pogresna lozinka ili korisnicko ime!", "Greska",
							JOptionPane.ERROR_MESSAGE); // Ako metoda ulogujSe vrati false, prikazujemo poruku o gresci
				}
			}
		});
		btnPrijava.setBounds(64, 160, 114, 39);
		contentPane.add(btnPrijava);

		SwingUtilities.getRootPane(btnPrijava).setDefaultButton(btnPrijava); // Omogucava da se koristi enter za logovanje
		//getRootPane vraca roditeljsku komponentu dugmeta za prijavu
		btnOtkazi = new JButton("Otkazi");
		btnOtkazi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				potvrdaZaOtkazLogina(); // Pozivamo metodu za potvrdu otkaza logina
			}
		});
		btnOtkazi.setBounds(217, 160, 114, 39);
		contentPane.add(btnOtkazi);

	}

	public static void potvrdaZaOtkazLogina() { // Metoda samo pravi prompt za potvrdu otkaza logina
		String[] dugmad = { "Da", "Ne" };
		int PromptResult = JOptionPane.showOptionDialog(null, "Da li ste sigurni da zelite da otkazete prijavu?",
				"Izlazak", JOptionPane.DEFAULT_OPTION, JOptionPane.YES_NO_OPTION, null, dugmad, dugmad[1]);
		if (PromptResult == JOptionPane.YES_OPTION) {
			System.exit(0);
		}
	}

}
