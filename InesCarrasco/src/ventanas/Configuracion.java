package ventanas;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JCheckBox;

public class Configuracion extends JDialog implements ActionListener{

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JCheckBox chBackup;
	private JCheckBox chFirewall;
	private JCheckBox chVpn;
	private JCheckBox chEmail;
	private JCheckBox chProxy;
	private JButton btnGuardar;
	private ButtonGroup grupo1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Configuracion dialog = new Configuracion();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public Configuracion() {
		setTitle("Configuración de Servicios");
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNewLabel = new JLabel("Backup");
			lblNewLabel.setBounds(39, 31, 46, 14);
			contentPanel.add(lblNewLabel);
			setVisible (false);
		}
		{
			JLabel lblNewLabel_1 = new JLabel("Firewall");
			lblNewLabel_1.setBounds(39, 67, 46, 14);
			contentPanel.add(lblNewLabel_1);
			setVisible (false);
		}
		{
			JLabel lblNewLabel_2 = new JLabel("VPN");
			lblNewLabel_2.setBounds(39, 105, 46, 14);
			contentPanel.add(lblNewLabel_2);
			setVisible (false);
		}
		{
			JLabel lblNewLabel_3 = new JLabel("Email");
			lblNewLabel_3.setBounds(39, 144, 46, 14);
			contentPanel.add(lblNewLabel_3);
			setVisible (false);
		}
		{
			JLabel lblNewLabel_4 = new JLabel("Proxy");
			lblNewLabel_4.setBounds(39, 187, 46, 14);
			contentPanel.add(lblNewLabel_4);
			setVisible (false);
		}
		
		chBackup = new JCheckBox("Habilitado");
		chBackup.setBounds(120, 27, 97, 23);
		contentPanel.add(chBackup);
		setVisible (false);
		chBackup.addActionListener((ActionListener) this);
		
		chFirewall = new JCheckBox("Habilitado");
		chFirewall.setBounds(120, 63, 97, 23);
		contentPanel.add(chFirewall);
		setVisible (false);
		chFirewall.addActionListener((ActionListener) this);
		
		chVpn = new JCheckBox("Habilitado");
		chVpn.setBounds(120, 101, 97, 23);
		contentPanel.add(chVpn);
		setVisible (false);
		chVpn.addActionListener((ActionListener) this);
		
		chEmail = new JCheckBox("Habilitado");
		chEmail.setBounds(120, 140, 97, 23);
		contentPanel.add(chEmail);
		setVisible (false);
		chEmail.addActionListener((ActionListener) this);
		
		chProxy = new JCheckBox("Habilitado");
		chProxy.setBounds(120, 183, 97, 23);
		contentPanel.add(chProxy);
		setVisible (false);
		chProxy.addActionListener((ActionListener) this);
		
		grupo1 = new ButtonGroup();
        grupo1.add(chBackup);
        grupo1.add(chFirewall);
        grupo1.add(chVpn);
        grupo1.add(chEmail);
        grupo1.add(chProxy);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				btnGuardar = new JButton("Guardar");
				buttonPane.add(btnGuardar);
				btnGuardar.addActionListener((ActionListener) this);
			}
		}
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnGuardar) {
			
		}
		
	}
}
