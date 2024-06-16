package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;

public class DetaljiKorisnika extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	//	public static void main(String[] args) {
	//		EventQueue.invokeLater(new Runnable() {
	//			public void run() {
	//				try {
	//					DetaljiKorisnika frame = new DetaljiKorisnika();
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
	public DetaljiKorisnika() {
		//		addWindowListener(new WindowAdapter() {  // PRVOBITNI NACIN, listener ne radi na nekim racunarima
		//			@Override
		//			public void windowOpened(WindowEvent e) {
		//				JLabel poljeZaID = new JLabel(String.valueOf(AdminPanel.getSelektovanKorisnik().getId()));
		//				poljeZaID.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaID.setBounds(116, 47, 200, 14);
		//				contentPane.add(poljeZaID);
		//
		//				JLabel poljeZaKorIme = new JLabel(AdminPanel.getSelektovanKorisnik().getKorisnickoIme());
		//				poljeZaKorIme.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaKorIme.setBounds(116, 93, 200, 14);
		//				contentPane.add(poljeZaKorIme);
		//
		//				JLabel poljeZaLozinku = new JLabel(AdminPanel.getSelektovanKorisnik().getLozinka());
		//				poljeZaLozinku.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaLozinku.setBounds(116, 139, 200, 14);
		//				contentPane.add(poljeZaLozinku);
		//
		//				JLabel poljeZaIme = new JLabel(AdminPanel.getSelektovanKorisnik().getIme());
		//				poljeZaIme.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaIme.setBounds(116, 190, 200, 14);
		//				contentPane.add(poljeZaIme);
		//
		//				JLabel poljeZaPrezime = new JLabel(AdminPanel.getSelektovanKorisnik().getPrezime());
		//				poljeZaPrezime.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaPrezime.setBounds(116, 235, 200, 14);
		//				contentPane.add(poljeZaPrezime);
		//
		//				JLabel poljeZaJmbg = new JLabel(AdminPanel.getSelektovanKorisnik().getJMBG());
		//				poljeZaJmbg.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaJmbg.setBounds(116, 283, 200, 14);
		//				contentPane.add(poljeZaJmbg);
		//
		//				JLabel poljeZaPol = new JLabel(String.valueOf(AdminPanel.getSelektovanKorisnik().getPol()));
		//				poljeZaPol.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaPol.setBounds(116, 332, 200, 14);
		//				contentPane.add(poljeZaPol);
		//
		//				JLabel poljeZaAdresu = new JLabel(AdminPanel.getSelektovanKorisnik().getAdresa());
		//				poljeZaAdresu.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaAdresu.setBounds(116, 382, 200, 14);
		//				contentPane.add(poljeZaAdresu);
		//
		//				JLabel poljeZaBroj = new JLabel(AdminPanel.getSelektovanKorisnik().getBroj());
		//				poljeZaBroj.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaBroj.setBounds(116, 429, 200, 14);
		//				contentPane.add(poljeZaBroj);
		//
		//				JLabel poljeZaUlogu = new JLabel(String.valueOf(AdminPanel.getSelektovanKorisnik().getUloga()));
		//				poljeZaUlogu.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaUlogu.setBounds(116, 478, 200, 14);
		//				contentPane.add(poljeZaUlogu);
		//
		//				JLabel poljeZaDatum = new JLabel(String.valueOf(AdminPanel.getSelektovanKorisnik().getDatumRegistracije()));
		//				poljeZaDatum.setHorizontalAlignment(SwingConstants.CENTER);
		//				poljeZaDatum.setBounds(116, 530, 200, 14);
		//				contentPane.add(poljeZaDatum);
		//			}
		//		});
		setTitle("Detalji korisnika");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 592);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel labelaID = new JLabel("ID");
		labelaID.setFont(new Font("Tahoma", Font.BOLD, 20));
		labelaID.setHorizontalAlignment(SwingConstants.CENTER);
		labelaID.setBounds(126, 11, 175, 37);
		contentPane.add(labelaID);

		JLabel lblKorisnickoIme = new JLabel("Korisnicko ime");
		lblKorisnickoIme.setHorizontalAlignment(SwingConstants.CENTER);
		lblKorisnickoIme.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblKorisnickoIme.setBounds(126, 59, 175, 37);
		contentPane.add(lblKorisnickoIme);

		JLabel lblLozinka = new JLabel("Lozinka");
		lblLozinka.setHorizontalAlignment(SwingConstants.CENTER);
		lblLozinka.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblLozinka.setBounds(126, 107, 175, 37);
		contentPane.add(lblLozinka);

		JLabel lblIme = new JLabel("Ime");
		lblIme.setHorizontalAlignment(SwingConstants.CENTER);
		lblIme.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblIme.setBounds(126, 155, 175, 37);
		contentPane.add(lblIme);

		JLabel lblPrezime = new JLabel("Prezime");
		lblPrezime.setHorizontalAlignment(SwingConstants.CENTER);
		lblPrezime.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblPrezime.setBounds(126, 203, 175, 37);
		contentPane.add(lblPrezime);

		JLabel lblJmbg = new JLabel("JMBG");
		lblJmbg.setHorizontalAlignment(SwingConstants.CENTER);
		lblJmbg.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblJmbg.setBounds(126, 251, 175, 37);
		contentPane.add(lblJmbg);

		JLabel lblPol = new JLabel("Pol");
		lblPol.setHorizontalAlignment(SwingConstants.CENTER);
		lblPol.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblPol.setBounds(126, 299, 175, 37);
		contentPane.add(lblPol);

		JLabel lblAdresa = new JLabel("Adresa");
		lblAdresa.setHorizontalAlignment(SwingConstants.CENTER);
		lblAdresa.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblAdresa.setBounds(126, 347, 175, 37);
		contentPane.add(lblAdresa);

		JLabel lblBrojTelefona = new JLabel("Broj telefona");
		lblBrojTelefona.setHorizontalAlignment(SwingConstants.CENTER);
		lblBrojTelefona.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblBrojTelefona.setBounds(126, 395, 175, 37);
		contentPane.add(lblBrojTelefona);

		JLabel lblUloga = new JLabel("Uloga");
		lblUloga.setHorizontalAlignment(SwingConstants.CENTER);
		lblUloga.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblUloga.setBounds(126, 443, 175, 37);
		contentPane.add(lblUloga);

		JLabel lblDatumRegistracije = new JLabel("Datum registracije");
		lblDatumRegistracije.setHorizontalAlignment(SwingConstants.CENTER);
		lblDatumRegistracije.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblDatumRegistracije.setBounds(116, 491, 200, 37);
		contentPane.add(lblDatumRegistracije);

		JLabel poljeZaID = new JLabel(String.valueOf(AdminPanel.getSelektovanKorisnik().getId()));
		poljeZaID.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaID.setBounds(116, 47, 200, 14);
		contentPane.add(poljeZaID);

		JLabel poljeZaKorIme = new JLabel(AdminPanel.getSelektovanKorisnik().getKorisnickoIme());
		poljeZaKorIme.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaKorIme.setBounds(116, 93, 200, 14);
		contentPane.add(poljeZaKorIme);

		JLabel poljeZaLozinku = new JLabel(AdminPanel.getSelektovanKorisnik().getLozinka());
		poljeZaLozinku.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaLozinku.setBounds(116, 139, 200, 14);
		contentPane.add(poljeZaLozinku);

		JLabel poljeZaIme = new JLabel(AdminPanel.getSelektovanKorisnik().getIme());
		poljeZaIme.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaIme.setBounds(116, 190, 200, 14);
		contentPane.add(poljeZaIme);

		JLabel poljeZaPrezime = new JLabel(AdminPanel.getSelektovanKorisnik().getPrezime());
		poljeZaPrezime.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaPrezime.setBounds(116, 235, 200, 14);
		contentPane.add(poljeZaPrezime);

		JLabel poljeZaJmbg = new JLabel(AdminPanel.getSelektovanKorisnik().getJMBG());
		poljeZaJmbg.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaJmbg.setBounds(116, 283, 200, 14);
		contentPane.add(poljeZaJmbg);

		JLabel poljeZaPol = new JLabel(String.valueOf(AdminPanel.getSelektovanKorisnik().getPol()));
		poljeZaPol.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaPol.setBounds(116, 332, 200, 14);
		contentPane.add(poljeZaPol);

		JLabel poljeZaAdresu = new JLabel(AdminPanel.getSelektovanKorisnik().getAdresa());
		poljeZaAdresu.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaAdresu.setBounds(116, 382, 200, 14);
		contentPane.add(poljeZaAdresu);

		JLabel poljeZaBroj = new JLabel(AdminPanel.getSelektovanKorisnik().getBroj());
		poljeZaBroj.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaBroj.setBounds(116, 429, 200, 14);
		contentPane.add(poljeZaBroj);

		JLabel poljeZaUlogu = new JLabel(String.valueOf(AdminPanel.getSelektovanKorisnik().getUloga()));
		poljeZaUlogu.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaUlogu.setBounds(116, 478, 200, 14);
		contentPane.add(poljeZaUlogu);

		JLabel poljeZaDatum = new JLabel(String.valueOf(AdminPanel.getSelektovanKorisnik().getDatumRegistracije()));
		poljeZaDatum.setHorizontalAlignment(SwingConstants.CENTER);
		poljeZaDatum.setBounds(116, 530, 200, 14);
		contentPane.add(poljeZaDatum);

	}
}
