package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;

public class OpisTerapije extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JLabel tekst;

	// Cela klasa samo prikazuje opis terapije selektovanog termina
	public OpisTerapije() {
		setTitle("Opis terapije termina");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 500, 350);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		setLocationRelativeTo(null);

		JLabel tekst = new JLabel(AdminPanel.getSelektovanTermin().getOpis()); // Postavljanje teksta na labelu
		tekst.setFont(new Font("Tahoma", Font.PLAIN, 16));
		tekst.setVerticalAlignment(SwingConstants.TOP);
		tekst.setBounds(10, 11, 464, 289);
		contentPane.add(tekst);
	}

}
