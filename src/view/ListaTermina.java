package view;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import model.DomZdravlja;
import model.Status;
import model.Termin;

import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JDialog;

import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import java.time.LocalDateTime;
import java.awt.event.ActionEvent;

public class ListaTermina extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JScrollPane scrollPane;
	private JTable tabelaTermini;
	private JButton btnIzbacivanje;
	private static Termin selektovanTermin = null;

	/**
	 * Create the frame.
	 */
	public ListaTermina() {
		selektovanTermin = null;

		setTitle("Termini zdravstvenog kartona");

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 514, 514);
		setLocationRelativeTo(null);
		setModal(true);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		String[] testCol = new String[] { "ID", "Datum", "Lekar", "Status" }; // Redovi tabele
		Object[][] data = getData();

		DefaultTableModel defaultTableModel = new DefaultTableModel(data, testCol); // TableModel inicijalizuje podatke tabele

		tabelaTermini = new JTable(defaultTableModel); // TODO kad hoces da editujes, obrisi parametre iz ovog konstruktora (Sad radi normalno?)
		tabelaTermini.setDefaultEditor(Object.class, null); // Onemogucava direktno editovanje tabele
		//		table.setModel(defaultTableModel);

		//		table.setBackground(new Color(0, 0, 0));
		tabelaTermini.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				selektovanTermin = DomZdravlja.getTermini()
						.get(tabelaTermini.getValueAt(tabelaTermini.getSelectedRow(), 0)); // Setuje selektovanog entiteta na onoga ciji je ID u koloni na koju je kliknuto
				System.out.println(selektovanTermin); // Ispisuje u konzoli vrednost ćelije na koju je kliknuto

			}
		});

		addWindowFocusListener(new WindowFocusListener() {
			public void windowGainedFocus(WindowEvent e) {
				// Ovde se osvezavaju podaci u tabeli
				Object[][] newData = getData();
				defaultTableModel.setDataVector(newData, testCol); // Inicijalizuj nove podatke

				// Obavesti tabelu da su podaci izmenjeni
				defaultTableModel.fireTableDataChanged();

			}

			public void windowLostFocus(WindowEvent e) {
			}
		});
		scrollPane = new JScrollPane(tabelaTermini);

		scrollPane.setBounds(10, 11, 478, 396);

		tabelaTermini.setAutoCreateRowSorter(true);
		contentPane.add(scrollPane);

		btnIzbacivanje = new JButton("Izbaci termin iz kartona");
		btnIzbacivanje.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selektovanTermin == null) { // Sprecava korisnika da zaboravi da selektuje entitet
					JOptionPane.showMessageDialog(null, "Izaberite termin!", "Greska", JOptionPane.ERROR_MESSAGE);
				} else {
					String[] dugmad = { "Da", "Ne" };
					int PromptResult = JOptionPane.showOptionDialog(null,
							"Da li ste sigurni da zelite da izbacite ovaj termin?", "Izbacivanje",
							JOptionPane.DEFAULT_OPTION, JOptionPane.YES_NO_OPTION, null, dugmad, dugmad[1]);
					if (PromptResult == JOptionPane.YES_OPTION) {
						if (selektovanTermin.getDatum().isAfter(LocalDateTime.now())) { // Ako je termin u buducnosti, oslobodi ga
							selektovanTermin.setStatus(Status.SLOBODAN); // Postavi status termina na slobodan
						}
						AdminPanel.getSelektovanZKarton().idjeviTermina.remove( // Ukloni ID termina iz liste ID-eva termina njegovog ZKartona
								AdminPanel.getSelektovanZKarton().idjeviTermina.indexOf(selektovanTermin.getId()));
						System.out.println(DomZdravlja.getZdravstvenikartonitermini() // Izbaci ID termina iz liste ID-eva termina ZKartona u DomZdravlja
								.remove(AdminPanel.getSelektovanZKarton().getId() + "|" + selektovanTermin.getId()));
						DomZdravlja.sacuvaj(); // Sacuvaj izmene
					}

				}

			}
		});
		btnIzbacivanje.setBounds(151, 418, 186, 36);
		contentPane.add(btnIzbacivanje);

	}

	private static Object[][] getData() {
		Object[][] data = new Object[AdminPanel.getSelektovanZKarton().getIdjeviTermina().size()][4]; // Kreira se niz objekata sa brojem kolona jednakim broju korisnika, a brojem redova 3
		int i = 0; // Brojac
		for (int id : AdminPanel.getSelektovanZKarton().getIdjeviTermina()) { // Iterira kroz Hashmapu entiteta
			//			Korisnik korisnik = entry.getValue(); // Postavlja korisnika na osnovu vrednosti iz entry-a
			if (DomZdravlja.getTermini().get(id) != null) {
				data[i][0] = DomZdravlja.getTermini().get(id).getId(); // Setuje podatke za svaki red u tabeli
				data[i][1] = DomZdravlja.getTermini().get(id).getDatum();
				data[i][2] = DomZdravlja.getTermini().get(id).getLekar().getIme() + " "
						+ DomZdravlja.getTermini().get(id).getLekar().getPrezime();
				data[i][3] = DomZdravlja.getTermini().get(id).getStatus();
				i++;
			}
			// Povecava brojac
		}
		return data; // Vraca podatke
	}
}
