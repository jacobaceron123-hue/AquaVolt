
import java.awt.Dimension;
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
public class adminlogin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Client_Login.class.getName());

    /**
     * g
     */
    public adminlogin() {
    
    BACKGROUND bgPanel = new BACKGROUND("/BACKBACK.png");
    setContentPane(bgPanel); 

    initComponents();

        
    this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    this.setResizable(false);

        loginPanel.setOpaque(false);
loginPanel.setOpaque(false);
loginPanel.setBackground(new java.awt.Color(0, 0, 0, 150));

   
   bgPanel.setLayout(new java.awt.GridBagLayout()); 
    bgPanel.add(loginPanel);

     
    }
    
      
    private void centerPanel() {
        int x = (getWidth() - loginPanel.getWidth()) / 2;
        int y = (getHeight() - loginPanel.getHeight()) / 2;
        loginPanel.setLocation(x, y);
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
        loginPanel = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        cbshowpassword = new javax.swing.JCheckBox();
        btnlogin = new javax.swing.JButton();
        btexit = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        tfusername = new javax.swing.JTextField();
        tfpassword = new javax.swing.JPasswordField();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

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

        loginPanel.setBackground(new java.awt.Color(0, 0, 0, 160));
        loginPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        loginPanel.setToolTipText("");
        loginPanel.setOpaque(false);
        loginPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                loginPanelMouseClicked(evt);
            }
        });
        loginPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(80, 125, 208));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        cbshowpassword.setBackground(new java.awt.Color(0, 0, 0));
        cbshowpassword.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        cbshowpassword.setForeground(new java.awt.Color(255, 255, 255));
        cbshowpassword.setBorder(null);
        cbshowpassword.setContentAreaFilled(false);
        cbshowpassword.setFocusPainted(false);
        cbshowpassword.setFocusable(false);
        cbshowpassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbshowpasswordActionPerformed(evt);
            }
        });
        jPanel1.add(cbshowpassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(298, 210, -1, -1));

        btnlogin.setBackground(new java.awt.Color(82, 132, 255));
        btnlogin.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        btnlogin.setForeground(new java.awt.Color(255, 255, 255));
        btnlogin.setText("Login");
        btnlogin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnlogin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnlogin.setFocusable(false);
        btnlogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnloginActionPerformed(evt);
            }
        });
        jPanel1.add(btnlogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 250, 121, 37));

        btexit.setBackground(new java.awt.Color(82, 132, 255));
        btexit.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        btexit.setForeground(new java.awt.Color(255, 255, 255));
        btexit.setText("Exit");
        btexit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btexit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btexit.setFocusable(false);
        btexit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btexitActionPerformed(evt);
            }
        });
        jPanel1.add(btexit, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 250, 121, 37));

        jLabel4.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("ID:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 110, -1, -1));

        jLabel3.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Password:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 168, 80, -1));

        tfusername.setBackground(new java.awt.Color(82, 132, 255));
        tfusername.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        tfusername.setForeground(new java.awt.Color(255, 255, 255));
        tfusername.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfusername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfusernameActionPerformed(evt);
            }
        });
        jPanel1.add(tfusername, new org.netbeans.lib.awtextra.AbsoluteConstraints(119, 100, 298, 40));

        tfpassword.setBackground(new java.awt.Color(82, 132, 255));
        tfpassword.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        tfpassword.setForeground(new java.awt.Color(255, 255, 255));
        tfpassword.setActionCommand("<Not Set>");
        tfpassword.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfpassword.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        tfpassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfpasswordActionPerformed(evt);
            }
        });
        jPanel1.add(tfpassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(119, 158, 298, 40));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Bahnschrift", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("ADMIN LOGIN");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 27, 418, -1));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Show Password");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(321, 210, 96, 18));

        jLabel5.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("click here to login as client");
        jLabel5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 450, 30));

        loginPanel.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 460, 330));

        getContentPane().add(loginPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 120, 460, 330));

        setSize(new java.awt.Dimension(2014, 2008));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void tfusernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfusernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfusernameActionPerformed

    private void btexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btexitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btexitActionPerformed

    private void btnloginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnloginActionPerformed
     if(tfusername.getText().equals("")){
    JOptionPane.showMessageDialog(null, "Please fill out username");
}
else if (tfpassword.getText().equals("")){
    JOptionPane.showMessageDialog(null,"Please fill out password");
}
else if(tfusername.getText().equalsIgnoreCase("GIOADMIN") && tfpassword.getText().equalsIgnoreCase("ADMIN2025")){
    JOptionPane.showMessageDialog(null, "Log in successful");


    
        Lobby_Admin lob = new Lobby_Admin();
    lob.setVisible(true);
    lob.setExtendedState(JFrame.MAXIMIZED_BOTH); 
    this.dispose(); 
}
else if(tfusername.getText().equalsIgnoreCase("JACOBADMIN") && tfpassword.getText().equalsIgnoreCase("ADMIN2025")){
    JOptionPane.showMessageDialog(null, "Log in successful");
 
    new Lobby_Admin().setVisible(true);
    this.dispose();
}
else if(tfusername.getText().equalsIgnoreCase("VINCIEADMIN") && tfpassword.getText().equalsIgnoreCase("ADMIN2025")){
    JOptionPane.showMessageDialog(null, "Log in successful");
    
    new Lobby_Admin().setVisible(true);
    this.dispose();
}
else{
    JOptionPane.showMessageDialog(null, "Wrong username or password", "Message", JOptionPane.ERROR_MESSAGE);
}

    }//GEN-LAST:event_btnloginActionPerformed

    private void loginPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_loginPanelMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_loginPanelMouseClicked

    private void cbshowpasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbshowpasswordActionPerformed
         
        
        if(cbshowpassword.isSelected()){
          tfpassword.setEchoChar((char)0);
      }else{
          tfpassword.setEchoChar('*');

      }


    }//GEN-LAST:event_cbshowpasswordActionPerformed

    private void tfpasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfpasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfpasswordActionPerformed

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
       Client_Login rgf = new Client_Login();
        rgf.setVisible(true);
        rgf.pack();
        rgf.setLocationRelativeTo(null);
        rgf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.dispose();
        
         Client_Login reg = new Client_Login();
    reg.setVisible(true);
    reg.setExtendedState(JFrame.MAXIMIZED_BOTH);
    this.dispose();
    }//GEN-LAST:event_jLabel5MouseClicked


    public static void main(String args[]) {
      
    

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new adminlogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btexit;
    private javax.swing.JButton btnlogin;
    private javax.swing.JCheckBox cbshowpassword;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel loginPanel;
    private javax.swing.JPasswordField tfpassword;
    private javax.swing.JTextField tfusername;
    // End of variables declaration//GEN-END:variables
}
