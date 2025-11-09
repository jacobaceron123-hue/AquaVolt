


import SessionData.SessionData;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;



public class Lobby_Client extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Client_Login.class.getName());
 
 public Lobby_Client() {
    initComponents();
    


tblElectricBillClient.getTableHeader().setBackground(new java.awt.Color(0,0,0));
tblElectricBillClient.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
tblElectricBillClient.getTableHeader().setFont(new java.awt.Font("Bahnschrift", java.awt.Font.BOLD, 12));


tblElectricBillClient.getTableHeader().setBorder(
    javax.swing.BorderFactory.createLineBorder(java.awt.Color.BLACK));

 // Set header color and font
tblWaterBillClient.getTableHeader().setBackground(new java.awt.Color(0,0,0));
tblWaterBillClient.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
tblWaterBillClient.getTableHeader().setFont(new java.awt.Font("Bahnschrift", java.awt.Font.BOLD, 12));

tblWaterBillClient.getTableHeader().setBorder(
    javax.swing.BorderFactory.createLineBorder(java.awt.Color.BLACK));

   

     
    
   String[] months = { "January", "February", "March", "April", "May", "June", 
                    "July", "August", "September", "October", "November", "December" };
   














      
    

    this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    this.setResizable(false);

   BACKGROUND bgPanel = new BACKGROUND("/BACKBACK.png");
    setContentPane(bgPanel);
    bgPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
    bgPanel.add(lobbyPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 1500, 820));

    lobbyPanel.setOpaque(false);
    lobbyPanel.setBackground(new java.awt.Color(0, 0, 0, 150));


    CardLayout cardLayout = new CardLayout();
    rightPanel.setLayout(cardLayout);

   


waterbills.add(new JLabel("💧 Manage Bills Page"));
electricbills.add(new JLabel("💰 Payment Records Page"));


rightPanel.add(waterbills, "waterPanel");
rightPanel.add(electricbills, "electricPanel");




waterbillsbtn.addActionListener(e -> cardLayout.show(rightPanel, "waterPanel"));
electricbillsbtn.addActionListener(e -> cardLayout.show(rightPanel, "electricPanel"));



  




cardLayout.show(rightPanel, "usersPanel");
 }
 




    


void loadWaterBillsForClient(String clientName) {
    DefaultTableModel clientModel = (DefaultTableModel) tblWaterBillClient.getModel();
    clientModel.setColumnIdentifiers(new String[]{"Client", "Month", "Previous", "Current", "Usage", "Total", "Status"});
    clientModel.setRowCount(0);

    File file = new File("water_bills.txt");
    if (!file.exists()) return;

    try (Scanner sc = new Scanner(file)) {
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] data = line.split(",");
            if (data.length == 7 && data[0].equalsIgnoreCase(clientName)) {
                clientModel.addRow(data); 
            }
        }
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error loading water bills: " + ex.getMessage());
    }
}


void loadElectricBillsForClient(String clientName) {
    DefaultTableModel clientModel = (DefaultTableModel) tblElectricBillClient.getModel();
    clientModel.setColumnIdentifiers(new String[]{"Client", "Month", "Previous", "Current", "Usage", "Total", "Status"});
    clientModel.setRowCount(0);

    File file = new File("electric_bills.txt");
    if (!file.exists()) return;

    try (Scanner sc = new Scanner(file)) {
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] data = line.split(",");
            if (data.length == 7 && data[0].equalsIgnoreCase(clientName)) {
                clientModel.addRow(data); // Add all bills, Paid or Unpaid
            }
        }
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error loading electric bills: " + ex.getMessage());
    }
}
private void updateBillFile(String filePath, String client, String month) {
    File file = new File(filePath);
    if (!file.exists()) return;

    try {
        java.util.List<String> lines = new ArrayList<>();
        Scanner sc = new Scanner(file);

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] data = line.split(",");
            if (data.length >= 7 &&
                data[0].equalsIgnoreCase(client) &&
                data[1].equalsIgnoreCase(month)) {

                data[6] = "Paid"; // 7th column = Status
                line = String.join(",", data);
            }
            lines.add(line);
        }
        sc.close();

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (String l : lines) pw.println(l);
        }

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "⚠ Failed to update file: " + ex.getMessage());
    }
}

