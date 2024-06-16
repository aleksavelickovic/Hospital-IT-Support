package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.DomZdravlja;
import model.Korisnik;
import model.Lekar;
import model.Pacijent;
import model.Status;
import model.Termin;
import model.Uloga;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.Font;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import com.toedter.calendar.JDayChooser;
import com.toedter.calendar.JMonthChooser;
import com.toedter.calendar.JYearChooser;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JTextArea;

public class DodavanjeTerminaLekar extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static JMonthChooser monthChooser;
	private static JDayChooser dayChooser;
	private static JYearChooser yearChooser;
	private static JSpinner spinnerSati;
	private static JSpinner spinnerMinuti;
	private static JTextArea textArea;
	private static JComboBox<Object> comboBoxPacijent;
	private JLabel lblNewLabel_1;

	/**
	 * Create the frame.
	 */
	public DodavanjeTerminaLekar() {

		List<String> pacijenti = new ArrayList<String>(); // lista pacijenata za combobox
		pacijenti.add("SLOBODAN"); // prva opcija u comboboxu

		for (Korisnik korisnik : DomZdravlja.getKorisnici().values()) { // prolazak kroz sve korisnike
			if (korisnik.getUloga().compareTo(Uloga.PACIJENT) == 0) { // ako je korisnik pacijent
				pacijenti.add(korisnik.getId() + " " + korisnik.getIme() + " " + korisnik.getPrezime()); // dodaj ga u listu
			}
		}

		setTitle("Dodavanje termina");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 561);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblLekar = new JLabel("Pacijent:");
		lblLekar.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblLekar.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLekar.setBounds(10, 49, 130, 27);
		contentPane.add(lblLekar);

		comboBoxPacijent = new JComboBox<Object>(new DefaultComboBoxModel<>(pacijenti.toArray(new String[0]))); // dodavanje pacijenata u combobox
		comboBoxPacijent.setBounds(150, 54, 156, 22);
		comboBoxPacijent.setSelectedIndex(0);
		contentPane.add(comboBoxPacijent);

		JLabel lblDatum = new JLabel("Datum:");
		lblDatum.setHorizontalAlignment(SwingConstants.RIGHT);
		lblDatum.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblDatum.setBounds(10, 87, 130, 27);
		contentPane.add(lblDatum);

		monthChooser = new JMonthChooser();
		monthChooser.setBounds(150, 94, 124, 20);
		monthChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(monthChooser);

		dayChooser = new JDayChooser();
		dayChooser.setBounds(150, 125, 182, 133);
		dayChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(dayChooser);

		yearChooser = new JYearChooser();
		yearChooser.setBounds(284, 94, 48, 20);
		yearChooser.setLocale(new Locale("sr", "RS"));
		//		yearChooser.setValue(Integer.parseInt(infoOGodini));
		contentPane.add(yearChooser);

		JLabel lblVreme = new JLabel("Vreme:");
		lblVreme.setHorizontalAlignment(SwingConstants.RIGHT);
		lblVreme.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblVreme.setBounds(10, 269, 130, 27);
		contentPane.add(lblVreme);

		spinnerSati = new JSpinner();
		spinnerSati.setModel(new SpinnerNumberModel(0, 0, 23, 1));
		spinnerSati.setBounds(150, 275, 48, 20);
		contentPane.add(spinnerSati);

		JLabel lblNewLabel = new JLabel("Sati");
		lblNewLabel.setBounds(202, 278, 26, 14);
		contentPane.add(lblNewLabel);

		spinnerMinuti = new JSpinner();
		spinnerMinuti.setModel(new SpinnerNumberModel(0, 0, 59, 1));
		spinnerMinuti.setBounds(238, 275, 48, 20);
		contentPane.add(spinnerMinuti);

		JLabel lblMinuta = new JLabel("Minuta");
		lblMinuta.setBounds(290, 278, 42, 14);
		contentPane.add(lblMinuta);

		JLabel lblOpisTerapije = new JLabel("Opis terapije:");
		lblOpisTerapije.setHorizontalAlignment(SwingConstants.RIGHT);
		lblOpisTerapije.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblOpisTerapije.setBounds(10, 307, 130, 27);
		contentPane.add(lblOpisTerapije);

		textArea = new JTextArea();
		textArea.setBounds(150, 311, 274, 156);
		contentPane.add(textArea);

		JButton btnPotvrdi = new JButton("Potvrdi");
		btnPotvrdi.addActionListener(new ActionListener() {
			int poslednjiIdTermini = Collections.max(DomZdravlja.getTermini().keySet()); // poslednji id termina

			public void actionPerformed(ActionEvent e) {
				if (napraviDatum().isBefore(LocalDateTime.now())) { // provera da li je uneti datum prosao
					JOptionPane.showMessageDialog(null, "Ne mozete da postavite datum koji je prosao!", "Greska",
							JOptionPane.ERROR_MESSAGE);
				} else if (textArea.getText().equals("")) { // provera da li je unet opis terapije
					JOptionPane.showMessageDialog(null, "Unesite opis terapije!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else if (comboBoxPacijent.getSelectedItem().equals("SLOBODAN")) { // ako je termin slobodan
					Termin noviTermin = new Termin(poslednjiIdTermini + 1, napraviDatum(), // kreiranje novog termina
							(Lekar) DomZdravlja.getTrenutnoUlogovanKorisnik(), Status.SLOBODAN, textArea.getText());
					DomZdravlja.getTermini().put(poslednjiIdTermini + 1, noviTermin); // dodavanje termina u listu termina
					LekarPanel.listaTermina.add(noviTermin); // dodavanje termina u listu termina lekara
					DomZdravlja.sacuvaj(); // cuvanje izmena
					dispose();
				} else if (comboBoxPacijent.getSelectedItem().equals("SLOBODAN") == false) { // ako je termin dodeljen pacijentu
					Termin noviTermin = new Termin(poslednjiIdTermini + 1, napraviDatum(), // kreiranje novog termina
							(Lekar) DomZdravlja.getTrenutnoUlogovanKorisnik(), Status.ZAKAZAN, textArea.getText()); // status - ZAKAZAN
					DomZdravlja.getTermini().put(poslednjiIdTermini + 1, noviTermin); // dodavanje termina u listu termina
					DomZdravlja.getZdravstvenikartonitermini().add(dobaviPacijenta().getZdravstveniKarton().getId() // dodavanje termina u zdravstveni karton pacijenta
							+ "|" + Integer.parseInt(String.valueOf(poslednjiIdTermini + 1)));
					LekarPanel.listaTermina.add(noviTermin); // dodavanje termina u listu termina lekara
					DomZdravlja.sacuvaj(); // cuvanje izmena
					dispose(); // zatvaranje prozora
				}

			}
		});
		btnPotvrdi.setBounds(160, 478, 111, 33);
		contentPane.add(btnPotvrdi);
		SwingUtilities.getRootPane(btnPotvrdi).setDefaultButton(btnPotvrdi); // Omogucava pritisak na ENTER umesto na dugme

		lblNewLabel_1 = new JLabel("Dodavanje termina");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 35));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(10, 0, 414, 44);
		contentPane.add(lblNewLabel_1);
	}

	private static LocalDateTime napraviDatum() { // pravi datum od vrednosti iz selektora datuma i vremena
		int godina = yearChooser.getYear();
		String mesec = "" + Integer.parseInt(String.valueOf(monthChooser.getMonth() + 1));
		String dan = "" + dayChooser.getDay();
		String sat = "" + spinnerSati.getValue();
		String minut = "" + spinnerMinuti.getValue();
		if (monthChooser.getMonth() + 1 < 10) { // dodavanje nula ispred broja ako je manji od 10, zbog formata datuma
			mesec = "0" + mesec;
		}
		if (dayChooser.getDay() < 10) {
			dan = "0" + dan;
		}
		if (Integer.parseInt(spinnerSati.getValue().toString()) < 10) {
			sat = "0" + sat;
		}
		if (Integer.parseInt(spinnerMinuti.getValue().toString()) < 10) {
			minut = "0" + minut;
		}
		String datum = godina + "-" + mesec + "-" + dan + "T" + sat + ":" + minut; // formatiranje datuma
		return LocalDateTime.parse(datum); // parsiranje datuma i vracanje istog
	}

	private static Pacijent dobaviPacijenta() { 
		return (Pacijent) DomZdravlja.getKorisnici()
				.get(Integer.parseInt(comboBoxPacijent.getSelectedItem().toString().split(" ")[0]));
	}

}
