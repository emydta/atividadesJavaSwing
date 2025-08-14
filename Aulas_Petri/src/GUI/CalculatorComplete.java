package GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.SpringLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class CalculatorComplete {

	private JFrame frame;
	private JTextField txt2;
	private JTextField txt1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CalculatorComplete window = new CalculatorComplete();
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
	public CalculatorComplete() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 232);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblN1 = new JLabel("Número 1: ");
		lblN1.setBounds(33, 20, 58, 14);
		frame.getContentPane().add(lblN1);
		
		JLabel lblN2 = new JLabel("Número 2: ");
		lblN2.setBounds(33, 68, 58, 14);
		frame.getContentPane().add(lblN2);
		
		txt2 = new JTextField();
		txt2.setBounds(116, 59, 138, 32);
		frame.getContentPane().add(txt2);
		txt2.setColumns(10);
		
		JButton btnSOMA = new JButton("SOMA");
		btnSOMA.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e ) {
				
				int n1 = Integer.parseInt(txt1.getText());
			    int n2 = Integer.parseInt(txt2.getText());
			    int soma = n1 + n2;
			    
		        JOptionPane.showMessageDialog(null, "A soma dos dois números é: "+ soma);
				
			}
		});
		btnSOMA.setBounds(294, 11, 112, 32);
		frame.getContentPane().add(btnSOMA);
		
		JButton btnSAIR = new JButton("SAIR");
		btnSAIR.setBackground(new Color(255, 0, 0));
		btnSAIR.setBounds(116, 102, 138, 43);
		frame.getContentPane().add(btnSAIR);
		btnSAIR.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				System.exit(0);
				
			}
		});
		
		txt1 = new JTextField();
		txt1.setColumns(10);
		txt1.setBounds(116, 11, 138, 32);
		frame.getContentPane().add(txt1);
		
		JButton btnsubtrai = new JButton("SUBTRAI");
		btnsubtrai.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int n11 = Integer.parseInt(txt1.getText());
			    int n22 = Integer.parseInt(txt2.getText());
			    int sub = n11 - n22;
			    
		        JOptionPane.showMessageDialog(null, "A subtração dos dois números é: "+ sub);
				
			}
		});
		btnsubtrai.setBounds(294, 59, 112, 32);
		frame.getContentPane().add(btnsubtrai);
		
		JButton btnMultiplica = new JButton("MULTIPLICA");
		btnMultiplica.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int n111 = Integer.parseInt(txt1.getText());
			    int n222 = Integer.parseInt(txt2.getText());
			    int multi = n111 * n222;
			    
		        JOptionPane.showMessageDialog(null, "A multiplicação dos dois números é: "+ multi);
				
			}
		});
		btnMultiplica.setBounds(294, 107, 112, 32);
		frame.getContentPane().add(btnMultiplica);
		
		JButton btnDivide = new JButton("DIVIDE");
		btnDivide.setBounds(294, 150, 112, 32);
		frame.getContentPane().add(btnDivide);
		btnDivide.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int valor1 = Integer.parseInt(txt1.getText());
			    int valor2 = Integer.parseInt(txt2.getText());
			    int div = valor1 / valor2;
			    
		        JOptionPane.showMessageDialog(null, "A divisão dos dois números é: "+ div);
				
			}
		});
			
		}
	}
