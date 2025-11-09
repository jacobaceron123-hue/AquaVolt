


import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 
 */
public class Client_Register extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Client_Login.class.getName());

    /**
     * g
     */
    public Client_Register() {
  
    BACKGROUND bgPanel = new BACKGROUND("/BACKBACK.png");
    setContentPane(bgPanel);

    initComponents();
    this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    this.setResizable(false);

        registerPanel.setOpaque(false);
registerPanel.setOpaque(false);
registerPanel.setBackground(new java.awt.Color(0, 0, 0, 150));

     bgPanel.setLayout(new java.awt.GridBagLayout()); 
    bgPanel.add(registerPanel); 
      
    }
    
  
    private void centerPanel() {
        int x = (getWidth() - registerPanel.getWidth()) / 2;
        int y = (getHeight() - registerPanel.getHeight()) / 2;
        registerPanel.setLocation(x, y);
    }
       class BACKGROUND extends JPanel {
        private Image backgroundImage;

        public BACKGROUND(String imagePath) {
            backgroundImage = new ImageIcon(getClass().getResource(imagePath)).getImage();
        }
    
@Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
       
       
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDesktopPane1 = new javax.swing.JDesktopPane();
        registerPanel = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        btnregister = new javax.swing.JButton();
        btnback = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        tfphone = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        tfusername = new javax.swing.JTextField();
        tffphone = new javax.swing.JTextField();
        tfaddress = new javax.swing.JTextField();
        tffullname = new javax.swing.JTextField();
        tfpassword = new javax.swing.JPasswordField();
        jLabel6 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        tfemail = new javax.swing.JTextField();

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LOGIN");
        setBackground(new java.awt.Color(0, 0, 0));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        registerPanel.setBackground(new java.awt.Color(0, 0, 0, 160));
        registerPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        registerPanel.setToolTipText("");
        registerPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                registerPanelMouseClicked(evt);
            }
        });
        registerPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(80, 125, 208));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnregister.setBackground(new java.awt.Color(82, 132, 255));
        btnregister.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        btnregister.setForeground(new java.awt.Color(255, 255, 255));
        btnregister.setText("Register");
        btnregister.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btnregister.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnregister.setFocusable(false);
        btnregister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregisterActionPerformed(evt);
            }
        });
        jPanel1.add(btnregister, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 390, 120, 37));

        btnback.setBackground(new java.awt.Color(82, 132, 255));
        btnback.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        btnback.setForeground(new java.awt.Color(255, 255, 255));
        btnback.setText("Back");
        btnback.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btnback.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnback.setFocusable(false);
        btnback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbackActionPerformed(evt);
            }
        });
        jPanel1.add(btnback, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 390, 120, 37));

        jLabel9.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Address:");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, -1, -1));

        tfphone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfphoneActionPerformed(evt);
            }
        });
        jPanel1.add(tfphone, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 235, 270, 40));

        jLabel10.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Phone:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, -1, -1));

        jLabel11.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("Click here to Login");
        jLabel11.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel11MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 450, -1));

        jLabel7.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Email:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, -1, -1));

        jLabel8.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Full Name:");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        jLabel12.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Password:");
        jPanel1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, -1, -1));

        tfusername.setBackground(new java.awt.Color(82, 132, 255));
        tfusername.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        tfusername.setForeground(new java.awt.Color(255, 255, 255));
        tfusername.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfusername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfusernameActionPerformed(evt);
            }
        });
        jPanel1.add(tfusername, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 130, 270, 40));

        tffphone.setBackground(new java.awt.Color(82, 132, 255));
        tffphone.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        tffphone.setForeground(new java.awt.Color(255, 255, 255));
        tffphone.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tffphone.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        tffphone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tffphoneActionPerformed(evt);
            }
        });
        tffphone.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tffphoneKeyTyped(evt);
            }
        });
        jPanel1.add(tffphone, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 230, 270, 40));

        tfaddress.setBackground(new java.awt.Color(82, 132, 255));
        tfaddress.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        tfaddress.setForeground(new java.awt.Color(255, 255, 255));
        tfaddress.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfaddress.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        tfaddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfaddressActionPerformed(evt);
            }
        });
        jPanel1.add(tfaddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 280, 270, 40));

        tffullname.setBackground(new java.awt.Color(82, 132, 255));
        tffullname.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        tffullname.setForeground(new java.awt.Color(255, 255, 255));
        tffullname.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tffullname.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        tffullname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tffullnameActionPerformed(evt);
            }
        });
        jPanel1.add(tffullname, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, 270, 40));

        tfpassword.setBackground(new java.awt.Color(82, 132, 255));
        tfpassword.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        tfpassword.setForeground(new java.awt.Color(255, 255, 255));
        tfpassword.setActionCommand("<Not Set>");
        tfpassword.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfpassword.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        tfpassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfpasswordActionPerformed(evt);
            }
        });
        jPanel1.add(tfpassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 330, 270, 40));

        jLabel6.setBackground(new java.awt.Color(23, 215, 232));
        jLabel6.setFont(new java.awt.Font("Bahnschrift", 1, 36)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("REGISTER FORM");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 450, -1));

        jLabel13.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Username:");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 80, -1));

        tfemail.setBackground(new java.awt.Color(82, 132, 255));
        tfemail.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        tfemail.setForeground(new java.awt.Color(255, 255, 255));
        tfemail.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfemail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfemailActionPerformed(evt);
            }
        });
        jPanel1.add(tfemail, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 180, 270, 40));

        registerPanel.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 460, 470));

        getContentPane().add(registerPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 40, 460, 470));

        setSize(new java.awt.Dimension(2014, 2008));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
                 Client_Login rgf = new Client_Login();
        rgf.setVisible(true);
        rgf.pack();
        rgf.setLocationRelativeTo(null);
        rgf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.dispose();
        
         adminlogin reg = new adminlogin();
    reg.setVisible(true);
    reg.setExtendedState(JFrame.MAXIMIZED_BOTH); 
    this.dispose(); 

    }//GEN-LAST:event_btnbackActionPerformed

    private void btnregisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregisterActionPerformed
     String fullname = tffullname.getText();
    String email = tfusername.getText();
    String phone = tffphone.getText();
    String address = tfaddress.getText();
    String password = new String(tfpassword.getPassword());
    String username = new String(tfusername.getText());

    if (fullname.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty() || password.isEmpty() || username.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Please fill in all fields!");
        return;
    }

