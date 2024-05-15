package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.Admin;
import model.DomZdravlja;
import model.Pol;
import model.Uloga;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.awt.event.ActionEvent;

public class DodavanjeKorisnika extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField korImeField;
	private JTextField LozinkaField;
	private JTextField ImeField;
	private JTextField PrezimeField;
	private JTextField JmbgField;
	private JTextField PolField;
	private JTextField AdresaField;
	private JTextField BrojTelefonaField;
	private JTextField UlogaField;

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
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Korisnicko ime:");
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setBounds(44, 38, 86, 23);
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

		PolField = new JTextField();
		PolField.setColumns(10);
		PolField.setBounds(140, 209, 284, 20);
		contentPane.add(PolField);

		AdresaField = new JTextField();
		AdresaField.setColumns(10);
		AdresaField.setBounds(140, 243, 284, 20);
		contentPane.add(AdresaField);

		BrojTelefonaField = new JTextField();
		BrojTelefonaField.setColumns(10);
		BrojTelefonaField.setBounds(140, 277, 284, 20);
		contentPane.add(BrojTelefonaField);

		UlogaField = new JTextField();
		UlogaField.setColumns(10);
		UlogaField.setBounds(140, 311, 284, 20);
		contentPane.add(UlogaField);

		JButton btnNewButton = new JButton("Dodaj");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int poslednjiId = Collections.max(DomZdravlja.getKorisnici().keySet());
				LocalDateTime now = LocalDateTime.now();
//				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm");
//				String DatumIVremeString = now.format(formatter);
//				LocalDateTime DatumIVreme = LocalDateTime.parse(DatumIVremeString, formatter);

				if (Uloga.values()[Integer.parseInt(UlogaField.getText())].compareTo(Uloga.ADMIN) == 0) {
					Admin admin = new Admin(poslednjiId + 1, korImeField.getText(), LozinkaField.getText(),
							ImeField.getText(), PrezimeField.getText(), JmbgField.getText(),
							Pol.valueOf(PolField.getText()), AdresaField.getText(), BrojTelefonaField.getText(),
							Uloga.ADMIN, now);
					DomZdravlja.getKorisnici().put(poslednjiId + 1, admin);
					DomZdravlja.sacuvajKorisnikaTest(admin);
					System.out.println(DomZdravlja.getKorisnici());
					DodavanjeKorisnika.this.dispose();
				}

			}
		});
		btnNewButton.setBounds(162, 354, 89, 23);
		contentPane.add(btnNewButton);
	}

}
