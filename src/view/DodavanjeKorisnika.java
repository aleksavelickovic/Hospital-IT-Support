package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.Admin;
import model.DomZdravlja;
import model.Lekar;
import model.Pacijent;
import model.Pol;
import model.Uloga;
import model.ZdravstveniKarton;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class DodavanjeKorisnika extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField korImeField;
	private JTextField LozinkaField;
	private JTextField ImeField;
	private JTextField PrezimeField;
	private JTextField JmbgField;
	private JTextField AdresaField;
	private JTextField BrojTelefonaField;

	/**
	 * Launch the application.
	 */
	//	public static void main(String[] args) {
	//		EventQueue.invokeLater(new Runnable() {
	//			public void run() {
	//				try {
	//					DodavanjeKorisnika frame = new DodavanjeKorisnika();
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
	public DodavanjeKorisnika() {
		setTitle("Dodavanje Korisnika");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 446);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Korisnicko ime:");
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setBounds(10, 38, 120, 23);
		contentPane.add(lblNewLabel);

		JLabel lblLozinka = new JLabel("Lozinka:");
		lblLozinka.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLozinka.setBounds(44, 72, 86, 23);
		contentPane.add(lblLozinka);

		korImeField = new JTextField();
		korImeField.setBounds(140, 39, 284, 20);
		contentPane.add(korImeField);
		korImeField.setColumns(10);

		LozinkaField = new JTextField();
		LozinkaField.setColumns(10);
		LozinkaField.setBounds(140, 70, 284, 20);
		contentPane.add(LozinkaField);

		JLabel lblLozinka_1 = new JLabel("Ime:");
		lblLozinka_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLozinka_1.setBounds(44, 106, 86, 23);
		contentPane.add(lblLozinka_1);

		JLabel lblLozinka_1_1 = new JLabel("Prezime:");
		lblLozinka_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLozinka_1_1.setBounds(44, 140, 86, 23);
		contentPane.add(lblLozinka_1_1);

		JLabel lblLozinka_1_1_1 = new JLabel("JMBG:");
		lblLozinka_1_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLozinka_1_1_1.setBounds(44, 174, 86, 23);
		contentPane.add(lblLozinka_1_1_1);

		JLabel lblLozinka_1_1_1_1 = new JLabel("Pol:");
		lblLozinka_1_1_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLozinka_1_1_1_1.setBounds(44, 208, 86, 23);
		contentPane.add(lblLozinka_1_1_1_1);

		JLabel lblLozinka_1_1_1_1_1 = new JLabel("Adresa:");
		lblLozinka_1_1_1_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLozinka_1_1_1_1_1.setBounds(44, 242, 86, 23);
		contentPane.add(lblLozinka_1_1_1_1_1);

		JLabel lblLozinka_1_1_1_1_1_1 = new JLabel("Broj Telefona:");
		lblLozinka_1_1_1_1_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLozinka_1_1_1_1_1_1.setBounds(44, 276, 86, 23);
		contentPane.add(lblLozinka_1_1_1_1_1_1);

		JLabel lblLozinka_1_1_1_1_1_1_1 = new JLabel("Uloga:");
		lblLozinka_1_1_1_1_1_1_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLozinka_1_1_1_1_1_1_1.setBounds(44, 310, 86, 23);
		contentPane.add(lblLozinka_1_1_1_1_1_1_1);

		ImeField = new JTextField();
		ImeField.setColumns(10);
		ImeField.setBounds(140, 107, 284, 20);
		contentPane.add(ImeField);

		PrezimeField = new JTextField();
		PrezimeField.setColumns(10);
		PrezimeField.setBounds(140, 141, 284, 20);
		contentPane.add(PrezimeField);

		JmbgField = new JTextField();
		JmbgField.setColumns(10);
		JmbgField.setBounds(140, 175, 284, 20);
		contentPane.add(JmbgField);

		AdresaField = new JTextField();
		AdresaField.setColumns(10);
		AdresaField.setBounds(140, 243, 284, 20);
		contentPane.add(AdresaField);

		BrojTelefonaField = new JTextField();
		BrojTelefonaField.setColumns(10);
		BrojTelefonaField.setBounds(140, 277, 284, 20);
		contentPane.add(BrojTelefonaField);

		JComboBox<String> comboBoxPol = new JComboBox<String>();
		comboBoxPol.setModel(new DefaultComboBoxModel<String>(new String[] { "MUSKI", "ZENSKI" })); // Opcije za combo Box, iste po redu kao u enumu Pol
		comboBoxPol.setSelectedIndex(0); // Inicijalna opcija: MUSKI
		comboBoxPol.setBounds(140, 208, 96, 22);
		contentPane.add(comboBoxPol);

		JComboBox<String> comboBoxUloga = new JComboBox<String>();
		comboBoxUloga.setModel(new DefaultComboBoxModel<String>(new String[] { "ADMIN", "LEKAR", "PACIJENT" })); // Opcije za combo Box, iste po redu kao u enumu Uloga
		comboBoxUloga.setSelectedIndex(0); // Inicijalna opcija: ADMIN
		comboBoxUloga.setBounds(140, 310, 96, 22);
		contentPane.add(comboBoxUloga);

		JButton btnPotvrdi = new JButton("Dodaj");
		btnPotvrdi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int poslednjiId = Collections.max(DomZdravlja.getKorisnici().keySet()); // Poslednji ID korisnika, koristimo ga da automatski dodelimo ID novom korisniku
				int poslednjiIdZKartoni = Collections.max(DomZdravlja.getZdravstvenikartoni().keySet()); // Poslednji ID zdravstvenog kartona, koristimo ga da automatski dodelimo ID novom zdravstvenom kartonu
				LocalDateTime now = LocalDateTime.now(); // Trenutno vreme
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm"); // Format datuma i vremena
				String DatumIVremeString = now.format(formatter); // String koji sadrzi trenutno vreme u formatu koji smo definisali
				LocalDateTime DatumIVreme = LocalDateTime.parse(DatumIVremeString, formatter); // LocalDateTime koji sadrzi trenutno vreme u formatu koji smo definisali

				if (korImeField.getText().equals("") || LozinkaField.getText().equals("") // Provera da li su sva polja popunjena
						|| ImeField.getText().equals("") || PrezimeField.getText().equals("")
						|| JmbgField.getText().equals("") || AdresaField.getText().equals("")
						|| BrojTelefonaField.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Popunite sva polja!", "Greska", JOptionPane.ERROR_MESSAGE);
				}

				else if (comboBoxUloga.getSelectedIndex() == 0) { // Ako je selektovana opcija ADMIN, pravimo admina sa podacima iz tekstualnih polja, i ID-jem za 1 vecim od poslednjeg ID-ja korisnika
					Admin admin = new Admin(poslednjiId + 1, korImeField.getText(), LozinkaField.getText(),
							ImeField.getText(), PrezimeField.getText(), JmbgField.getText(),
							Pol.valueOf((String) comboBoxPol.getSelectedItem()), AdresaField.getText(),
							BrojTelefonaField.getText(), Uloga.ADMIN, DatumIVreme);
					DomZdravlja.getKorisnici().put(poslednjiId + 1, admin); // Dodajemo admina u listu korisnika, po automatskom ID-ju
					DomZdravlja.sacuvaj();
					System.out.println(DomZdravlja.getKorisnici());
					DodavanjeKorisnika.this.dispose(); // Zatvaramo prozor za dodavanje korisnika

				} else if (comboBoxUloga.getSelectedIndex() == 1) { // Ako je selektovana opcija LEKAR, pravimo lekara sa podacima iz tekstualnih polja, i ID-jem za 1 vecim od poslednjeg ID-ja korisnika
					Lekar lekar = new Lekar(poslednjiId + 1, korImeField.getText(), LozinkaField.getText(),
							ImeField.getText(), PrezimeField.getText(), JmbgField.getText(),
							Pol.valueOf((String) comboBoxPol.getSelectedItem()), AdresaField.getText(),
							BrojTelefonaField.getText(), Uloga.LEKAR, DatumIVreme);
					DomZdravlja.getKorisnici().put(poslednjiId + 1, lekar); // Dodajemo lekara u listu korisnika, po automatskom ID-ju
					DomZdravlja.sacuvaj();
					System.out.println(DomZdravlja.getKorisnici());
					DodavanjeKorisnika.this.dispose(); // Zatvaramo prozor za dodavanje korisnika

				} else if (comboBoxUloga.getSelectedIndex() == 2) { // Ako je selektovana opcija PACIJENT, pravimo pacijenta sa podacima iz tekstualnih polja, i ID-jem za 1 vecim od poslednjeg ID-ja korisnika
					Pacijent pacijent = new Pacijent(poslednjiId + 1, korImeField.getText(), LozinkaField.getText(),
							ImeField.getText(), PrezimeField.getText(), JmbgField.getText(),
							Pol.valueOf((String) comboBoxPol.getSelectedItem()), AdresaField.getText(),
							BrojTelefonaField.getText(), Uloga.PACIJENT, DatumIVreme, null); // Inicijalno je zKarton null, jer se pravi novi zKarton
					ZdravstveniKarton zdravstveniKarton = new ZdravstveniKarton(poslednjiIdZKartoni + 1, pacijent); // Pravimo novi zdravstveni karton za pacijenta
					pacijent.setZdravstveniKarton(zdravstveniKarton); // Ova linija mozda nije potrebna zbog konstruktora Zdravstvenog Kartona
					DomZdravlja.getKorisnici().put(poslednjiId + 1, pacijent); // Dodajemo pacijenta u listu korisnika, po automatskom ID-ju
					DomZdravlja.getZdravstvenikartoni().put(poslednjiIdZKartoni + 1, pacijent.getZdravstveniKarton());
					//					DomZdravlja.getZdravstvenikartoni().get(poslednjiIdZKartoni + 1).setPacijent(pacijent);
					DomZdravlja.sacuvaj();
					System.out.println(DomZdravlja.getKorisnici());
					DodavanjeKorisnika.this.dispose();
				}

			}
		});
		btnPotvrdi.setBounds(162, 354, 89, 23);
		contentPane.add(btnPotvrdi);
		SwingUtilities.getRootPane(btnPotvrdi).setDefaultButton(btnPotvrdi); // Omogucava pritisak na ENTER umesto na dugme

	}
}
