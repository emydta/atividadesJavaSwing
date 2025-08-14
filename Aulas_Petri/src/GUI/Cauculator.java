package GUI;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.Color;

public class Cauculator {

	private JFrame frame;
	private JTextField txtN1;
	private JTextField txtN2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Cauculator window = new Cauculator();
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
	public Cauculator() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblN1 = new JLabel("Número 1: ");
		lblN1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblN1.setBounds(110, 82, 106, 14);
		frame.getContentPane().add(lblN1);
		
		txtN1 = new JTextField();
		txtN1.setBounds(213, 77, 116, 26);
		frame.getContentPane().add(txtN1);
		txtN1.setColumns(10);
		
		JLabel lblN2 = new JLabel("Número 2: ");
		lblN2.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblN2.setBounds(110, 139, 106, 14);
		frame.getContentPane().add(lblN2);
		
		txtN2 = new JTextField();
		txtN2.setColumns(10);
		txtN2.setBounds(213, 134, 116, 26);
		frame.getContentPane().add(txtN2);
		
		JButton btnCalculo = new JButton("Calcular");
		btnCalculo.setBackground(new Color(210, 211, 215));
		btnCalculo.setBounds(229, 183, 78, 14);
		frame.getContentPane().add(btnCalculo);
		

		
		btnCalculo.addActionListener(e -> {
			
			int n1 = Integer.parseInt(txtN1.getText());
		    int n2 = Integer.parseInt(txtN2.getText());
		    int soma = n1 + n2;
		    
	        JOptionPane.showMessageDialog(null, "A soma dos dois números é: "+ soma);
		}
	);
		
		
	}
}
