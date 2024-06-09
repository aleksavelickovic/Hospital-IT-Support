package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.DomZdravlja;
import model.Korisnik;
import model.Uloga;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.ComboBoxModel;

public class IzmenaTermina extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;


	/**
	 * Create the frame.
	 */
	public IzmenaTermina() {
		
		List<String> lekari = new ArrayList<String>();
		
		for(Korisnik korisnik : DomZdravlja.getKorisnici().values()) {
			if(korisnik.getUloga().compareTo(Uloga.LEKAR) == 0) {
				lekari.add(korisnik.getIme() + " " + korisnik.getPrezime());
			}
		}
		
		setTitle("Izmena termina");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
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
		
			
		JComboBox<Object> comboBoxLekar = new JComboBox<Object>(new DefaultComboBoxModel<>(lekari.toArray(new String[0])));
		comboBoxLekar.setBounds(150, 16, 156, 22);
		comboBoxLekar.setSelectedIndex(lekari.indexOf(AdminPanel.getSelektovanTermin().getLekar().getIme() + " " + AdminPanel.getSelektovanTermin().getLekar().getPrezime()));
		contentPane.add(comboBoxLekar);
		
		JLabel lblStatus = new JLabel("Status:");
		lblStatus.setHorizontalAlignment(SwingConstants.RIGHT);
		lblStatus.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblStatus.setBounds(10, 49, 130, 27);
		contentPane.add(lblStatus);
		
		JComboBox<Object> comboBoxStatus = new JComboBox<Object>(new DefaultComboBoxModel<Object>(new String[] {"SLOBODAN", "ZAKAZAN", "OTKAZAN"}));
		comboBoxStatus.setSelectedIndex(AdminPanel.getSelektovanTermin().getStatus().ordinal());
		comboBoxStatus.setBounds(150, 54, 156, 22);
		contentPane.add(comboBoxStatus);
	}
	
	
}
