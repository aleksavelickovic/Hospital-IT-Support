package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.DomZdravlja;
import model.Korisnik;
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

public class IzmenaTerminaLekar extends JFrame {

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
	public IzmenaTerminaLekar() {

		List<String> lekari = new ArrayList<String>();

		for (Korisnik korisnik : DomZdravlja.getKorisnici().values()) {
			if (korisnik.getUloga().compareTo(Uloga.LEKAR) == 0) {
				lekari.add(korisnik.getId() + " " + korisnik.getIme() + " " + korisnik.getPrezime());
			}
		}

		String infoOGodini = LekarPanel.getSelektovanTermin().getDatum().toString().substring(0, 4);
		String infoOMesecu = LekarPanel.getSelektovanTermin().getDatum().toString().substring(5, 7);
		String infoODanu = LekarPanel.getSelektovanTermin().getDatum().toString().substring(8, 10);
		String infoOSatu = LekarPanel.getSelektovanTermin().getDatum().toString().substring(11, 13);
		String infoOMinutu = LekarPanel.getSelektovanTermin().getDatum().toString().substring(14, 16);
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

		JLabel lblStatus = new JLabel("Status:");
		lblStatus.setHorizontalAlignment(SwingConstants.RIGHT);
		lblStatus.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblStatus.setBounds(10, 49, 130, 27);
		contentPane.add(lblStatus);

		JComboBox<Object> comboBoxStatus = new JComboBox<Object>(
				new DefaultComboBoxModel<Object>(new String[] { "SLOBODAN", "ZAKAZAN", "OTKAZAN" }));
		comboBoxStatus.setSelectedIndex(LekarPanel.getSelektovanTermin().getStatus().ordinal());
		comboBoxStatus.setBounds(150, 54, 156, 22);
		contentPane.add(comboBoxStatus);

		JLabel lblDatum = new JLabel("Datum:");
		lblDatum.setHorizontalAlignment(SwingConstants.RIGHT);
		lblDatum.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblDatum.setBounds(10, 87, 130, 27);
		contentPane.add(lblDatum);

		monthChooser = new JMonthChooser();
		monthChooser.setBounds(150, 94, 124, 20);
		monthChooser.setLocale(new Locale("sr", "RS"));
		monthChooser.setMonth(Integer.parseInt(infoOMesecu) - 1);
		contentPane.add(monthChooser);

		dayChooser = new JDayChooser();
		dayChooser.setBounds(150, 125, 182, 133);
		dayChooser.setLocale(new Locale("sr", "RS"));
		dayChooser.setDay(Integer.parseInt(infoODanu));
		contentPane.add(dayChooser);

		yearChooser = new JYearChooser();
		yearChooser.setBounds(284, 94, 48, 20);
		yearChooser.setLocale(new Locale("sr", "RS"));
		yearChooser.setYear(Integer.parseInt(infoOGodini));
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
		spinnerSati.setValue(Integer.parseInt(infoOSatu));
		contentPane.add(spinnerSati);

		JLabel lblNewLabel = new JLabel("Sati");
		lblNewLabel.setBounds(202, 278, 26, 14);
		contentPane.add(lblNewLabel);

		spinnerMinuti = new JSpinner();
		spinnerMinuti.setModel(new SpinnerNumberModel(0, 0, 59, 1));
		spinnerMinuti.setBounds(238, 275, 48, 20);
		spinnerMinuti.setValue(Integer.parseInt(infoOMinutu));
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
		textArea.setText(LekarPanel.getSelektovanTermin().getOpis());
		contentPane.add(textArea);

		JButton btnPotvrdi = new JButton("Potvrdi");
		btnPotvrdi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (napraviDatum().isBefore(LocalDateTime.now())) {
					JOptionPane.showMessageDialog(null, "Ne mozete da postavite datum koji je prosao!", "Greska",
							JOptionPane.ERROR_MESSAGE);
				} else {
					LekarPanel.getSelektovanTermin()
					.setStatus(model.Status.valueOf((String) comboBoxStatus.getSelectedItem()));
					LekarPanel.getSelektovanTermin().setOpis(textArea.getText());
					LekarPanel.getSelektovanTermin().setDatum(napraviDatum());
					DomZdravlja.sacuvaj();
					dispose();
				}
				
			}
		});
		btnPotvrdi.setBounds(160, 478, 111, 33);
		contentPane.add(btnPotvrdi);
		SwingUtilities.getRootPane(btnPotvrdi).setDefaultButton(btnPotvrdi);
		
		JLabel lblNewLabel_1 = new JLabel("Izmena termina");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 35));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(10, 11, 414, 32);
		contentPane.add(lblNewLabel_1);
	}

	private static LocalDateTime napraviDatum() {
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
