package ui;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import model.DomZdravlja;
import javax.swing.JTable;
import java.awt.Color;

public class GlavniProzor extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JScrollPane scrollPane;
	private JTable table_1;
	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					GlavniProzor frame = new GlavniProzor();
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
	public GlavniProzor() {
		setTitle("Dom Zdravlja");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

		addWindowListener((WindowListener) new WindowAdapter() { // Moj nacin TODO objasi kako tacno radi
			@Override
			public void windowClosing(WindowEvent we) {
				String[] dugmad = { "Da", "Ne" };
				int PromptResult = JOptionPane.showOptionDialog(null,
						"Da li ste sigurni da zelite da zatvorite aplikaciju?", "Izlazak", JOptionPane.DEFAULT_OPTION,
						JOptionPane.YES_NO_OPTION, null, dugmad, dugmad[1]);
				if (PromptResult == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
			}
		});

		setBounds(100, 100, 1244, 565);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		String[] col = new String[] { "id", "korisnickoIme", "lozinka", "Ime", "Prezime", "JMBG", "Pol", "Adresa",
				"Broj", "Uloga", "Datum registracije" };
		Object[][] data = getData();

		table = new JTable(data, col);  //TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora
//		table.setBackground(new Color(0, 0, 0));
		scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 11, 1208, 504);
		table.addMouseListener(new MouseListener() {  // Ispisuje u konzoli vrednost ćelije na koju je kliknuto
	        @Override
	        public void mouseReleased(MouseEvent e) {
	        }
	        @Override
	        public void mousePressed(MouseEvent e) {
	            String selectedCellValue = (String) table.getValueAt(table.getSelectedRow() , table.getSelectedColumn());
	            System.out.println(selectedCellValue);
	        }
	        @Override
	        public void mouseExited(MouseEvent e) {
	        }
	        @Override
	        public void mouseEntered(MouseEvent e) {
	        }
	        @Override
	        public void mouseClicked(MouseEvent e) {
	        }
	    });
		contentPane.add(scrollPane);

	}

	public static Object[][] getData() {
		int n = DomZdravlja.getKorisnici().get(1).toString().split(",").length;
		Object[][] data = new Object[DomZdravlja.getKorisnici().size()][n];
		for (int i = 0; i < DomZdravlja.getKorisnici().size(); i++) {
			data[i] = DomZdravlja.getKorisnici().get(i + 1).toString().split(",");
		}
		return data;
	}

}