try (java.io.FileWriter writer = new java.io.FileWriter("clients.txt", true)) {
    writer.write(fullname + "," + username + "," + email + "," + phone + "," + address + "," + password + "\n");
    JOptionPane.showMessageDialog(null, "Registered successfully!");

  
    Client_Login login = new Client_Login();
    login.setVisible(true);
    login.setExtendedState(JFrame.MAXIMIZED_BOTH);
    this.dispose();
} catch (Exception e) {
    JOptionPane.showMessageDialog(null, "Error saving registration: " + e.getMessage());
}


    }//GEN-LAST:event_btnregisterActionPerformed

    private void tfphoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfphoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfphoneActionPerformed

    private void jLabel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseClicked
        adminlogin rgf = new adminlogin();
        rgf.setVisible(true);
        rgf.pack();
        rgf.setLocationRelativeTo(null);
        rgf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.dispose();
        
         adminlogin reg = new adminlogin();
    reg.setVisible(true);
    reg.setExtendedState(JFrame.MAXIMIZED_BOTH); 
    this.dispose();

    }//GEN-LAST:event_jLabel11MouseClicked

    private void registerPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_registerPanelMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_registerPanelMouseClicked

    private void tfusernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfusernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfusernameActionPerformed

    private void tffphoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tffphoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tffphoneActionPerformed

    private void tfaddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfaddressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfaddressActionPerformed

    private void tfpasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfpasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfpasswordActionPerformed

    private void tffullnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tffullnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tffullnameActionPerformed

    private void tfemailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfemailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfemailActionPerformed

    private void tffphoneKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tffphoneKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)){
            evt.consume();
        }
    }//GEN-LAST:event_tffphoneKeyTyped


    public static void main(String args[]) {
      
    

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new adminlogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnregister;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel registerPanel;
    private javax.swing.JTextField tfaddress;
    private javax.swing.JTextField tfemail;
    private javax.swing.JTextField tffphone;
    private javax.swing.JTextField tffullname;
    private javax.swing.JPasswordField tfpassword;
    private javax.swing.JTextField tfphone;
    private javax.swing.JTextField tfusername;
    // End of variables declaration//GEN-END:variables
}
