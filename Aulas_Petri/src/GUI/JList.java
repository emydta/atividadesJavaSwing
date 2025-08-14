package GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

import java.awt.Color;
import javax.swing.AbstractListModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.Iterator;
import java.awt.event.ActionEvent;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;

public class JList {

	private JFrame frame;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private final ButtonGroup buttonGroup_1 = new ButtonGroup();
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JList window = new JList();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public JList() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 815, 702);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new SoftBevelBorder(BevelBorder.LOWERED, null, null, null, null));
		panel.setBounds(0, 0, 671, 289);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		javax.swing.JList jlist1 = new javax.swing.JList();
		jlist1.setBounds(402, 41, 259, 182);
		panel.add(jlist1);
		
		javax.swing.JList jlist = new javax.swing.JList();
		jlist.setBounds(10, 41, 263, 182);
		panel.add(jlist);
		jlist.setModel(new AbstractListModel() {
			String[] values = new String[] {"maquiagens", "vinho", "high heels", "vermelho ", "pantera ", "bolsas", "mercedes", "night in new york", "international music ", "carros ", "perfumes importados ", " "};
			public int getSize() {
				return values.length;
			}
			public Object getElementAt(int index) {
				return values[index];
			}
		});
		jlist.setBackground(new Color(128, 0, 0));
		
		JButton btnNewButton = new JButton("confirmar");
		btnNewButton.setBounds(291, 100, 89, 23);
		panel.add(btnNewButton);
		
		JRadioButton rdPraia = new JRadioButton("Manhã");
		rdPraia.setBounds(287, 130, 109, 23);
		panel.add(rdPraia);
		
		JRadioButton rdbtnNewRadioButton_1 = new JRadioButton("Tarde");
		rdbtnNewRadioButton_1.setBounds(287, 151, 109, 23);
		panel.add(rdbtnNewRadioButton_1);
		
		JRadioButton rdbtnNewRadioButton_2 = new JRadioButton("Noite");
		rdbtnNewRadioButton_2.setBounds(287, 174, 109, 23);
		panel.add(rdbtnNewRadioButton_2);
		
		JRadioButton rdPraia1 = new JRadioButton("Praia");
		rdPraia1.setBounds(10, 259, 109, 23);
		panel.add(rdPraia1);
		
		JRadioButton rdCampo = new JRadioButton("Campo");
		rdCampo.setBounds(164, 259, 109, 23);
		panel.add(rdCampo);
		
		JButton btnSelect = new JButton("Selecione");
		btnSelect.setBounds(307, 259, 89, 23);
		panel.add(btnSelect);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 298, 578, 107);
		frame.getContentPane().add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{"", null, null, null, null, null, null},
				{null, null, null, null, null, null, null},
				{null, null, null, null, null, null, null},
				{null, null, null, null, null, null, null},
				{null, null, null, null, null, null, null},
			},
			new String[] {
				"Segunda", "Ter\u00E7a", "Quarta", "Quinta", "Sexta", "S\u00E1bado", "Domingo"
			}
		) {
			Class[] columnTypes = new Class[] {
				String.class, String.class, String.class, Object.class, String.class, String.class, String.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});

		btnSelect.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if (rdPraia1.isSelected() == true ) {
					JOptionPane.showMessageDialog(null, "A praia foi selecionada!");
				}
				if (rdCampo.isSelected() == true) {
					JOptionPane.showMessageDialog(null, "O campo foi selecionado!");
				}
				
			}
		});
	}
}
