package GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Exercicio3 {

	private JFrame frame;
	private JTextField txt1;
	private JTextField txt2;
	private JTextField txtResult;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Exercicio3 window = new Exercicio3();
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
	public Exercicio3() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 383, 258);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Número 1:");
		lblNewLabel.setBounds(26, 11, 68, 14);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Número 2:");
		lblNewLabel_1.setBounds(26, 65, 68, 14);
		frame.getContentPane().add(lblNewLabel_1);
		
		txt1 = new JTextField();
		txt1.setBounds(104, 8, 101, 20);
		frame.getContentPane().add(txt1);
		txt1.setColumns(10);
		
		txt2 = new JTextField();
		txt2.setBounds(104, 62, 101, 20);
		frame.getContentPane().add(txt2);
		txt2.setColumns(10);
		
		JLabel lblResult = new JLabel("");
		lblResult.setBounds(26, 147, 156, 14);
		frame.getContentPane().add(lblResult);
		
		JButton btnNewButton = new JButton("SOMA");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int n1 = Integer.parseInt(txt1.getText());
			    int n2 = Integer.parseInt(txt2.getText());
			    int soma = n1 + n2;

			    lblResult.setText("O Resultado Da Soma:  ");
			    txtResult.setText(""+soma);
			}
		});
		btnNewButton.setBounds(253, 7, 101, 23);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("SUBTRAÇÃO");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int n1 = Integer.parseInt(txt1.getText());
			    int n2 = Integer.parseInt(txt2.getText());
			    int subt = n1 - n2;

			    lblResult.setText("O Resultado Da Subtração:  ");
			    txtResult.setText(""+subt);
			}
		});
		btnNewButton_1.setBounds(253, 41, 101, 23);
		frame.getContentPane().add(btnNewButton_1);
		
		JButton btnMultiplica = new JButton("MULTIPLICA");
		btnMultiplica.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int n1 = Integer.parseInt(txt1.getText());
			    int n2 = Integer.parseInt(txt2.getText());
			    int multi = n1 * n2;

			    lblResult.setText("O Resultado Da Multiplicação:  ");
			    txtResult.setText(""+multi);
			}
		});
		btnMultiplica.setBounds(253, 75, 101, 23);
		frame.getContentPane().add(btnMultiplica);
		
		JButton btnDivide = new JButton("DIVIDE");
		btnDivide.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				int n11 = Integer.parseInt(txt1.getText());
			    int n22 = Integer.parseInt(txt2.getText());
			    double sub = n11 - n22;
			    
			    lblResult.setText("O Resultado da divisão: ");
			    txtResult.setText(" "+sub);
			}
		});
		btnDivide.setBounds(253, 109, 101, 23);
		frame.getContentPane().add(btnDivide);
		
		JButton btnLimpa = new JButton("LIMPA");
		btnLimpa.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
		        txt1.setText("");
		        txt2.setText("");
		        lblResult.setText("");
		        txtResult.setText("");
				
			}
		});
		btnLimpa.setBounds(253, 143, 101, 23);
		frame.getContentPane().add(btnLimpa);
		
		JButton btnSair = new JButton("SAIR");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				System.exit(0);
				
			}
		});
		btnSair.setBackground(new Color(255, 0, 0));
		btnSair.setBounds(253, 179, 101, 37);
		frame.getContentPane().add(btnSair);
		
		txtResult = new JTextField();
		txtResult.setBounds(104, 170, 101, 37);
		frame.getContentPane().add(txtResult);
		txtResult.setColumns(10);

	}
}
