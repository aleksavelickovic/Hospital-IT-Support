package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.DomZdravlja;
import model.Korisnik;
import model.Lekar;
import model.Uloga;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.Font;
import java.time.LocalDateTime;
import java.util.ArrayList;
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

public class IzmenaTermina extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static JMonthChooser monthChooser;
	private static JDayChooser dayChooser;
	private static JYearChooser yearChooser;
	private static JSpinner spinnerSati;
	private static JSpinner spinnerMinuti;
	private static JTextArea textArea;

	/**
	 * Create the frame.
	 */
	public IzmenaTermina() {

		List<String> lekari = new ArrayList<String>(); // lista lekara za combobox

		for (Korisnik korisnik : DomZdravlja.getKorisnici().values()) {
			if (korisnik.getUloga().compareTo(Uloga.LEKAR) == 0) { // ako je korisnik lekar
				lekari.add(korisnik.getId() + " " + korisnik.getIme() + " " + korisnik.getPrezime()); // dodaj ga u listu
			}
		}

		// izvlacenje informacija o datumu i vremenu, zbog formatiranja
		String infoOGodini = AdminPanel.getSelektovanTermin().getDatum().toString().substring(0, 4); // izvlacenje godine
		String infoOMesecu = AdminPanel.getSelektovanTermin().getDatum().toString().substring(5, 7); // izvlacenje meseca
		String infoODanu = AdminPanel.getSelektovanTermin().getDatum().toString().substring(8, 10); // izvlacenje dana
		String infoOSatu = AdminPanel.getSelektovanTermin().getDatum().toString().substring(11, 13); // izvlacenje sata
		String infoOMinutu = AdminPanel.getSelektovanTermin().getDatum().toString().substring(14, 16); // izvlacenje minuta
		//System.out.println(infoOSatu);
		//System.out.println(infoOMinutu);

		setTitle("Izmena termina");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 561);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblLekar = new JLabel("Lekar:");
		lblLekar.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblLekar.setHorizontalAlignment(SwingConstants.RIGHT);
		lblLekar.setBounds(10, 11, 130, 27);
		contentPane.add(lblLekar);

		JComboBox<Object> comboBoxLekar = new JComboBox<Object>(
				new DefaultComboBoxModel<>(lekari.toArray(new String[0])));
		comboBoxLekar.setBounds(150, 16, 156, 22);
		comboBoxLekar.setSelectedIndex(lekari.indexOf(AdminPanel.getSelektovanTermin().getLekar().getId() + " "
				+ AdminPanel.getSelektovanTermin().getLekar().getIme() + " "
				+ AdminPanel.getSelektovanTermin().getLekar().getPrezime()));
		contentPane.add(comboBoxLekar);

		JLabel lblStatus = new JLabel("Status:");
		lblStatus.setHorizontalAlignment(SwingConstants.RIGHT);
		lblStatus.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblStatus.setBounds(10, 49, 130, 27);
		contentPane.add(lblStatus);

		JComboBox<Object> comboBoxStatus = new JComboBox<Object>(
				new DefaultComboBoxModel<Object>(new String[] { "SLOBODAN", "ZAKAZAN", "OTKAZAN" }));
		comboBoxStatus.setSelectedIndex(AdminPanel.getSelektovanTermin().getStatus().ordinal());
		comboBoxStatus.setBounds(150, 54, 156, 22);
		contentPane.add(comboBoxStatus);

		JLabel lblDatum = new JLabel("Datum:");
		lblDatum.setHorizontalAlignment(SwingConstants.RIGHT);
		lblDatum.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblDatum.setBounds(10, 87, 130, 27);
		contentPane.add(lblDatum);

		monthChooser = new JMonthChooser();
		monthChooser.setBounds(150, 94, 124, 20);
		monthChooser.setLocale(new Locale("sr", "RS")); // postavljanje lokalizacije
		monthChooser.setMonth(Integer.parseInt(infoOMesecu) - 1); // postavljanje meseca na vrednost izabranog termina
		contentPane.add(monthChooser);

		dayChooser = new JDayChooser();
		dayChooser.setBounds(150, 125, 182, 133);
		dayChooser.setLocale(new Locale("sr", "RS")); // postavljanje lokalizacije
		dayChooser.setDay(Integer.parseInt(infoODanu)); // postavljanje dana na vrednost izabranog termina
		contentPane.add(dayChooser);

		yearChooser = new JYearChooser();
		yearChooser.setBounds(284, 94, 48, 20);
		yearChooser.setLocale(new Locale("sr", "RS")); // postavljanje lokalizacije
		yearChooser.setYear(Integer.parseInt(infoOGodini)); // postavljanje godine na vrednost izabranog termina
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
		spinnerSati.setValue(Integer.parseInt(infoOSatu)); // postavljanje sata na vrednost izabranog termina
		contentPane.add(spinnerSati);

		JLabel lblNewLabel = new JLabel("Sati");
		lblNewLabel.setBounds(202, 278, 26, 14);
		contentPane.add(lblNewLabel);

		spinnerMinuti = new JSpinner();
		spinnerMinuti.setModel(new SpinnerNumberModel(0, 0, 59, 1));
		spinnerMinuti.setBounds(238, 275, 48, 20);
		spinnerMinuti.setValue(Integer.parseInt(infoOMinutu)); // postavljanje minuta na vrednost izabranog termina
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
		textArea.setText(AdminPanel.getSelektovanTermin().getOpis()); // postavljanje opisa na vrednost izabranog termina
		contentPane.add(textArea);

		JButton btnPotvrdi = new JButton("Potvrdi");
		btnPotvrdi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (napraviDatum().isBefore(LocalDateTime.now())) { // ako je datum pre trenutnog, isti se ne moze postaviti
					JOptionPane.showMessageDialog(null, "Ne mozete da postavite datum koji je prosao!", "Greska",
							JOptionPane.ERROR_MESSAGE);
				} else { // ako je datum u buducnosti, postavljaju se vrednosti
					AdminPanel.getSelektovanTermin().setLekar((Lekar) DomZdravlja.getKorisnici()
							.get(Integer.parseInt(comboBoxLekar.getSelectedItem().toString().split(" ")[0])));
					AdminPanel.getSelektovanTermin()
							.setStatus(model.Status.valueOf((String) comboBoxStatus.getSelectedItem()));
					AdminPanel.getSelektovanTermin().setOpis(textArea.getText());
					AdminPanel.getSelektovanTermin().setDatum(napraviDatum());
					DomZdravlja.sacuvaj(); // cuvanje izmena
					dispose(); // zatvaranje prozora
				}

			}
		});
		btnPotvrdi.setBounds(160, 478, 111, 33);
		contentPane.add(btnPotvrdi);
		SwingUtilities.getRootPane(btnPotvrdi).setDefaultButton(btnPotvrdi);
	}

	private static LocalDateTime napraviDatum() { // metoda za kreiranje datuma
		int godina = yearChooser.getYear();
		String mesec = "" + Integer.parseInt(String.valueOf(monthChooser.getMonth() + 1));
		String dan = "" + dayChooser.getDay();
		String sat = "" + spinnerSati.getValue();
		String minut = "" + spinnerMinuti.getValue();
		if (monthChooser.getMonth() + 1 < 10) {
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
		String datum = godina + "-" + mesec + "-" + dan + "T" + sat + ":" + minut;
		return LocalDateTime.parse(datum);
	}
}
