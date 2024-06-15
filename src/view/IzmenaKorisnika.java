package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.DomZdravlja;
import model.Pacijent;
import model.Pol;
import model.Status;
import model.Termin;
import model.Uloga;
import model.ZdravstveniKarton;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map.Entry;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class IzmenaKorisnika extends JFrame {

	private static final long serialVersionUID = 1L;
	public JPanel contentPane;
	public JTextField korImeField;
	public JTextField lozinkaField;
	public JTextField imeField;
	public JTextField prezimeField;
	public JTextField jmbgField;
	public JTextField adresaField;
	public JTextField brojTelefonaField;

	/**
	 * Launch the application.
	 */
	//	public static void main(String[] args) {
	//		EventQueue.invokeLater(new Runnable() {
	//			public void run() {
	//				try {
	//					IzmenaKorisnika frame = new IzmenaKorisnika();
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
	public IzmenaKorisnika() {
		setTitle("Izmena Korisnika");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 490, 490);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblKorisnickoIme = new JLabel("Korisnicko Ime:");
		lblKorisnickoIme.setHorizontalAlignment(SwingConstants.RIGHT);
		lblKorisnickoIme.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblKorisnickoIme.setBounds(10, 11, 184, 25);
		contentPane.add(lblKorisnickoIme);

		JLabel lblLozinka = new JLabel("Lozinka:");
		lblLozinka.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLozinka.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblLozinka.setBounds(10, 47, 184, 25);
		contentPane.add(lblLozinka);

		JLabel lblIme = new JLabel("Ime:");
		lblIme.setHorizontalAlignment(SwingConstants.RIGHT);
		lblIme.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblIme.setBounds(10, 83, 184, 25);
		contentPane.add(lblIme);

		JLabel lblPrezime = new JLabel("Prezime:");
		lblPrezime.setHorizontalAlignment(SwingConstants.RIGHT);
		lblPrezime.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblPrezime.setBounds(10, 119, 184, 25);
		contentPane.add(lblPrezime);

		JLabel lblJmbg = new JLabel("JMBG:");
		lblJmbg.setHorizontalAlignment(SwingConstants.RIGHT);
		lblJmbg.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblJmbg.setBounds(10, 155, 184, 25);
		contentPane.add(lblJmbg);

		JLabel lblPol = new JLabel("Pol:");
		lblPol.setHorizontalAlignment(SwingConstants.RIGHT);
		lblPol.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblPol.setBounds(10, 191, 184, 25);
		contentPane.add(lblPol);

		JLabel lblAdresa = new JLabel("Adresa:");
		lblAdresa.setHorizontalAlignment(SwingConstants.RIGHT);
		lblAdresa.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblAdresa.setBounds(10, 227, 184, 25);
		contentPane.add(lblAdresa);

		JLabel lblBrojTelefona = new JLabel("Broj telefona:");
		lblBrojTelefona.setHorizontalAlignment(SwingConstants.RIGHT);
		lblBrojTelefona.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblBrojTelefona.setBounds(10, 263, 184, 25);
		contentPane.add(lblBrojTelefona);

		JLabel lblUloga = new JLabel("Uloga:");
		lblUloga.setHorizontalAlignment(SwingConstants.RIGHT);
		lblUloga.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblUloga.setBounds(10, 299, 184, 25);
		contentPane.add(lblUloga);

		korImeField = new JTextField();
		korImeField.setBounds(204, 16, 260, 20);
		contentPane.add(korImeField);
		korImeField.setColumns(10);

		lozinkaField = new JTextField();
		lozinkaField.setColumns(10);
		lozinkaField.setBounds(204, 52, 260, 20);
		contentPane.add(lozinkaField);

		imeField = new JTextField();
		imeField.setColumns(10);
		imeField.setBounds(204, 88, 260, 20);
		contentPane.add(imeField);

		prezimeField = new JTextField();
		prezimeField.setColumns(10);
		prezimeField.setBounds(204, 124, 260, 20);
		contentPane.add(prezimeField);

		jmbgField = new JTextField();
		jmbgField.setColumns(10);
		jmbgField.setBounds(204, 160, 260, 20);
		contentPane.add(jmbgField);

		adresaField = new JTextField();
		adresaField.setColumns(10);
		adresaField.setBounds(204, 232, 260, 20);
		contentPane.add(adresaField);

		brojTelefonaField = new JTextField();
		brojTelefonaField.setColumns(10);
		brojTelefonaField.setBounds(204, 268, 260, 20);
		contentPane.add(brojTelefonaField);

		JComboBox<Object> comboBoxPol = new JComboBox<Object>();
		comboBoxPol.setModel(new DefaultComboBoxModel<Object>(new String[] { "MUSKI", "ZENSKI" }));
		comboBoxPol.setSelectedIndex(AdminPanel.getSelektovanKorisnik().getPol().ordinal()); // Setuje selektovani pol na osnovu selektovanog korisnika
		comboBoxPol.setBounds(204, 195, 109, 22);
		contentPane.add(comboBoxPol);

		JComboBox<Object> comboBoxUloga = new JComboBox<Object>();
		comboBoxUloga.setModel(new DefaultComboBoxModel<Object>(new String[] { "ADMIN", "LEKAR", "PACIJENT" }));
		comboBoxUloga.setSelectedIndex(AdminPanel.getSelektovanKorisnik().getUloga().ordinal()); // Setuje selektovanu ulogu na osnovu selektovanog korisnika
		comboBoxUloga.setBounds(204, 303, 109, 22);
		contentPane.add(comboBoxUloga);
		JButton btnPotvrdi = new JButton("Potvrdi");
		btnPotvrdi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AdminPanel.getSelektovanKorisnik().setKorisnickoIme(korImeField.getText()); // Setuje sve vrednosti selektovanog korisnika na osnovu unetih vrednosti u textField-ovima
				AdminPanel.getSelektovanKorisnik().setLozinka(lozinkaField.getText());
				AdminPanel.getSelektovanKorisnik().setIme(imeField.getText());
				AdminPanel.getSelektovanKorisnik().setPrezime(prezimeField.getText());
				AdminPanel.getSelektovanKorisnik().setJMBG(jmbgField.getText());
				AdminPanel.getSelektovanKorisnik().setAdresa(adresaField.getText());
				AdminPanel.getSelektovanKorisnik().setBroj(brojTelefonaField.getText());
				AdminPanel.getSelektovanKorisnik().setPol(Pol.valueOf((String) comboBoxPol.getSelectedItem())); // Setuje pol selektovanog korisnika na osnovu selektovanog pola u comboBox-u

				// Ako je korisnik prethodno bio pacijent, potrebno je obrisati njegov zKarton:
				if (comboBoxUloga.getSelectedIndex() != 2
						&& AdminPanel.getSelektovanKorisnik().getUloga().compareTo(Uloga.PACIJENT) == 0) {
					for (Iterator<Entry<Integer, ZdravstveniKarton>> it = DomZdravlja.getZdravstvenikartoni() // Iteriranje kroz hashMapu, it = iterator kroz zdravstvene kartone
							.entrySet().iterator(); it.hasNext();) { // Uslov: it.hasNext provereava da li postoji naredni zKarton
						Entry<Integer, ZdravstveniKarton> entry = it.next(); // Dobavlja naredni zKarton
						ZdravstveniKarton zdravstveniKarton = entry.getValue(); // Postavlja zkarton na osnovu vrendosti iz entry-a

						// Ako je ID od pacijenta od zdravstvenog kartona jednak ID-ju selektovanog korisnika
						if (zdravstveniKarton.getPacijent().getId() == AdminPanel.getSelektovanKorisnik().getId()) {
							for (int id : zdravstveniKarton.getIdjeviTermina()) { // Naredni kod oslobadja termine korisnika
								Termin termin = DomZdravlja.getTermini().get(id);
								if (termin.getDatum().isAfter(LocalDateTime.now()) // Ako datum termina nije prosao i isti je ZAKAZAN
										&& termin.getStatus() == Status.ZAKAZAN) {
									termin.setStatus(Status.SLOBODAN); // Oslobodi termin
								}
								// Naredni kod ommogucava pravilno cuvanje podataka u fajlove tako sto brise sve termine iz Liste ZdravstveniKartonitermini
								Iterator<String> iterator = DomZdravlja.getZdravstvenikartonitermini().iterator(); // Inicijalizuje iterator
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
				} else if (comboBoxUloga.getSelectedIndex() == 2
						&& AdminPanel.getSelektovanKorisnik().getUloga().compareTo(Uloga.PACIJENT) != 0) { // Ako je korisnik prethodno bio nesto osim pacijenta, potrebno je napraviti novog pacijenta

					int poslednjiIdZKartoni = Collections.max(DomZdravlja.getZdravstvenikartoni().keySet());
					Pacijent noviPacijent = new Pacijent(AdminPanel.getSelektovanKorisnik().getId(), // Novom pacijentu se ID kopira iz starog objekta
							korImeField.getText(), //                               A ostale vrednosti uzimamo iz textField-ova
							lozinkaField.getText(), imeField.getText(), prezimeField.getText(), jmbgField.getText(),
							Pol.valueOf((String) comboBoxPol.getSelectedItem()), adresaField.getText(),
							brojTelefonaField.getText(), Uloga.PACIJENT,
							AdminPanel.getSelektovanKorisnik().getDatumRegistracije(), null); // Inicijalno je zKarton null, jer se pravi novi zKarton
					ZdravstveniKarton noviZdravstveniKarton = new ZdravstveniKarton(poslednjiIdZKartoni + 1,
							noviPacijent); // Pravimo novi zdravstveni karton za pacijenta
					noviPacijent.setZdravstveniKarton(noviZdravstveniKarton); // Postavljamo zdravstveni karton pacijentu
					DomZdravlja.getZdravstvenikartoni().put(poslednjiIdZKartoni + 1,
							noviPacijent.getZdravstveniKarton()); // Dodajemo novi zdravstveni karton u listu zdravstvenih kartona
					DomZdravlja.getKorisnici().replace(AdminPanel.getSelektovanKorisnik().getId(), noviPacijent); // Menjamo selektovanog korisnika sa novim pacijentom u HashMapi korisnika
				}

				AdminPanel.getSelektovanKorisnik().setUloga(Uloga.valueOf((String) comboBoxUloga.getSelectedItem())); // Dok sam pisao ove komentare, shvatio sam da nisam siguran da li je ova linija potrebna
				DomZdravlja.sacuvaj(); // Sacuvaj izmene
				IzmenaKorisnika.this.dispose(); // Zatvori prozor

			}
		});
		btnPotvrdi.setBounds(175, 374, 109, 46);
		contentPane.add(btnPotvrdi);
		SwingUtilities.getRootPane(btnPotvrdi).setDefaultButton(btnPotvrdi); // Omogucava pritisak na ENTER umesto na dugme

	}
}
