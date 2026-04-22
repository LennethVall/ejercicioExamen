package ventanas;

import java.awt.BorderLayout;

import java.awt.EventQueue;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import clases.Usuario;


import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class Login extends JFrame implements Serializable{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	
	private JTextField txtUsu;
	private JPasswordField jPass;
	private JButton btnAceptar;
	private JButton btnCancelar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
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
	public Login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtUsu = new JTextField();
		txtUsu.setBounds(105, 86, 174, 30);
		contentPane.add(txtUsu);
		txtUsu.setColumns(10);
		
		jPass = new JPasswordField();
		jPass.setBounds(105, 150, 174, 30);
		contentPane.add(jPass);
		
		JLabel lblNewLabel = new JLabel("Usuario:");
		lblNewLabel.setFont(new Font("Trebuchet MS", Font.PLAIN, 14));
		lblNewLabel.setBounds(27, 94, 68, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Password:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(27, 158, 68, 14);
		contentPane.add(lblNewLabel_1);
		
		btnAceptar = new JButton("Aceptar");
		btnAceptar.setBounds(50, 212, 102, 38);
		contentPane.add(btnAceptar);
		btnAceptar.addActionListener((ActionListener) this);
		
		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(257, 212, 102, 38);
		contentPane.add(btnCancelar);
		btnCancelar.addActionListener((ActionListener) this);
		
		JLabel lblNewLabel_2 = new JLabel("Introduce Usuario y conontraseña.");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_2.setBounds(71, 28, 238, 14);
		contentPane.add(lblNewLabel_2);
	}
	
	
	private void cerrar() {
		this.dispose();
		
	
	}
	private Usuario buscarUsuarioPorId(String idBuscado) {
		
		    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("clientes.dat"))) {

		        while (true) {
		            Usuario u = (Usuario) ois.readObject();
		            if (u.getId().equalsIgnoreCase(idBuscado)) {
		                return u; // encontrado
		            }
		        }

		    } catch (EOFException e) {
		        return null; // fin del archivo → no encontrado
		    } catch (Exception e) {
		        e.printStackTrace();
		        return null;
		    }
		}
		
	

	public void actionPerformed(ActionEvent e) {

	    String usuario = txtUsu.getText().trim().toLowerCase();
	    @SuppressWarnings("deprecation")
		String password = jPass.getText().trim().toLowerCase();

	    if (e.getSource() == btnCancelar) {
	        cerrar();
	        return;
	    }

	    if (e.getSource() == btnAceptar) {

	        

	             JOptionPane.showMessageDialog(
	                this,
	                "El nombre y contraeña no coinciden.",
	                "Aviso",
	                JOptionPane.WARNING_MESSAGE
	            );
	            return;
	        }

	       	
	        String idBuscado = null;
			Usuario encontrado = buscarUsuarioPorId(idBuscado);

	        if (encontrado == null) {
	            JOptionPane.showMessageDialog(
	                this,
	                "El password no es correcto introduzcalo de nuevo",
	                password, JOptionPane.ERROR_MESSAGE
	            );
	        } else {
	            // Abrir ventana de modificación con los datos del cliente
	        	AltaOferta JDialog = new AltaOferta();
	            JDialog.setVisible(true);
	        }
	    }
	}