private void showClientBillPopup(String client, String type, DefaultTableModel model) {
    JFrame popup = new JFrame(type + " Payment");
    popup.setSize(800, 400);
    popup.setLocationRelativeTo(this);
    popup.setLayout(new BorderLayout());

    JTable table = new JTable(model);
    JScrollPane scrollPane = new JScrollPane(table);
    popup.add(scrollPane, BorderLayout.CENTER);

    JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 5));
    bottomPanel.setBackground(new Color(80, 125, 208));

    JLabel msg = new JLabel("Select your preferred payment method:", SwingConstants.CENTER);
    msg.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    msg.setForeground(Color.WHITE);
    bottomPanel.add(msg);

    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
    buttonPanel.setBackground(new Color(80, 125, 208));

    String[] paymentMethods = {"GCash", "Maya", "Cash"};
    Color[] colors = {
        new Color(66, 133, 244), 
        new Color(120, 120, 120) 
    };

    for (int i = 0; i < paymentMethods.length; i++) {
        String method = paymentMethods[i];
        JButton payButton = new JButton(method);
        payButton.setBackground(colors[i]);
        payButton.setForeground(Color.WHITE);
        payButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        payButton.setFocusPainted(false);
        payButton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        payButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(popup, "Please select a bill to pay first!");
                return;
            }

            String month = table.getValueAt(selectedRow, 1).toString();
            String total = table.getValueAt(selectedRow, 5).toString();

            int confirm = JOptionPane.showConfirmDialog(
                popup,
                "Confirm payment of " + total + " for " + month + " via " + method + "?",
                "Confirm Payment",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) return;

            
            table.setValueAt("Paid", selectedRow, 6);
   if (type.equals("Water Bill")) {
                updateBillFile("water_bills.txt", client, month);
            } else {
                updateBillFile("electric_bills.txt", client, month);
            }
            
          if (type.equals("Water Bill")) {
    DefaultTableModel mainModel = (DefaultTableModel) tblWaterBillClient.getModel();
    for (int j = 0; j < mainModel.getRowCount(); j++) {
        String mainClient = mainModel.getValueAt(j, 0).toString().trim();
        String mainMonth = mainModel.getValueAt(j, 1).toString().trim();
        if (mainClient.equalsIgnoreCase(client.trim()) && mainMonth.equalsIgnoreCase(month)) {
            mainModel.setValueAt("Paid", j, 6);
            break;
        }
    }
} else {
    DefaultTableModel mainModel = (DefaultTableModel) tblElectricBillClient.getModel();
    for (int j = 0; j < mainModel.getRowCount(); j++) {
        String mainClient = mainModel.getValueAt(j, 0).toString().trim();
        String mainMonth = mainModel.getValueAt(j, 1).toString().trim();
        if (mainClient.equalsIgnoreCase(client.trim()) && mainMonth.equalsIgnoreCase(month)) {
            mainModel.setValueAt("Paid", j, 6);
            break;
        }
    }
}

            JOptionPane.showMessageDialog(popup,
                "✅ Payment Successful!\n" +
                "Client: " + client + "\nType: " + type + "\nMethod: " + method + "\nMonth: " + month,
                "Payment Completed",
                JOptionPane.INFORMATION_MESSAGE);

            popup.dispose();
        });

        buttonPanel.add(payButton);
    }

    bottomPanel.add(buttonPanel);
    popup.add(bottomPanel, BorderLayout.SOUTH);
    popup.setVisible(true);
}




    
    
    

    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDesktopPane1 = new javax.swing.JDesktopPane();
        jPanel2 = new javax.swing.JPanel();
        lobbyPanel = new javax.swing.JPanel();
        rightPanel = new javax.swing.JPanel();
        waterbills = new javax.swing.JPanel();
        water1 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        deletebtn = new javax.swing.JButton();
        jLabel24 = new javax.swing.JLabel();
        waterbtn = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblWaterBillClient = new javax.swing.JTable();
        electricbills = new javax.swing.JPanel();
        electric1 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblElectricBillClient = new javax.swing.JTable();
        addbtn3 = new javax.swing.JButton();
        electricbtn = new javax.swing.JButton();
        background = new javax.swing.JPanel();
        waterbillsbtn = new javax.swing.JButton();
        logoutBtn = new javax.swing.JButton();
        electricbillsbtn = new javax.swing.JButton();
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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LOGIN");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lobbyPanel.setBackground(new java.awt.Color(0, 0, 0, 160));
        lobbyPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        lobbyPanel.setToolTipText("");
        lobbyPanel.setPreferredSize(new java.awt.Dimension(1800, 1800));
        lobbyPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lobbyPanelMouseClicked(evt);
            }
        });
        lobbyPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        rightPanel.setBackground(new java.awt.Color(80, 125, 208));
        rightPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        waterbills.setBackground(new java.awt.Color(80, 125, 208));
        waterbills.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        water1.setBackground(new java.awt.Color(80, 125, 208));

        jLabel16.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));

        deletebtn.setBackground(new java.awt.Color(82, 132, 255));
        deletebtn.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        deletebtn.setForeground(new java.awt.Color(255, 255, 255));
        deletebtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/bin.png"))); // NOI18N
        deletebtn.setText("Delete");
        deletebtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        deletebtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        deletebtn.setFocusable(false);
        deletebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletebtnActionPerformed(evt);
            }
        });

        jLabel24.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Existing Water Bill(s)");

        waterbtn.setBackground(new java.awt.Color(82, 132, 255));
        waterbtn.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        waterbtn.setForeground(new java.awt.Color(255, 255, 255));
        waterbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/wallet.png"))); // NOI18N
        waterbtn.setText("Pay Here");
        waterbtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        waterbtn.setFocusable(false);
        waterbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                waterbtnActionPerformed(evt);
            }
        });

        jScrollPane3.setBackground(new java.awt.Color(82, 132, 255));
        jScrollPane3.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N

        tblWaterBillClient.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        tblWaterBillClient.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Month", "Previous Reading (m³)", "Current Reading (m³)", "Usage (m³)", "Total Bill", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblWaterBillClient.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblWaterBillClient.setShowGrid(true);
        jScrollPane3.setViewportView(tblWaterBillClient);
        if (tblWaterBillClient.getColumnModel().getColumnCount() > 0) {
            tblWaterBillClient.getColumnModel().getColumn(0).setResizable(false);
            tblWaterBillClient.getColumnModel().getColumn(1).setResizable(false);
            tblWaterBillClient.getColumnModel().getColumn(2).setResizable(false);
            tblWaterBillClient.getColumnModel().getColumn(3).setResizable(false);
            tblWaterBillClient.getColumnModel().getColumn(4).setResizable(false);
            tblWaterBillClient.getColumnModel().getColumn(5).setResizable(false);
        }

        javax.swing.GroupLayout water1Layout = new javax.swing.GroupLayout(water1);
        water1.setLayout(water1Layout);
        water1Layout.setHorizontalGroup(
            water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(water1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel16)
                .addGap(26, 26, 26)
                .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(water1Layout.createSequentialGroup()
                        .addComponent(jLabel24)
                        .addGap(202, 202, 202)
                        .addComponent(waterbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(deletebtn, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1062, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        water1Layout.setVerticalGroup(
            water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(water1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel24)
                        .addComponent(waterbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(deletebtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 553, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout waterbillsLayout = new javax.swing.GroupLayout(waterbills);
        waterbills.setLayout(waterbillsLayout);
        waterbillsLayout.setHorizontalGroup(
            waterbillsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(waterbillsLayout.createSequentialGroup()
                .addComponent(water1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        waterbillsLayout.setVerticalGroup(
            waterbillsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(waterbillsLayout.createSequentialGroup()
                .addComponent(water1, javax.swing.GroupLayout.PREFERRED_SIZE, 656, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 2, Short.MAX_VALUE))
        );

        rightPanel.add(waterbills, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, 1140, 660));

        electricbills.setBackground(new java.awt.Color(80, 125, 208));
        electricbills.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        electric1.setBackground(new java.awt.Color(80, 125, 208));

        jLabel23.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Existing Electric Bill(s)");

        jLabel26.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));

        jScrollPane2.setBackground(new java.awt.Color(82, 132, 255));
        jScrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane2.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N

        tblElectricBillClient.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        tblElectricBillClient.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Client Name", "Month", "Previous Reading (kWh)", "Current Reading (kWh)", "Usage (kWh)", "Total Bill", "Status"
            }
        ));
        tblElectricBillClient.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblElectricBillClient.setGridColor(new java.awt.Color(0, 0, 0));
        tblElectricBillClient.setShowGrid(true);
        jScrollPane2.setViewportView(tblElectricBillClient);

        addbtn3.setBackground(new java.awt.Color(82, 132, 255));
        addbtn3.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        addbtn3.setForeground(new java.awt.Color(255, 255, 255));
        addbtn3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/bin.png"))); // NOI18N
        addbtn3.setText("Delete");
        addbtn3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        addbtn3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        addbtn3.setFocusable(false);
        addbtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addbtn3ActionPerformed(evt);
            }
        });

        electricbtn.setBackground(new java.awt.Color(82, 132, 255));
        electricbtn.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        electricbtn.setForeground(new java.awt.Color(255, 255, 255));
        electricbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/wallet.png"))); // NOI18N
        electricbtn.setText("Pay Here");
        electricbtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        electricbtn.setFocusable(false);
        electricbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                electricbtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout electric1Layout = new javax.swing.GroupLayout(electric1);
        electric1.setLayout(electric1Layout);
        electric1Layout.setHorizontalGroup(
            electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(electric1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel26)
                .addGap(33, 33, 33)
                .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(electric1Layout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addGap(167, 167, 167)
                        .addComponent(electricbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(addbtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1053, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(44, Short.MAX_VALUE))
        );
        electric1Layout.setVerticalGroup(
            electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(electric1Layout.createSequentialGroup()
                .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(electric1Layout.createSequentialGroup()
                        .addGap(318, 318, 318)
                        .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(electric1Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel23)
                                .addComponent(electricbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(addbtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 552, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(37, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout electricbillsLayout = new javax.swing.GroupLayout(electricbills);
        electricbills.setLayout(electricbillsLayout);
        electricbillsLayout.setHorizontalGroup(
            electricbillsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(electricbillsLayout.createSequentialGroup()
                .addComponent(electric1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        electricbillsLayout.setVerticalGroup(
            electricbillsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(electric1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        rightPanel.add(electricbills, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, 1150, 660));

        lobbyPanel.add(rightPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(274, 82, 1160, 660));

        background.setBackground(new java.awt.Color(80, 125, 208));
        background.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        background.setPreferredSize(new java.awt.Dimension(1800, 1800));
        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        waterbillsbtn.setBackground(new java.awt.Color(82, 132, 255));
        waterbillsbtn.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        waterbillsbtn.setForeground(new java.awt.Color(255, 255, 255));
        waterbillsbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/water-bill (1).png"))); // NOI18N
        waterbillsbtn.setText("Water Bills");
        waterbillsbtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        waterbillsbtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        waterbillsbtn.setFocusable(false);
        waterbillsbtn.setHideActionText(true);
        waterbillsbtn.setOpaque(true);
        background.add(waterbillsbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 201, 200, 80));

        logoutBtn.setBackground(new java.awt.Color(82, 132, 255));
        logoutBtn.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        logoutBtn.setForeground(new java.awt.Color(255, 255, 255));
        logoutBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout .png"))); // NOI18N
        logoutBtn.setText("Logout");
        logoutBtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        logoutBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        logoutBtn.setFocusable(false);
        logoutBtn.setHideActionText(true);
        logoutBtn.setOpaque(true);
        logoutBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutBtnMouseClicked(evt);
            }
        });
        logoutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutBtnActionPerformed(evt);
            }
        });
        background.add(logoutBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 430, 200, 80));

        electricbillsbtn.setBackground(new java.awt.Color(82, 132, 255));
        electricbillsbtn.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        electricbillsbtn.setForeground(new java.awt.Color(255, 255, 255));
        electricbillsbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/electricity-bill .png"))); // NOI18N
        electricbillsbtn.setText("Electric Bills");
        electricbillsbtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        electricbillsbtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        electricbillsbtn.setFocusable(false);
        electricbillsbtn.setHideActionText(true);
        electricbillsbtn.setOpaque(true);
        electricbillsbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                electricbillsbtnActionPerformed(evt);
            }
        });
        background.add(electricbillsbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 317, 200, 80));

        jLabel5.setFont(new java.awt.Font("Bahnschrift", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Welcome to AquaVolt.");
        background.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 380, 40));

        lobbyPanel.add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1500, 820));

        getContentPane().add(lobbyPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 1500, 820));

        setSize(new java.awt.Dimension(2014, 2008));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void lobbyPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lobbyPanelMouseClicked
   
    }//GEN-LAST:event_lobbyPanelMouseClicked

    private void logoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutBtnActionPerformed
  int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        this.dispose();
        new Client_Login().setVisible(true);
    }

    }//GEN-LAST:event_logoutBtnActionPerformed

    private void electricbillsbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_electricbillsbtnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_electricbillsbtnActionPerformed

    private void logoutBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutBtnMouseClicked
  
    }//GEN-LAST:event_logoutBtnMouseClicked

    private void deletebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletebtnActionPerformed
          DefaultTableModel model = (DefaultTableModel) tblWaterBillClient.getModel();

        
        int[] selectedRows = tblWaterBillClient.getSelectedRows();

        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one user to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete the selected user(s)?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            // Delete rows starting from the bottom (to avoid shifting index errors)
            for (int i = selectedRows.length - 1; i >= 0; i--) {
                model.removeRow(selectedRows[i]);
            }

          
      

            JOptionPane.showMessageDialog(this, "Selected user(s) deleted successfully!");
        }
    }//GEN-LAST:event_deletebtnActionPerformed

    private void addbtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addbtn3ActionPerformed
        DefaultTableModel model = (DefaultTableModel) tblElectricBillClient.getModel();

        
        int[] selectedRows = tblElectricBillClient.getSelectedRows();

        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one user to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete the selected user(s)?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            // Delete rows starting from the bottom (to avoid shifting index errors)
            for (int i = selectedRows.length - 1; i >= 0; i--) {
                model.removeRow(selectedRows[i]);
            }

            

            JOptionPane.showMessageDialog(this, "Selected user(s) deleted successfully!");
        }
    }//GEN-LAST:event_addbtn3ActionPerformed

    private void electricbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_electricbtnActionPerformed

       String client = SessionData.loggedClientName;
    DefaultTableModel clientModel = (DefaultTableModel) tblElectricBillClient.getModel();

    DefaultTableModel filteredModel = new DefaultTableModel(
        new String[]{"Client", "Month", "Prev", "Curr", "Usage", "Total", "Status"}, 0
    );

    for (int i = 0; i < clientModel.getRowCount(); i++) {
        if (clientModel.getValueAt(i, 0).toString().equalsIgnoreCase(client)) {
            filteredModel.addRow(new Object[]{
                clientModel.getValueAt(i, 0),
                clientModel.getValueAt(i, 1),
                clientModel.getValueAt(i, 2),
                clientModel.getValueAt(i, 3),
                clientModel.getValueAt(i, 4),
                clientModel.getValueAt(i, 5),
                clientModel.getValueAt(i, 6)
            });
        }
    }

    showClientBillPopup(client, "Electric Bill", filteredModel);


    }//GEN-LAST:event_electricbtnActionPerformed

    private void waterbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_waterbtnActionPerformed
   String client = SessionData.loggedClientName;
    DefaultTableModel clientModel = (DefaultTableModel) tblWaterBillClient.getModel();

    DefaultTableModel filteredModel = new DefaultTableModel(
        new String[]{"Client", "Month", "Prev", "Curr", "Usage", "Total", "Status"}, 0
    );

    for (int i = 0; i < clientModel.getRowCount(); i++) {
        if (clientModel.getValueAt(i, 0).toString().equalsIgnoreCase(client)) {
            filteredModel.addRow(new Object[]{
                clientModel.getValueAt(i, 0),
                clientModel.getValueAt(i, 1),
                clientModel.getValueAt(i, 2),
                clientModel.getValueAt(i, 3),
                clientModel.getValueAt(i, 4),
                clientModel.getValueAt(i, 5),
                clientModel.getValueAt(i, 6)
            });
        }
    }

    showClientBillPopup(client, "Water Bill", filteredModel);


    }//GEN-LAST:event_waterbtnActionPerformed

    /**
     * 
     * 
     * 
     * 
     * 
     * @param args the command line arguments
     */
    public static void main(String args[]) {
  
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addbtn3;
    private javax.swing.JPanel background;
    private javax.swing.JButton deletebtn;
    private javax.swing.JPanel electric1;
    private javax.swing.JPanel electricbills;
    private javax.swing.JButton electricbillsbtn;
    private javax.swing.JButton electricbtn;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JPanel lobbyPanel;
    private javax.swing.JButton logoutBtn;
    private javax.swing.JPanel rightPanel;
    private javax.swing.JTable tblElectricBillClient;
    private javax.swing.JTable tblWaterBillClient;
    private javax.swing.JPanel water1;
    private javax.swing.JPanel waterbills;
    private javax.swing.JButton waterbillsbtn;
    private javax.swing.JButton waterbtn;
    // End of variables declaration//GEN-END:variables

}