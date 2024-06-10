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
import java.awt.Font;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.ComboBoxModel;
import com.toedter.calendar.JDateChooser;
import com.toedter.calendar.JDayChooser;
import com.toedter.calendar.JMonthChooser;
import com.toedter.calendar.JYearChooser;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import com.toedter.calendar.JCalendar;

public class IzmenaTermina extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static JMonthChooser monthChooser;
	private static JDayChooser dayChooser;
	private static JYearChooser yearChooser;

	/**
	 * Create the frame.
	 */
	public IzmenaTermina() {

		List<String> lekari = new ArrayList<String>();
		;

		for (Korisnik korisnik : DomZdravlja.getKorisnici().values()) {
			if (korisnik.getUloga().compareTo(Uloga.LEKAR) == 0) {
				lekari.add(korisnik.getIme() + " " + korisnik.getPrezime());
			}
		}

		setTitle("Izmena termina");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 361);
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
		comboBoxLekar.setSelectedIndex(lekari.indexOf(AdminPanel.getSelektovanTermin().getLekar().getIme() + " "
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
		monthChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(monthChooser);

		dayChooser = new JDayChooser();
		dayChooser.setBounds(150, 125, 182, 133);
		dayChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(dayChooser);

		yearChooser = new JYearChooser();
		yearChooser.setBounds(284, 94, 48, 20);
		yearChooser.setLocale(new Locale("sr", "RS"));
		contentPane.add(yearChooser);

		JButton btnPotvrdi = new JButton("Potvrdi");
		btnPotvrdi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String datum = napraviDatum();
				JOptionPane.showMessageDialog(null, datum, "Datum", JOptionPane.INFORMATION_MESSAGE);
			}
		});
		btnPotvrdi.setBounds(163, 288, 89, 23);
		contentPane.add(btnPotvrdi);

	}

	private static String napraviDatum() {
		int godina = yearChooser.getYear();
		String mesec = "" + Integer.parseInt(String.valueOf(monthChooser.getMonth() + 1));
		String dan = "" + dayChooser.getDay();
		if (monthChooser.getMonth() + 1 < 10) {
			mesec = "0" + mesec;
		}
		if (dayChooser.getDay() < 10) {
			dan = "0" + dan;
		}
		String datum = godina + "-" + mesec + "-" + dan;
		return datum;
	}

}
