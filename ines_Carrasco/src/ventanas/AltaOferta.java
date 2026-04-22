package ventanas;

import java.awt.BorderLayout;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

public class AltaOferta extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	
	private JButton btnAlta;
	private JButton btnBaja;
	private JButton btnMod;
	private JButton btnOk;
	private JButton btnCancel;
	private JTextField txtId;
	private JTextField txtDesc;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			AltaOferta dialog = new AltaOferta();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public AltaOferta() {
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNewLabel = new JLabel("ID Oferta");
			lblNewLabel.setBounds(33, 42, 46, 14);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblNewLabel_1 = new JLabel("Descripcion");
			lblNewLabel_1.setBounds(33, 90, 59, 14);
			contentPanel.add(lblNewLabel_1);
		}
		{
			JLabel lblNewLabel_2 = new JLabel("Titulacion requerida");
			lblNewLabel_2.setBounds(33, 151, 94, 14);
			contentPanel.add(lblNewLabel_2);
		}
		
		txtId = new JTextField();
		txtId.setBounds(140, 39, 86, 20);
		contentPanel.add(txtId);
		txtId.setColumns(10);
		
		txtDesc = new JTextField();
		txtDesc.setBounds(140, 87, 86, 20);
		contentPanel.add(txtDesc);
		txtDesc.setColumns(10);
		
		JList list = new JList();
		list.setBounds(194, 166, 1, 1);
		contentPanel.add(list);
		
		JList list_1 = new JList();
		list_1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		list_1.setBounds(152, 150, 121, 28);
		contentPanel.add(list_1);
		
		btnAlta = new JButton("Alta");
		btnAlta.setBounds(313, 38, 89, 23);
		contentPanel.add(btnAlta);
		btnAlta.addActionListener((ActionListener) this);
		
		btnBaja = new JButton("Baja");
		btnBaja.setBounds(313, 90, 89, 23);
		contentPanel.add(btnBaja);
		btnBaja.addActionListener((ActionListener) this);
		
		btnMod = new JButton("Modificacion");
		btnMod.setBounds(313, 147, 89, 23);
		contentPanel.add(btnMod);
		btnMod.addActionListener((ActionListener) this);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				btnOk = new JButton("OK");
				btnOk.setActionCommand("OK");
				buttonPane.add(btnOk);
				getRootPane().setDefaultButton(btnOk);
				btnOk.addActionListener((ActionListener) this);
			}
			{
				btnCancel = new JButton("Cancel");
				btnCancel.setActionCommand("Cancel");
				buttonPane.add(btnCancel);
				btnCancel.addActionListener((ActionListener) this);
			}
		}
	}
		private void cerrar() {
			this.dispose();
		}
		
		public void actionPerformed(ActionEvent e) {

		   
		    if (e.getSource() == btnCancel) {
		        cerrar();
		        return;
		    }

		    if (e.getSource() == btnAlta) {

		        File fichero = new File("ofertas.dat");

		        
		          
		            return;
		        }
		        if (e.getSource() == btnBaja) {
		        	

		       
		        } else {
		            
		        }
		    }
	}

