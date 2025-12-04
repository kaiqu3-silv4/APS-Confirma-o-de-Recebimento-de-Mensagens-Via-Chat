package Aps;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.sql.DriverManager;

public class LoginJanela extends javax.swing.JFrame {

	public LoginJanela() {
		initComponents();
	}

	private void initComponents() {

		jLabel1 = new javax.swing.JLabel();
		txtuser = new javax.swing.JTextField();
		txtpass = new javax.swing.JPasswordField();
		jLabel2 = new javax.swing.JLabel();
		jLabel3 = new javax.swing.JLabel();
		jComboBox1 = new javax.swing.JComboBox<>();
		jLabel4 = new javax.swing.JLabel();
		jButton1 = new javax.swing.JButton();
		jPanel1 = new javax.swing.JPanel();

		setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

		jLabel1.setFont(new java.awt.Font("Leelawadee UI", 1, 24));
		jLabel1.setText("LOGIN APS");

		jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("Recursos/passL.png")));
		jLabel2.setText("jLabel2");

		jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("Recursos/userL.png")));
		jLabel3.setText("jLabel3");

		jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "User" }));
		jComboBox1.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				jComboBox1ActionPerformed(evt);
			}
		});

		jLabel4.setFont(new java.awt.Font("Leelawadee UI", 1, 14));
		jLabel4.setText("Selecione tipo de usuário");

		jButton1.setFont(new java.awt.Font("Leelawadee UI", 1, 18));
		jButton1.setText("ENTRAR");
		jButton1.setActionCommand("LOGIN");
		jButton1.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				jButton1ActionPerformed(evt);
			}
		});

		javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
		jPanel1.setLayout(jPanel1Layout);
		jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGap(0, 100, Short.MAX_VALUE));
		jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGap(0, 100, Short.MAX_VALUE));

		javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout
				.createSequentialGroup().addGap(99, 99, 99)
				.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout
						.createSequentialGroup()
						.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
								.addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 78,
										javax.swing.GroupLayout.PREFERRED_SIZE))
						.addGap(55, 55, 55)
						.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addComponent(txtuser, javax.swing.GroupLayout.PREFERRED_SIZE, 209,
										javax.swing.GroupLayout.PREFERRED_SIZE)
								.addComponent(jLabel1)))
						.addGroup(layout.createSequentialGroup()
								.addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 78,
										javax.swing.GroupLayout.PREFERRED_SIZE)
								.addGap(76, 76, 76).addComponent(txtpass, javax.swing.GroupLayout.PREFERRED_SIZE, 209,
										javax.swing.GroupLayout.PREFERRED_SIZE)))
				.addContainerGap(95, Short.MAX_VALUE))
				.addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
						.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
										layout.createSequentialGroup().addComponent(jLabel4).addGap(185, 185, 185))
								.addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
										.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
												.addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 114,
														javax.swing.GroupLayout.PREFERRED_SIZE)
												.addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 123,
														javax.swing.GroupLayout.PREFERRED_SIZE))
										.addGap(216, 216, 216)))));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout
				.createSequentialGroup()
				.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
						.addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE,
								javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
						.addGroup(layout.createSequentialGroup().addGap(22, 22, 22).addComponent(jLabel1,
								javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)))
				.addGap(18, 18, 18)
				.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
						.addComponent(txtuser, javax.swing.GroupLayout.PREFERRED_SIZE, 54,
								javax.swing.GroupLayout.PREFERRED_SIZE)
						.addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 86,
								javax.swing.GroupLayout.PREFERRED_SIZE))
				.addGap(29, 29, 29)
				.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
						.addComponent(txtpass, javax.swing.GroupLayout.PREFERRED_SIZE, 54,
								javax.swing.GroupLayout.PREFERRED_SIZE)
						.addComponent(jLabel2))
				.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
				.addComponent(jLabel4).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
				.addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 36,
						javax.swing.GroupLayout.PREFERRED_SIZE)
				.addGap(30, 30, 30).addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 49,
						javax.swing.GroupLayout.PREFERRED_SIZE)
				.addGap(16, 16, 16)));

		pack();
	}

	private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {
	}

	@SuppressWarnings("deprecation")
	private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost/chat", "root", "");
			String sql = "SELECT * FROM `login` WHERE usuario=? and senha=? and tipo_usuario=?";
			PreparedStatement pst = con.prepareStatement(sql);

			pst.setString(1, txtuser.getText());
			pst.setString(2, txtpass.getText());
			pst.setString(3, String.valueOf(jComboBox1.getSelectedItem()));
			ResultSet rs = pst.executeQuery();
			if (rs.next()) {
				JOptionPane.showMessageDialog(this, "Login Feito com Sucesso para " + rs.getString("tipo_usuario")
						.substring(0, 1).toUpperCase().concat(rs.getString("tipo_usuario").substring(1)));
				if (jComboBox1.getSelectedIndex() != 0) {
					Thread IntH = new Thread(new Runnable() {

						@Override
						public void run() {

							try {
								setVisible(false);
								Chat_Client.main(txtuser.getText().substring(0, 1).toUpperCase()
										.concat(txtuser.getText().substring(1)), 9999);
							} catch (IOException e) {
								e.printStackTrace();
							}

						}
					});
					IntH.start();
				} else {
					setVisible(false);
					Thread IntH = new Thread(new Runnable() {

						@Override
						public void run() {

							try {
								IntHost Host = new IntHost();
								Host.setVisible(true);
								Chat_Host.main(9999);
							} catch (IOException e) {
								e.printStackTrace();
							}

						}
					});
					IntH.start();
				}
			} else {
				JOptionPane.showMessageDialog(this, "Login ou Senha Incorreto(a)");

			}
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());

		}
	}

	/**
	 * @param args the command line arguments
	 */
	public static void main(String args[]) {
		try {
			for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					javax.swing.UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
		} catch (ClassNotFoundException ex) {
			java.util.logging.Logger.getLogger(LoginJanela.class.getName()).log(java.util.logging.Level.SEVERE, null,
					ex);
		} catch (InstantiationException ex) {
			java.util.logging.Logger.getLogger(LoginJanela.class.getName()).log(java.util.logging.Level.SEVERE, null,
					ex);
		} catch (IllegalAccessException ex) {
			java.util.logging.Logger.getLogger(LoginJanela.class.getName()).log(java.util.logging.Level.SEVERE, null,
					ex);
		} catch (javax.swing.UnsupportedLookAndFeelException ex) {
			java.util.logging.Logger.getLogger(LoginJanela.class.getName()).log(java.util.logging.Level.SEVERE, null,
					ex);
		}
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new LoginJanela().setVisible(true);
			}
		});
	}

	private javax.swing.JButton jButton1;
	private javax.swing.JComboBox<String> jComboBox1;
	private javax.swing.JLabel jLabel1;
	private javax.swing.JLabel jLabel2;
	private javax.swing.JLabel jLabel3;
	private javax.swing.JLabel jLabel4;
	private javax.swing.JPanel jPanel1;
	private javax.swing.JPasswordField txtpass;
	private javax.swing.JTextField txtuser;
}

