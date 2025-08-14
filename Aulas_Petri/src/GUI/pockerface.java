package GUI;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.ImageIcon;

public class pockerface {

	private JFrame frmFRAME;
	private JTextField txtMarca;
	private JButton btnLimpar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					pockerface window = new pockerface();
					window.frmFRAME.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public pockerface() {
		initialize();
		
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmFRAME = new JFrame();
		frmFRAME.setBounds(100, 100, 445, 225);
		frmFRAME.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmFRAME.getContentPane().setLayout(null);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"---", "gol", "palio", "corsa", "fusion", "amg g 63"}));
		comboBox.setToolTipText("dvsf");
		comboBox.setEditable(true);
		comboBox.setBounds(101, 25, 225, 22);
		frmFRAME.getContentPane().add(comboBox);
		
		JButton btnNewButton = new JButton("Select");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if (comboBox.getSelectedItem() == "gol") {
					txtMarca.setText("Volkswagem");	
				}
				else if (comboBox.getSelectedItem() == "palio") {
					txtMarca.setText("Fiat");	
				}
				else if (comboBox.getSelectedItem() == "corsa") {
					txtMarca.setText("Chevrolet");	
				}
				else if (comboBox.getSelectedItem() == "fusion") {
					txtMarca.setText("Ford");	
				}
				else if (comboBox.getSelectedItem() == "amg g 63") {
					txtMarca.setText("Mercedes Benz");
				}
			}
		});
		
		
		btnNewButton.setBounds(101, 98, 108, 23);
		frmFRAME.getContentPane().add(btnNewButton);
		
		txtMarca = new JTextField();
		txtMarca.setBounds(101, 67, 225, 20);
		frmFRAME.getContentPane().add(txtMarca);
		txtMarca.setColumns(10);
		
		btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				txtMarca.setText("");
				
			}
		});
		btnLimpar.setBounds(219, 98, 107, 23);
		frmFRAME.getContentPane().add(btnLimpar);
		
		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				System.exit(0);
				
			}
		});
		btnSair.setActionCommand("Limpar");
		btnSair.setBounds(160, 132, 107, 23);
		frmFRAME.getContentPane().add(btnSair);
		
		JLabel lblNewLabel = new JLabel("Modelo:");
		lblNewLabel.setBounds(101, 11, 46, 14);
		frmFRAME.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Montadora:");
		lblNewLabel_1.setBounds(101, 54, 67, 14);
		frmFRAME.getContentPane().add(lblNewLabel_1);
		

	}
}
