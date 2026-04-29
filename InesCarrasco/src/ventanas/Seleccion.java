package ventanas;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import clases.Usuario;
import clases.Servicio;

public class Seleccion extends JFrame implements ActionListener{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnAceptar;
	private JScrollPane scrUsuario;
	private JScrollPane scrServicio;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Seleccion frame = new Seleccion();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Seleccion() {
		
		setTitle("Seleccionar Usuario y Servicios");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Usuarios");
		lblNewLabel.setBounds(33, 13, 46, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Servicios");
		lblNewLabel_1.setBounds(247, 13, 46, 14);
		contentPane.add(lblNewLabel_1);
		
		btnAceptar = new JButton("Aceptar");
		btnAceptar .setBounds(192, 238, 89, 23);
		contentPane.add(btnAceptar);
		btnAceptar.addActionListener((ActionListener) this);
		
		scrUsuario = new JScrollPane();
		scrUsuario.setBounds(33, 56, 153, 166);
		contentPane.add(scrUsuario);
				
		scrServicio = new JScrollPane();
		scrServicio.setBounds(231, 55, 139, 167);
		contentPane.add(scrServicio);
		
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == btnAceptar) {
			
			Configuracion c = new Configuracion();
			
		}
		
		}
	}

