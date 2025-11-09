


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
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;




public class Lobby_Admin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Client_Login.class.getName());
 
 public Lobby_Admin() {
    initComponents();
    

TableUsers.getTableHeader().setBackground(new java.awt.Color(0,0,0));
TableUsers.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
TableUsers.getTableHeader().setFont(new java.awt.Font("Bahnschrift", java.awt.Font.BOLD, 12));


TableUsers.getTableHeader().setBorder(
    javax.swing.BorderFactory.createLineBorder(java.awt.Color.BLACK));


tblWaterBill.getTableHeader().setBackground(new java.awt.Color(0,0,0));
tblWaterBill.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
tblWaterBill.getTableHeader().setFont(new java.awt.Font("Bahnschrift", java.awt.Font.BOLD, 12));


tblWaterBill.getTableHeader().setBorder(
    javax.swing.BorderFactory.createLineBorder(java.awt.Color.BLACK));


tblElectricBill.getTableHeader().setBackground(new java.awt.Color(0,0,0));
tblElectricBill.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
tblElectricBill.getTableHeader().setFont(new java.awt.Font("Bahnschrift", java.awt.Font.BOLD, 12));


tblElectricBill.getTableHeader().setBorder(
    javax.swing.BorderFactory.createLineBorder(java.awt.Color.BLACK));


tblTransaction.getTableHeader().setBackground(new java.awt.Color(0,0,0));
tblTransaction.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
tblTransaction.getTableHeader().setFont(new java.awt.Font("Bahnschrift", java.awt.Font.BOLD, 12));


tblTransaction.getTableHeader().setBorder(
    javax.swing.BorderFactory.createLineBorder(java.awt.Color.BLACK));




    
     loadUserData();
     loadWaterBillsFromFile();
     loadElectricBillsFromFile();
     saveWaterBillsToFile();  
     saveElectricBillsToFile();
  
     
     
   


    

     
    
   String[] months = { "January", "February", "March", "April", "May", "June", 
                    "July", "August", "September", "October", "November", "December" };
   









  
    loadUserData();
    loadWaterBillsFromFile();
    loadElectricBillsFromFile();





cbMonthWater.removeAllItems();
cbMonthElectric.removeAllItems();


for (String month : months) {
    cbMonthWater.addItem(month);
    cbMonthElectric.addItem(month);
}
      
    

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

   

users.add(new JLabel("💡 Manage Users Page"));
waterbills.add(new JLabel("💧 Manage Bills Page"));
electricbills.add(new JLabel("💰 Payment Records Page"));
checkout.add(new JLabel("📑 Checkout Page"));


rightPanel.add(users, "usersPanel");
rightPanel.add(waterbills, "waterPanel");
rightPanel.add(electricbills, "electricPanel");
rightPanel.add(checkout, "checkoutPanel");


manageusersbtn.addActionListener(e -> cardLayout.show(rightPanel, "usersPanel"));
waterbillsbtn.addActionListener(e -> cardLayout.show(rightPanel, "waterPanel"));
electricbillsbtn.addActionListener(e -> cardLayout.show(rightPanel, "electricPanel"));
checkoutbtn.addActionListener(e -> cardLayout.show(rightPanel, "checkoutPanel"));






cardLayout.show(rightPanel, "usersPanel");
 }
 
private void saveUserData() {
    try (java.io.FileWriter writer = new java.io.FileWriter("clients.txt")) {
        DefaultTableModel model = (DefaultTableModel) TableUsers.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            String fullname = model.getValueAt(i, 0).toString();
            String username = model.getValueAt(i, 1).toString();
            String email = model.getValueAt(i, 2).toString();
            String phone = model.getValueAt(i, 3).toString();
            String address = model.getValueAt(i, 4).toString();
            String password = model.getValueAt(i, 5).toString();
            
            writer.write(fullname + "," + username + "," + email + "," + phone + "," + address + "," + password + "\n");
        }
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error saving user data: " + e.getMessage());
    }
}


private void loadUserData() {
    DefaultTableModel model = (DefaultTableModel) TableUsers.getModel();
    model.setRowCount(0); 

    try (java.util.Scanner scanner = new java.util.Scanner(new java.io.File("clients.txt"))) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");
            if (parts.length == 6) {
                String fullname = parts[0];
                String username = parts[1];
                String email = parts[2];
                String phone = parts[3];
                String address = parts[4];
                String password = parts[5];

                model.addRow(new Object[]{fullname, username, email, phone, address, password});
            }
        }
    } catch (Exception e) {
        System.out.println("No client data found: " + e.getMessage());
    }
}

    

 DefaultTableModel waterTableModel;


private void saveWaterBillsToFile() {
    try (PrintWriter pw = new PrintWriter(new FileWriter("water_bills.txt"))) {
        DefaultTableModel model = (DefaultTableModel) tblWaterBill.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            String client = model.getValueAt(i, 0).toString();
            String month = model.getValueAt(i, 1).toString();
            String prev = model.getValueAt(i, 2).toString();
            String curr = model.getValueAt(i, 3).toString();
            String usage = model.getValueAt(i, 4).toString();
            String total = model.getValueAt(i, 5).toString();
            String status = model.getValueAt(i, 6).toString();

            pw.println(client + "," + month + "," + prev + "," + curr + "," + usage + "," + total + "," + status);
        }
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error saving water bills: " + ex.getMessage());
    }
}


private void loadWaterBillsFromFile() {
    DefaultTableModel model = (DefaultTableModel) tblWaterBill.getModel();
    File file = new File("water_bills.txt");
    model.setRowCount(0);


    if (!file.exists()) return; 

    try (Scanner sc = new Scanner(file)) {
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] data = line.split(",");
            if (data.length == 7) { 
                model.addRow(data);
            }
        }
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error loading water bills: " + ex.getMessage());
    }
}


private DefaultTableModel electricTableModel;


private void saveElectricBillsToFile() {
    try (PrintWriter pw = new PrintWriter(new FileWriter("electric_bills.txt"))) {
        DefaultTableModel model = (DefaultTableModel) tblElectricBill.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            String client = model.getValueAt(i, 0).toString();
            String month = model.getValueAt(i, 1).toString();
            String prev = model.getValueAt(i, 2).toString();
            String curr = model.getValueAt(i, 3).toString();
            String usage = model.getValueAt(i, 4).toString();
            String total = model.getValueAt(i, 5).toString();
            String status = model.getValueAt(i, 6).toString();

            pw.println(client + "," + month + "," + prev + "," + curr + "," + usage + "," + total + "," + status);
        }
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error saving electric bills: " + ex.getMessage());
    }
}


private void loadElectricBillsFromFile() {
    DefaultTableModel model = (DefaultTableModel) tblElectricBill.getModel();
    File file = new File("electric_bills.txt");
    model.setRowCount(0);


    if (!file.exists()) return; 

    try (Scanner sc = new Scanner(file)) {
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] data = line.split(",");
            if (data.length == 7) { 
                model.addRow(data);
            }
        }
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error loading electric bills: " + ex.getMessage());
    }
}



private void saveTransaction(String client, String type, String month, String paymentMethod, double paidAmount) {
    DefaultTableModel transModel = (DefaultTableModel) tblTransaction.getModel();

    
    String date = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new java.util.Date());

    // Add to transaction table
    transModel.addRow(new Object[]{
        client,
        type,
        month,
        paymentMethod,
        "₱" + String.format("%.2f", paidAmount),
        date
    });

    // Save permanently to file
    try (PrintWriter pw = new PrintWriter(new FileWriter("transactions.txt", true))) {
        pw.println(client + "," + type + "," + month + "," + paymentMethod + "," +
                   "₱" + String.format("%.2f", paidAmount) + "," + date);
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error saving transaction: " + ex.getMessage());
    }
}












private void showBillPopup(String client, String type, DefaultTableModel model) {
    // Theme
    Color themeBg = new Color(80, 125, 208);
    Color white = Color.WHITE;
    Font font = new Font("Banshrift", Font.PLAIN, 12);

    // Frame setup
    JFrame popup = new JFrame("Billing for " + client + " - " + type);
    popup.setSize(850, 420);
    popup.setLocationRelativeTo(this);

    JPanel root = new JPanel(new BorderLayout(10, 10));
    root.setBackground(themeBg);
    root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
    popup.setContentPane(root);

    JLabel title = new JLabel("Billing for " + client + " — " + type);
    title.setFont(font.deriveFont(Font.BOLD, 14f));
    title.setForeground(white);
    root.add(title, BorderLayout.NORTH);

    DefaultTableModel popupModel = new DefaultTableModel(
        new String[]{"Client", "Month", "Previous", "Current", "Usage", "Total", "Status"}, 0
    );

    for (int i = 0; i < model.getRowCount(); i++) {
        String rowClient = model.getValueAt(i, 0).toString().trim();
        if (rowClient.equalsIgnoreCase(client.trim())) {
            popupModel.addRow(new Object[]{
                model.getValueAt(i, 0),
                model.getValueAt(i, 1),
                model.getValueAt(i, 2),
                model.getValueAt(i, 3),
                model.getValueAt(i, 4),
                model.getValueAt(i, 5),
                model.getValueAt(i, 6)
            });
        }
    }

    JTable table = new JTable(popupModel);
    table.setFont(font);
    table.setRowHeight(26);
    table.setGridColor(Color.BLACK);
    table.setShowGrid(true);
    table.setSelectionBackground(themeBg.darker());
    table.setSelectionForeground(white);
    table.setBackground(white);
    table.setForeground(Color.BLACK);

    JTableHeader header = table.getTableHeader();
    header.setBackground(themeBg);
    header.setForeground(white);
    header.setFont(font.deriveFont(Font.BOLD, 12f));
    header.setReorderingAllowed(false);

    JScrollPane scrollPane = new JScrollPane(table);
    scrollPane.setBorder(BorderFactory.createLineBorder(themeBg.darker(), 2));
    root.add(scrollPane, BorderLayout.CENTER);

    // Button setup
    JButton btnConfirm = new JButton("Confirm Payment");
    btnConfirm.setFont(font);
    btnConfirm.setBackground(white);
    btnConfirm.setForeground(themeBg);
    btnConfirm.setFocusPainted(false);

    JButton btnClose = new JButton("Close");
    btnClose.setFont(font);
    btnClose.setBackground(white);
    btnClose.setForeground(themeBg);
    btnClose.setFocusPainted(false);

    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
    bottomPanel.setBackground(themeBg);
    bottomPanel.add(btnClose);
    bottomPanel.add(btnConfirm);
    root.add(bottomPanel, BorderLayout.SOUTH);

    // Close button
    btnClose.addActionListener(a -> popup.dispose());

    // Confirm button logic (kept the same)
    btnConfirm.addActionListener(e -> {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(popup, "Please select a bill first!");
            return;
        }

        String month = table.getValueAt(selectedRow, 1).toString().trim();
        String amountStr = table.getValueAt(selectedRow, 5).toString().trim()
            .replace("₱", "").replace(",", "").replace(" ", "");

        double totalAmount;
        try {
            totalAmount = Double.parseDouble(amountStr);
            if (totalAmount <= 0) {
                JOptionPane.showMessageDialog(popup, "Total amount must be greater than 0.", "Invalid Amount", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(popup, "Please enter a valid numeric amount.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            popup,
            "Proceed to payment for " + client + " (" + type + ", " + month + ")?",
            "Confirm Payment",
            JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) return;

        String[] methods = {"Cash", "GCash", "PayMaya", "Bank Transfer"};
        String paymentMethod = (String) JOptionPane.showInputDialog(
            popup,
            "Select Payment Method:",
            "Payment Options",
            JOptionPane.QUESTION_MESSAGE,
            null,
            methods,
            methods[0]
        );
        if (paymentMethod == null) return;

        String phone = "";
        if (!paymentMethod.equals("Cash")) {
            phone = JOptionPane.showInputDialog(popup, "Enter Phone Number (11 digits):");
            if (phone == null || !phone.matches("\\d{11}")) {
                JOptionPane.showMessageDialog(popup, "Invalid phone number! Must be 11 digits.");
                return;
            }
        }

        double paidAmount = 0;
        while (true) {
            String amountInput = JOptionPane.showInputDialog(popup, "Enter Payment Amount (₱):");
            if (amountInput == null) return;
            try {
                paidAmount = Double.parseDouble(amountInput);
                if (paidAmount < totalAmount) {
                    JOptionPane.showMessageDialog(popup, "Amount too low. Bill is ₱" + totalAmount);
                    continue;
                }
                break;
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(popup, "Invalid number. Try again.");
            }
        }

        String date = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new java.util.Date());

        JTable targetTable = type.equals("Water Bill") ? tblWaterBill : tblElectricBill;
        DefaultTableModel targetModel = (DefaultTableModel) targetTable.getModel();
        boolean updated = false;

        for (int i = 0; i < targetModel.getRowCount(); i++) {
            String mainClient = targetModel.getValueAt(i, 0).toString().trim();
            String mainMonth = targetModel.getValueAt(i, 1).toString().trim();

            if (mainClient.equalsIgnoreCase(client.trim()) && mainMonth.equalsIgnoreCase(month)) {
                targetModel.setValueAt("Paid", i, 6);
                updated = true;
                break;
            }
        }

        if (updated) {
            if (type.equals("Water Bill")) saveWaterBillsToFile();
            else saveElectricBillsToFile();

            JOptionPane.showMessageDialog(popup,
                "Payment Successful!","Transaction Complete",
                JOptionPane.INFORMATION_MESSAGE
            );

            DefaultTableModel transModel = (DefaultTableModel) tblTransaction.getModel();
            transModel.addRow(new Object[]{
                client,
                type,
                month,
                paymentMethod,
                "₱" + String.format("%.2f", paidAmount),
                date
            });

            try (FileWriter fw = new FileWriter("transactions.txt", true);
                 PrintWriter pw = new PrintWriter(fw)) {
                pw.println(client + "," + type + "," + month + "," + paymentMethod + "," +
                           "₱" + String.format("%.2f", paidAmount) + "," + date);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(popup, "⚠ Failed to save transaction file.");
            }

        } else {
            JOptionPane.showMessageDialog(popup, "⚠ Failed to update main table — no matching record found.");
        }

        table.setValueAt("Paid", selectedRow, 6);
    });

    popup.setVisible(true);
}





    
    
    

    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDesktopPane1 = new javax.swing.JDesktopPane();
        jPanel2 = new javax.swing.JPanel();
        lobbyPanel = new javax.swing.JPanel();
        rightPanel = new javax.swing.JPanel();
        users = new javax.swing.JPanel();
        user1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        tfname = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        tfaddress = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        tfphone = new javax.swing.JTextField();
        btnclear = new javax.swing.JButton();
        btnadd = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        tfemail = new javax.swing.JTextField();
        btndelete = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        tfpassword = new javax.swing.JPasswordField();
        jLabel12 = new javax.swing.JLabel();
        tfusername = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        TableUsers = new javax.swing.JTable();
        checkout = new javax.swing.JPanel();
        checkout1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        scrollTransactions = new javax.swing.JScrollPane();
        tblTransaction = new javax.swing.JTable();
        txtTotalAmount = new javax.swing.JLabel();
        btnbilltype = new javax.swing.JButton();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel22 = new javax.swing.JLabel();
        electricbills = new javax.swing.JPanel();
        electric1 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        txtClientName1 = new javax.swing.JTextField();
        btnComputeElectric = new javax.swing.JButton();
        jLabel25 = new javax.swing.JLabel();
        txtPreviousReading1 = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        txtCurrentReading1 = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        txtUsage1 = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblElectricBill = new javax.swing.JTable();
        btnAddElectric = new javax.swing.JButton();
        addbtn3 = new javax.swing.JButton();
        jLabel29 = new javax.swing.JLabel();
        clearbtn1 = new javax.swing.JButton();
        cbClientName2 = new javax.swing.JComboBox<>();
        jLabel30 = new javax.swing.JLabel();
        tfResult1 = new javax.swing.JTextField();
        jLabel32 = new javax.swing.JLabel();
        cbMonthElectric = new javax.swing.JComboBox<>();
        waterbills = new javax.swing.JPanel();
        water1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtClientName = new javax.swing.JTextField();
        btnCompute = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        txtPreviousReading = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtCurrentReading = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        txtUsage = new javax.swing.JTextField();
        jSeparator2 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblWaterBill = new javax.swing.JTable();
        addbtn = new javax.swing.JButton();
        deletebtn = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        clearbtn = new javax.swing.JButton();
        btnSelectClient = new javax.swing.JComboBox<>();
        jLabel20 = new javax.swing.JLabel();
        tfResult = new javax.swing.JTextField();
        jLabel31 = new javax.swing.JLabel();
        cbMonthWater = new javax.swing.JComboBox<>();
        background = new javax.swing.JPanel();
        checkoutbtn = new javax.swing.JButton();
        waterbillsbtn = new javax.swing.JButton();
        logoutBtn = new javax.swing.JButton();
        electricbillsbtn = new javax.swing.JButton();
        manageusersbtn = new javax.swing.JButton();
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

        rightPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        users.setBackground(new java.awt.Color(80, 125, 208));
        users.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        users.setDoubleBuffered(false);
        users.setEnabled(false);
        users.setFocusCycleRoot(true);
        users.setFocusable(false);

        user1.setBackground(new java.awt.Color(80, 125, 208));
        user1.setPreferredSize(new java.awt.Dimension(1000, 662));

        jLabel1.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Full Name");

        tfname.setBackground(new java.awt.Color(82, 132, 255));
        tfname.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel6.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Address");

        tfaddress.setBackground(new java.awt.Color(82, 132, 255));
        tfaddress.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfaddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfaddressActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Phone");

        tfphone.setBackground(new java.awt.Color(82, 132, 255));
        tfphone.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfphone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfphoneActionPerformed(evt);
            }
        });
        tfphone.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tfphoneKeyTyped(evt);
            }
        });

        btnclear.setBackground(new java.awt.Color(82, 132, 255));
        btnclear.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnclear.setForeground(new java.awt.Color(255, 255, 255));
        btnclear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clean.png"))); // NOI18N
        btnclear.setText("Clear");
        btnclear.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnclear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnclearActionPerformed(evt);
            }
        });

        btnadd.setBackground(new java.awt.Color(82, 132, 255));
        btnadd.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnadd.setForeground(new java.awt.Color(255, 255, 255));
        btnadd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/add.png"))); // NOI18N
        btnadd.setText("Add");
        btnadd.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Email");

        tfemail.setBackground(new java.awt.Color(82, 132, 255));
        tfemail.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfemail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfemailActionPerformed(evt);
            }
        });

        btndelete.setBackground(new java.awt.Color(82, 132, 255));
        btndelete.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        btndelete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/bin.png"))); // NOI18N
        btndelete.setText("Delete");
        btndelete.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btndelete.setFocusable(false);
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Create New User");

        jLabel10.setBackground(new java.awt.Color(255, 255, 255));
        jLabel10.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Information");

        jLabel11.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Password");

        tfpassword.setBackground(new java.awt.Color(82, 132, 255));
        tfpassword.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfpassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfpasswordActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Username");

        tfusername.setBackground(new java.awt.Color(82, 132, 255));
        tfusername.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfusername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfusernameActionPerformed(evt);
            }
        });

        jScrollPane3.setBackground(new java.awt.Color(82, 132, 255));
        jScrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane3.setFocusable(false);
        jScrollPane3.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N

        TableUsers.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        TableUsers.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        TableUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Full Name", "Username", "Address", "Phone", "Email", "Password"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TableUsers.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        TableUsers.setFocusable(false);
        TableUsers.setGridColor(new java.awt.Color(0, 0, 0));
        TableUsers.setRowMargin(1);
        TableUsers.setShowGrid(true);
        jScrollPane3.setViewportView(TableUsers);
        if (TableUsers.getColumnModel().getColumnCount() > 0) {
            TableUsers.getColumnModel().getColumn(0).setResizable(false);
            TableUsers.getColumnModel().getColumn(1).setResizable(false);
            TableUsers.getColumnModel().getColumn(2).setResizable(false);
            TableUsers.getColumnModel().getColumn(3).setResizable(false);
            TableUsers.getColumnModel().getColumn(4).setResizable(false);
            TableUsers.getColumnModel().getColumn(5).setResizable(false);
        }

        javax.swing.GroupLayout user1Layout = new javax.swing.GroupLayout(user1);
        user1.setLayout(user1Layout);
        user1Layout.setHorizontalGroup(
            user1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(user1Layout.createSequentialGroup()
                .addGroup(user1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(user1Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(user1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel12)
                            .addComponent(tfemail)
                            .addComponent(tfphone)
                            .addComponent(tfaddress)
                            .addComponent(tfname, javax.swing.GroupLayout.DEFAULT_SIZE, 422, Short.MAX_VALUE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6)
                            .addComponent(jLabel1)
                            .addComponent(jLabel8)
                            .addComponent(jLabel11)
                            .addComponent(tfpassword)
                            .addComponent(tfusername)))
                    .addGroup(user1Layout.createSequentialGroup()
                        .addGap(96, 96, 96)
                        .addComponent(btnadd, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)
                        .addComponent(btnclear, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(user1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(user1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(user1Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btndelete, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 617, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        user1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnadd, btnclear, btndelete});

        user1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {tfaddress, tfemail, tfname, tfpassword, tfphone, tfusername});

        user1Layout.setVerticalGroup(
            user1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(user1Layout.createSequentialGroup()
                .addGroup(user1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(user1Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jLabel9)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(9, 9, 9)
                        .addComponent(tfname, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfusername, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfaddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfphone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfemail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfpassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addGroup(user1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnadd, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnclear, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(user1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(user1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(btndelete, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 552, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 665, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        user1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnadd, btnclear, btndelete});

        user1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {tfaddress, tfemail, tfname, tfpassword, tfphone, tfusername});

        javax.swing.GroupLayout usersLayout = new javax.swing.GroupLayout(users);
        users.setLayout(usersLayout);
        usersLayout.setHorizontalGroup(
            usersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(usersLayout.createSequentialGroup()
                .addComponent(user1, javax.swing.GroupLayout.PREFERRED_SIZE, 1173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 15, Short.MAX_VALUE))
        );
        usersLayout.setVerticalGroup(
            usersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(user1, javax.swing.GroupLayout.PREFERRED_SIZE, 657, Short.MAX_VALUE)
        );

        rightPanel.add(users, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1190, -1));

        checkout.setBackground(new java.awt.Color(80, 125, 208));
        checkout.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        checkout.setDoubleBuffered(false);
        checkout.setEnabled(false);
        checkout.setFocusCycleRoot(true);
        checkout.setFocusable(false);

        checkout1.setBackground(new java.awt.Color(80, 125, 208));

        jLabel4.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Billing Transactions");

        jLabel14.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Pay the Bill");

        scrollTransactions.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N

        tblTransaction.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        tblTransaction.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Client", "Bill Type", "Month", "Method", "Amount", "Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblTransaction.setFocusable(false);
        tblTransaction.setRowMargin(1);
        scrollTransactions.setViewportView(tblTransaction);
        if (tblTransaction.getColumnModel().getColumnCount() > 0) {
            tblTransaction.getColumnModel().getColumn(0).setResizable(false);
            tblTransaction.getColumnModel().getColumn(1).setResizable(false);
            tblTransaction.getColumnModel().getColumn(2).setResizable(false);
            tblTransaction.getColumnModel().getColumn(3).setResizable(false);
            tblTransaction.getColumnModel().getColumn(4).setResizable(false);
            tblTransaction.getColumnModel().getColumn(5).setResizable(false);
        }

        txtTotalAmount.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        txtTotalAmount.setForeground(new java.awt.Color(255, 255, 255));

        btnbilltype.setBackground(new java.awt.Color(82, 132, 255));
        btnbilltype.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        btnbilltype.setForeground(new java.awt.Color(255, 255, 255));
        btnbilltype.setText("Click Here");
        btnbilltype.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbilltypeActionPerformed(evt);
            }
        });

        jSeparator4.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel22.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Transaction History");

        javax.swing.GroupLayout checkout1Layout = new javax.swing.GroupLayout(checkout1);
        checkout1.setLayout(checkout1Layout);
        checkout1Layout.setHorizontalGroup(
            checkout1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(checkout1Layout.createSequentialGroup()
                .addGroup(checkout1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, checkout1Layout.createSequentialGroup()
                        .addComponent(btnbilltype)
                        .addGap(120, 120, 120))
                    .addGroup(checkout1Layout.createSequentialGroup()
                        .addGroup(checkout1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(checkout1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(checkout1Layout.createSequentialGroup()
                                .addGap(42, 42, 42)
                                .addComponent(txtTotalAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(checkout1Layout.createSequentialGroup()
                                .addGap(108, 108, 108)
                                .addComponent(jLabel14)))
                        .addGap(63, 63, 63)))
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(checkout1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(checkout1Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(scrollTransactions, javax.swing.GroupLayout.PREFERRED_SIZE, 832, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(checkout1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        checkout1Layout.setVerticalGroup(
            checkout1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(checkout1Layout.createSequentialGroup()
                .addGroup(checkout1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(checkout1Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel14)
                        .addGap(18, 18, 18)
                        .addComponent(btnbilltype)
                        .addGap(359, 359, 359)
                        .addComponent(txtTotalAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(checkout1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(scrollTransactions, javax.swing.GroupLayout.PREFERRED_SIZE, 573, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(29, Short.MAX_VALUE))
            .addComponent(jSeparator4)
        );

        javax.swing.GroupLayout checkoutLayout = new javax.swing.GroupLayout(checkout);
        checkout.setLayout(checkoutLayout);
        checkoutLayout.setHorizontalGroup(
            checkoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(checkoutLayout.createSequentialGroup()
                .addComponent(checkout1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 13, Short.MAX_VALUE))
        );
        checkoutLayout.setVerticalGroup(
            checkoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(checkoutLayout.createSequentialGroup()
                .addComponent(checkout1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 2, Short.MAX_VALUE))
        );

        rightPanel.add(checkout, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1190, 660));

        electricbills.setBackground(new java.awt.Color(80, 125, 208));
        electricbills.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        electric1.setBackground(new java.awt.Color(80, 125, 208));

        jLabel23.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Manage Electric Billing");

        jLabel24.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Select a Client");

        txtClientName1.setBackground(new java.awt.Color(82, 132, 255));
        txtClientName1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnComputeElectric.setBackground(new java.awt.Color(82, 132, 255));
        btnComputeElectric.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnComputeElectric.setForeground(new java.awt.Color(255, 255, 255));
        btnComputeElectric.setText("Compute Bill");
        btnComputeElectric.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnComputeElectric.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnComputeElectric.setFocusable(false);
        btnComputeElectric.setPreferredSize(new java.awt.Dimension(67, 26));
        btnComputeElectric.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnComputeElectricActionPerformed(evt);
            }
        });

        jLabel25.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Client's Name");

        txtPreviousReading1.setBackground(new java.awt.Color(82, 132, 255));
        txtPreviousReading1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel26.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));

        txtCurrentReading1.setBackground(new java.awt.Color(82, 132, 255));
        txtCurrentReading1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtCurrentReading1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCurrentReading1ActionPerformed(evt);
            }
        });

        jLabel27.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("Current Reading");

        jLabel28.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("Electric Usage (kWh)");

        txtUsage1.setBackground(new java.awt.Color(82, 132, 255));
        txtUsage1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jSeparator3.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jScrollPane2.setBackground(new java.awt.Color(82, 132, 255));
        jScrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane2.setFocusable(false);
        jScrollPane2.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N

        tblElectricBill.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        tblElectricBill.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Client Name", "Month", "Previous Reading (kWh)", "Current Reading (kWh)", "Usage (kWh)", "Total Bill", "Status"
            }
        ));
        tblElectricBill.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblElectricBill.setFocusable(false);
        tblElectricBill.setGridColor(new java.awt.Color(0, 0, 0));
        tblElectricBill.setRowMargin(1);
        tblElectricBill.setShowGrid(true);
        jScrollPane2.setViewportView(tblElectricBill);
        if (tblElectricBill.getColumnModel().getColumnCount() > 0) {
            tblElectricBill.getColumnModel().getColumn(0).setResizable(false);
            tblElectricBill.getColumnModel().getColumn(1).setResizable(false);
            tblElectricBill.getColumnModel().getColumn(2).setResizable(false);
            tblElectricBill.getColumnModel().getColumn(3).setResizable(false);
            tblElectricBill.getColumnModel().getColumn(4).setResizable(false);
            tblElectricBill.getColumnModel().getColumn(5).setResizable(false);
        }

        btnAddElectric.setBackground(new java.awt.Color(82, 132, 255));
        btnAddElectric.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnAddElectric.setForeground(new java.awt.Color(255, 255, 255));
        btnAddElectric.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/add.png"))); // NOI18N
        btnAddElectric.setText("Add");
        btnAddElectric.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnAddElectric.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAddElectric.setFocusable(false);
        btnAddElectric.setMaximumSize(new java.awt.Dimension(1999, 1999));
        btnAddElectric.setMinimumSize(new java.awt.Dimension(0, 0));
        btnAddElectric.setPreferredSize(new java.awt.Dimension(67, 26));
        btnAddElectric.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddElectricActionPerformed(evt);
            }
        });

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

        jLabel29.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setText("Information");

        clearbtn1.setBackground(new java.awt.Color(82, 132, 255));
        clearbtn1.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        clearbtn1.setForeground(new java.awt.Color(255, 255, 255));
        clearbtn1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clean.png"))); // NOI18N
        clearbtn1.setText("Clear");
        clearbtn1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        clearbtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clearbtn1.setFocusable(false);
        clearbtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearbtn1ActionPerformed(evt);
            }
        });

        cbClientName2.setBackground(new java.awt.Color(82, 132, 255));
        cbClientName2.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        cbClientName2.setForeground(new java.awt.Color(255, 255, 255));
        cbClientName2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Click here" }));
        cbClientName2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        cbClientName2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbClientName2.setFocusable(false);
        cbClientName2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbClientName2ActionPerformed(evt);
            }
        });

        jLabel30.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setText("Previous Reading");

        tfResult1.setBackground(new java.awt.Color(82, 132, 255));
        tfResult1.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        tfResult1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel32.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(255, 255, 255));
        jLabel32.setText("Select a Month");

        cbMonthElectric.setBackground(new java.awt.Color(82, 132, 255));
        cbMonthElectric.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        cbMonthElectric.setForeground(new java.awt.Color(255, 255, 255));
        cbMonthElectric.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Click here" }));
        cbMonthElectric.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        cbMonthElectric.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbMonthElectric.setFocusable(false);

        javax.swing.GroupLayout electric1Layout = new javax.swing.GroupLayout(electric1);
        electric1.setLayout(electric1Layout);
        electric1Layout.setHorizontalGroup(
            electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(electric1Layout.createSequentialGroup()
                .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(electric1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(electric1Layout.createSequentialGroup()
                                .addComponent(jLabel26)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtCurrentReading1, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtPreviousReading1, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtClientName1, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtUsage1)
                                    .addGroup(electric1Layout.createSequentialGroup()
                                        .addComponent(btnComputeElectric, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(tfResult1))
                                    .addGroup(electric1Layout.createSequentialGroup()
                                        .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel30)
                                            .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel28))
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(electric1Layout.createSequentialGroup()
                                .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel25)
                                        .addComponent(cbClientName2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(35, 35, 35)
                                .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbMonthElectric, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel32))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(36, 36, 36))
                    .addGroup(electric1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel23)
                        .addGap(207, 207, 207))
                    .addGroup(electric1Layout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addComponent(clearbtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(80, 80, 80)
                        .addComponent(btnAddElectric, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(electric1Layout.createSequentialGroup()
                        .addComponent(jLabel29)
                        .addGap(384, 384, 384)
                        .addComponent(addbtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 617, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42))
        );

        electric1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {addbtn3, btnAddElectric, clearbtn1});

        electric1Layout.setVerticalGroup(
            electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 663, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(electric1Layout.createSequentialGroup()
                .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(electric1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel29)
                            .addComponent(addbtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 552, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(electric1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(electric1Layout.createSequentialGroup()
                                .addComponent(jLabel24)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cbClientName2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(electric1Layout.createSequentialGroup()
                                .addComponent(jLabel32)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cbMonthElectric, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(txtClientName1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(electric1Layout.createSequentialGroup()
                                .addGap(100, 100, 100)
                                .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(electric1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtPreviousReading1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(txtCurrentReading1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtUsage1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(34, 34, 34)
                        .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfResult1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnComputeElectric, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(electric1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAddElectric, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(clearbtn1))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        electric1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {addbtn3, btnAddElectric, btnComputeElectric, clearbtn1});

        javax.swing.GroupLayout electricbillsLayout = new javax.swing.GroupLayout(electricbills);
        electricbills.setLayout(electricbillsLayout);
        electricbillsLayout.setHorizontalGroup(
            electricbillsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(electricbillsLayout.createSequentialGroup()
                .addComponent(electric1, javax.swing.GroupLayout.PREFERRED_SIZE, 1162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );
        electricbillsLayout.setVerticalGroup(
            electricbillsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(electricbillsLayout.createSequentialGroup()
                .addComponent(electric1, javax.swing.GroupLayout.PREFERRED_SIZE, 653, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 5, Short.MAX_VALUE))
        );

        rightPanel.add(electricbills, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, 1170, 660));

        waterbills.setBackground(new java.awt.Color(80, 125, 208));
        waterbills.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        water1.setBackground(new java.awt.Color(80, 125, 208));
        water1.setPreferredSize(new java.awt.Dimension(1160, 1293));

        jLabel3.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Manage Water Billing");

        jLabel13.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Select a Client");

        txtClientName.setEditable(false);
        txtClientName.setBackground(new java.awt.Color(82, 132, 255));
        txtClientName.setForeground(new java.awt.Color(255, 255, 255));
        txtClientName.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtClientName.setFocusable(false);

        btnCompute.setBackground(new java.awt.Color(82, 132, 255));
        btnCompute.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnCompute.setForeground(new java.awt.Color(255, 255, 255));
        btnCompute.setText("Compute Bill");
        btnCompute.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnCompute.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCompute.setFocusable(false);
        btnCompute.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnComputeActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Client's Name");

        txtPreviousReading.setBackground(new java.awt.Color(82, 132, 255));
        txtPreviousReading.setForeground(new java.awt.Color(255, 255, 255));
        txtPreviousReading.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel16.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));

        txtCurrentReading.setBackground(new java.awt.Color(82, 132, 255));
        txtCurrentReading.setForeground(new java.awt.Color(255, 255, 255));
        txtCurrentReading.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtCurrentReading.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCurrentReadingActionPerformed(evt);
            }
        });

        jLabel17.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Current Reading");

        jLabel18.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("Water Usage (m³)");

        txtUsage.setBackground(new java.awt.Color(82, 132, 255));
        txtUsage.setForeground(new java.awt.Color(255, 255, 255));
        txtUsage.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtUsage.setFocusable(false);

        jSeparator2.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jScrollPane1.setBackground(new java.awt.Color(82, 132, 255));
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane1.setFocusable(false);
        jScrollPane1.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N

        tblWaterBill.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblWaterBill.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        tblWaterBill.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Client Name", "Month", "Previous Reading (m³)", "Current Reading (m³)", "Usage (m³)", "Total Bill", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblWaterBill.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblWaterBill.setRowMargin(1);
        tblWaterBill.setShowGrid(true);
        jScrollPane1.setViewportView(tblWaterBill);
        if (tblWaterBill.getColumnModel().getColumnCount() > 0) {
            tblWaterBill.getColumnModel().getColumn(0).setResizable(false);
            tblWaterBill.getColumnModel().getColumn(1).setResizable(false);
            tblWaterBill.getColumnModel().getColumn(2).setResizable(false);
            tblWaterBill.getColumnModel().getColumn(3).setResizable(false);
            tblWaterBill.getColumnModel().getColumn(4).setResizable(false);
            tblWaterBill.getColumnModel().getColumn(5).setResizable(false);
            tblWaterBill.getColumnModel().getColumn(6).setResizable(false);
        }

        addbtn.setBackground(new java.awt.Color(82, 132, 255));
        addbtn.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        addbtn.setForeground(new java.awt.Color(255, 255, 255));
        addbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/add.png"))); // NOI18N
        addbtn.setText("Add");
        addbtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        addbtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        addbtn.setFocusable(false);
        addbtn.setMaximumSize(new java.awt.Dimension(67, 26));
        addbtn.setMinimumSize(new java.awt.Dimension(67, 26));
        addbtn.setPreferredSize(new java.awt.Dimension(67, 26));
        addbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addbtnActionPerformed(evt);
            }
        });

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

        jLabel19.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Information");

        clearbtn.setBackground(new java.awt.Color(82, 132, 255));
        clearbtn.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        clearbtn.setForeground(new java.awt.Color(255, 255, 255));
        clearbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clean.png"))); // NOI18N
        clearbtn.setText("Clear");
        clearbtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        clearbtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clearbtn.setFocusable(false);
        clearbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearbtnActionPerformed(evt);
            }
        });

        btnSelectClient.setBackground(new java.awt.Color(82, 132, 255));
        btnSelectClient.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        btnSelectClient.setForeground(new java.awt.Color(255, 255, 255));
        btnSelectClient.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Click here" }));
        btnSelectClient.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnSelectClient.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSelectClient.setFocusable(false);
        btnSelectClient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSelectClientActionPerformed(evt);
            }
        });

        jLabel20.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Previous Reading");

        tfResult.setBackground(new java.awt.Color(82, 132, 255));
        tfResult.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        tfResult.setForeground(new java.awt.Color(255, 255, 255));
        tfResult.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tfResult.setFocusable(false);

        jLabel31.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(255, 255, 255));
        jLabel31.setText("Select a Month");

        cbMonthWater.setBackground(new java.awt.Color(82, 132, 255));
        cbMonthWater.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        cbMonthWater.setForeground(new java.awt.Color(255, 255, 255));
        cbMonthWater.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Click here" }));
        cbMonthWater.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        cbMonthWater.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbMonthWater.setFocusable(false);
        cbMonthWater.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbMonthWaterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout water1Layout = new javax.swing.GroupLayout(water1);
        water1.setLayout(water1Layout);
        water1Layout.setHorizontalGroup(
            water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(water1Layout.createSequentialGroup()
                .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(water1Layout.createSequentialGroup()
                        .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(water1Layout.createSequentialGroup()
                                .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(water1Layout.createSequentialGroup()
                                        .addContainerGap()
                                        .addComponent(jLabel3))
                                    .addGroup(water1Layout.createSequentialGroup()
                                        .addGap(12, 12, 12)
                                        .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(water1Layout.createSequentialGroup()
                                                .addComponent(jLabel16)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(txtPreviousReading, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel20)
                                                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel18)
                                                    .addGroup(water1Layout.createSequentialGroup()
                                                        .addGap(58, 58, 58)
                                                        .addComponent(clearbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(70, 70, 70)
                                                        .addComponent(addbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addComponent(txtUsage, javax.swing.GroupLayout.PREFERRED_SIZE, 243, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                        .addGroup(water1Layout.createSequentialGroup()
                                                            .addComponent(btnCompute, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                            .addComponent(tfResult))
                                                        .addComponent(txtCurrentReading, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                            .addGroup(water1Layout.createSequentialGroup()
                                                .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addComponent(jLabel15)
                                                    .addComponent(btnSelectClient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(18, 18, 18)
                                                .addComponent(cbMonthWater, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, water1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(txtClientName, javax.swing.GroupLayout.PREFERRED_SIZE, 409, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18))
                    .addGroup(water1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(water1Layout.createSequentialGroup()
                        .addComponent(jLabel19)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(deletebtn, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 617, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(66, Short.MAX_VALUE))
        );

        water1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {addbtn, btnCompute, clearbtn, deletebtn});

        water1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {txtClientName, txtCurrentReading, txtPreviousReading, txtUsage});

        water1Layout.setVerticalGroup(
            water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(water1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(water1Layout.createSequentialGroup()
                        .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel19)
                            .addComponent(deletebtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 552, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(water1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(jLabel31))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSelectClient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbMonthWater, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(water1Layout.createSequentialGroup()
                                .addGap(150, 150, 150)
                                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(water1Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(txtClientName, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtPreviousReading, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(txtCurrentReading, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(water1Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtUsage, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(tfResult, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(btnCompute, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)))
                                    .addGroup(water1Layout.createSequentialGroup()
                                        .addGap(126, 126, 126)
                                        .addGroup(water1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(addbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(clearbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE))))))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, water1Layout.createSequentialGroup()
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 1059, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        water1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {txtClientName, txtCurrentReading, txtPreviousReading, txtUsage});

        water1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {addbtn, btnCompute, clearbtn, deletebtn});

        javax.swing.GroupLayout waterbillsLayout = new javax.swing.GroupLayout(waterbills);
        waterbills.setLayout(waterbillsLayout);
        waterbillsLayout.setHorizontalGroup(
            waterbillsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(water1, javax.swing.GroupLayout.DEFAULT_SIZE, 1178, Short.MAX_VALUE)
        );
        waterbillsLayout.setVerticalGroup(
            waterbillsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(waterbillsLayout.createSequentialGroup()
                .addComponent(water1, javax.swing.GroupLayout.PREFERRED_SIZE, 655, Short.MAX_VALUE)
                .addContainerGap())
        );

        rightPanel.add(waterbills, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, 1180, 660));

        lobbyPanel.add(rightPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(274, 82, 1190, 660));

        background.setBackground(new java.awt.Color(80, 125, 208));
        background.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        background.setPreferredSize(new java.awt.Dimension(1800, 1800));
        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        checkoutbtn.setBackground(new java.awt.Color(82, 132, 255));
        checkoutbtn.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        checkoutbtn.setForeground(new java.awt.Color(255, 255, 255));
        checkoutbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/transaction.png"))); // NOI18N
        checkoutbtn.setText("Billing Transactions");
        checkoutbtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        checkoutbtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        checkoutbtn.setDefaultCapable(false);
        checkoutbtn.setFocusable(false);
        checkoutbtn.setHideActionText(true);
        checkoutbtn.setOpaque(true);
        checkoutbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkoutbtnActionPerformed(evt);
            }
        });
        background.add(checkoutbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 480, 200, 80));

        waterbillsbtn.setBackground(new java.awt.Color(82, 132, 255));
        waterbillsbtn.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        waterbillsbtn.setForeground(new java.awt.Color(255, 255, 255));
        waterbillsbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/water-bill (1).png"))); // NOI18N
        waterbillsbtn.setText("Manage Water BIlling");
        waterbillsbtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        waterbillsbtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        waterbillsbtn.setFocusable(false);
        waterbillsbtn.setHideActionText(true);
        waterbillsbtn.setOpaque(true);
        background.add(waterbillsbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, 200, 80));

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
        background.add(logoutBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 600, 200, 80));

        electricbillsbtn.setBackground(new java.awt.Color(82, 132, 255));
        electricbillsbtn.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        electricbillsbtn.setForeground(new java.awt.Color(255, 255, 255));
        electricbillsbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/electricity-bill .png"))); // NOI18N
        electricbillsbtn.setText("Manage Electric Billing");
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
        background.add(electricbillsbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 370, 200, 80));

        manageusersbtn.setBackground(new java.awt.Color(82, 132, 255));
        manageusersbtn.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        manageusersbtn.setForeground(new java.awt.Color(255, 255, 255));
        manageusersbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/admin.png"))); // NOI18N
        manageusersbtn.setText("Manage Users");
        manageusersbtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        manageusersbtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        manageusersbtn.setFocusable(false);
        manageusersbtn.setHideActionText(true);
        manageusersbtn.setOpaque(true);
        background.add(manageusersbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 200, 80));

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
        new adminlogin().setVisible(true);
     
    }

    }//GEN-LAST:event_logoutBtnActionPerformed

    private void electricbillsbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_electricbillsbtnActionPerformed
       
    }//GEN-LAST:event_electricbillsbtnActionPerformed

    private void logoutBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutBtnMouseClicked
  
    }//GEN-LAST:event_logoutBtnMouseClicked

    private void checkoutbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkoutbtnActionPerformed
    
    }//GEN-LAST:event_checkoutbtnActionPerformed

    private void tfaddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfaddressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfaddressActionPerformed

    private void tfphoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfphoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfphoneActionPerformed

    private void btnclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclearActionPerformed
        tfname.setText("");
        tfemail.setText("");
        tfaddress.setText("");
        tfphone.setText("");
        tfusername.setText("");

        TableUsers.clearSelection();

        JOptionPane.showMessageDialog(this, "Fields have been cleared!");
    }//GEN-LAST:event_btnclearActionPerformed

    private void btnaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddActionPerformed
        String name = tfname.getText();
        String email = tfemail.getText();
        String phone = tfphone.getText();
        String address = tfaddress.getText();
        String password = tfpassword.getText();
        String username = new String(tfusername.getText());

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty() || password.isEmpty() || username.isEmpty()){
            JOptionPane.showMessageDialog(this,
                "Please enter all fields",
                "Try again",
                JOptionPane.ERROR_MESSAGE);
        } else {
            DefaultTableModel model = (DefaultTableModel) TableUsers.getModel();
            model.addRow(new Object[]{name, username, email, phone, address, password, });

            
            saveUserData();

            
            JOptionPane.showMessageDialog(this, "User added successfully and saved!");

            
            tfname.setText("");
            tfemail.setText("");
            tfphone.setText("");
            tfaddress.setText("");
            tfpassword.setText("");
            tfusername.setText("");

        }
    }//GEN-LAST:event_btnaddActionPerformed

    private void tfemailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfemailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfemailActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed

        DefaultTableModel model = (DefaultTableModel) TableUsers.getModel();

        
        int[] selectedRows = TableUsers.getSelectedRows();

        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one user to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete the selected user(s)?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
           
            for (int i = selectedRows.length - 1; i >= 0; i--) {
                model.removeRow(selectedRows[i]);
            }

            
            saveUserData();

            JOptionPane.showMessageDialog(this, "Selected user(s) deleted successfully!");
        }
    }//GEN-LAST:event_btndeleteActionPerformed

    private void tfpasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfpasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfpasswordActionPerformed

    private void tfusernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfusernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfusernameActionPerformed

    private void btnComputeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComputeActionPerformed
     try {
        
        int usage = Integer.parseInt(txtUsage.getText().trim());
        double ratePerCubicMeter = 25.0;

        
        double bill = usage * ratePerCubicMeter;

        
        tfResult.setText("₱" + String.format("%.2f", bill));

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Please make sure the readings are valid numbers.", 
                                      "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnComputeActionPerformed

    private void addbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addbtnActionPerformed
try { 
    
    if (waterTableModel == null) {
        waterTableModel = (DefaultTableModel) tblWaterBill.getModel();
    }

    
    String clientName = txtClientName.getText().trim();
    String prevReading = txtPreviousReading.getText().trim();
    String currReading = txtCurrentReading.getText().trim();
    String usage = txtUsage.getText().trim();
    String totalBill = tfResult.getText().trim();
    String month = cbMonthWater.getSelectedItem().toString(); 

if (clientName.isEmpty() || usage.isEmpty() || totalBill.isEmpty() || cbMonthWater.getSelectedItem() == null) {
    JOptionPane.showMessageDialog(this,
        "Please select a client, compute the bill, and choose a month before adding!",
        "Incomplete Data", JOptionPane.WARNING_MESSAGE);
    return;
}

    
    if (clientName.isEmpty() || usage.isEmpty() || totalBill.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "Please select a client and compute the bill first before adding!",
            "Incomplete Data", JOptionPane.WARNING_MESSAGE);
        return;
    }

   
    int confirm = JOptionPane.showConfirmDialog(this,
        "Add this billing record for " + clientName + "?",
        "Confirm Add", JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
       
        waterTableModel.addRow(new Object[]{
            clientName, month, prevReading, currReading, usage, totalBill, "Unpaid"
        });

      
        saveWaterBillsToFile();
        

       
        txtClientName.setText("");
        txtPreviousReading.setText("");
        txtCurrentReading.setText("");
        txtUsage.setText("");
        tfResult.setText("");

        JOptionPane.showMessageDialog(this, "Record added successfully!");
        
    }

} catch (Exception ex) {
    ex.printStackTrace();
    JOptionPane.showMessageDialog(this,
        "Error adding record: " + ex.getMessage(),
        "Error", JOptionPane.ERROR_MESSAGE);
}

    }//GEN-LAST:event_addbtnActionPerformed

    private void deletebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletebtnActionPerformed
          DefaultTableModel model = (DefaultTableModel) tblWaterBill.getModel();

        
        int[] selectedRows = tblWaterBill.getSelectedRows();

        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one user to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete the selected user(s)?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            
            for (int i = selectedRows.length - 1; i >= 0; i--) {
                model.removeRow(selectedRows[i]);
            }

            
            saveWaterBillsToFile();

            JOptionPane.showMessageDialog(this, "Selected user(s) deleted successfully!");
        }
    }//GEN-LAST:event_deletebtnActionPerformed

    private void clearbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearbtnActionPerformed
        
           
          txtClientName.setText("");       
            txtPreviousReading.setText("");
            txtCurrentReading.setText("");
            txtUsage.setText("");
            tfResult.setText("");

        tblWaterBill.clearSelection();

        JOptionPane.showMessageDialog(this, "Fields have been cleared!");
    }//GEN-LAST:event_clearbtnActionPerformed

    private void btnSelectClientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelectClientActionPerformed
SelectClientDialog dialog = new SelectClientDialog(this, true);
dialog.setVisible(true);

if (dialog.getSelectedClientName() != null) {
    txtClientName.setText(dialog.getSelectedClientName());

    
    int prevReading = (int)(Math.random() * 100) + 50;
    int currReading = prevReading + (int)(Math.random() * 50) + 10;

    txtPreviousReading.setText(String.valueOf(prevReading));
    txtCurrentReading.setText(String.valueOf(currReading));

   
    int usage = currReading - prevReading;
    txtUsage.setText(String.valueOf(usage));

    tfResult.setText(""); 
}

    }//GEN-LAST:event_btnSelectClientActionPerformed

    private void txtCurrentReadingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCurrentReadingActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCurrentReadingActionPerformed

    private void btnComputeElectricActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComputeElectricActionPerformed
try {
    
    double usage = Double.parseDouble(txtUsage1.getText().trim());
    double ratePerKWh = 12.50; 

   
    double totalBill = usage * ratePerKWh;

    
    tfResult1.setText("₱" + String.format("%.2f", totalBill));

} catch (NumberFormatException ex) {
    JOptionPane.showMessageDialog(this, 
        "Please make sure the readings are valid numbers.", 
        "Error", JOptionPane.ERROR_MESSAGE);
}
    }//GEN-LAST:event_btnComputeElectricActionPerformed

    private void txtCurrentReading1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCurrentReading1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCurrentReading1ActionPerformed

    private void btnAddElectricActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddElectricActionPerformed
try { 
    
    if (electricTableModel == null) {
        electricTableModel = (DefaultTableModel) tblElectricBill.getModel();
    }

   
    String clientName = txtClientName1.getText().trim();
    String prevReading = txtPreviousReading1.getText().trim();
    String currReading = txtCurrentReading1.getText().trim();
    String usage = txtUsage1.getText().trim();
    String totalBill = tfResult1.getText().trim();
    String month = cbMonthElectric.getSelectedItem().toString(); 

 
    if (clientName.isEmpty() || usage.isEmpty() || totalBill.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "Please select a client and compute the bill first before adding!",
            "Incomplete Data", JOptionPane.WARNING_MESSAGE);
        return;
    }

if (clientName.isEmpty() || usage.isEmpty() || totalBill.isEmpty() || cbMonthElectric.getSelectedItem() == null) {
    JOptionPane.showMessageDialog(this,
        "Please select a client, compute the bill, and choose a month before adding!",
        "Incomplete Data", JOptionPane.WARNING_MESSAGE);
    return;
}

  
    int confirm = JOptionPane.showConfirmDialog(this,
        "Add this billing record for " + clientName + "?",
        "Confirm Add", JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        
        electricTableModel.addRow(new Object[]{
            clientName, month, prevReading, currReading, usage, totalBill, "Unpaid"
        });

     
        saveElectricBillsToFile();

       
        txtClientName1.setText("");
        txtPreviousReading1.setText("");
        txtCurrentReading1.setText("");
        txtUsage1.setText("");
        tfResult1.setText("");

        JOptionPane.showMessageDialog(this, "Record added successfully!");
    }

} catch (Exception ex) {
    ex.printStackTrace();
    JOptionPane.showMessageDialog(this,
        "Error adding record: " + ex.getMessage(),
        "Error", JOptionPane.ERROR_MESSAGE);
}

    }//GEN-LAST:event_btnAddElectricActionPerformed

    private void addbtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addbtn3ActionPerformed
                 DefaultTableModel model = (DefaultTableModel) tblElectricBill.getModel();

        
        int[] selectedRows = tblElectricBill.getSelectedRows();

        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one user to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete the selected user(s)?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
           
            for (int i = selectedRows.length - 1; i >= 0; i--) {
                model.removeRow(selectedRows[i]);
            }

            
            saveElectricBillsToFile();

            JOptionPane.showMessageDialog(this, "Selected user(s) deleted successfully!");
        }
    }//GEN-LAST:event_addbtn3ActionPerformed

    private void clearbtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearbtn1ActionPerformed
            txtClientName1.setText("");       
            txtPreviousReading1.setText("");
            txtCurrentReading1.setText("");
            txtUsage1.setText("");
            tfResult1.setText("");

        tblElectricBill.clearSelection();

        JOptionPane.showMessageDialog(this, "Fields have been cleared!");

    }//GEN-LAST:event_clearbtn1ActionPerformed

    private void cbClientName2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbClientName2ActionPerformed
SelectClientDialog dialog = new SelectClientDialog(this, true);
dialog.setVisible(true);

if (dialog.getSelectedClientName() != null) {
    txtClientName1.setText(dialog.getSelectedClientName());


    int prevReading = (int)(Math.random() * 100) + 50;
    int currReading = prevReading + (int)(Math.random() * 50) + 10;

    txtPreviousReading1.setText(String.valueOf(prevReading));
    txtCurrentReading1.setText(String.valueOf(currReading));


    int usage = currReading - prevReading;
    txtUsage1.setText(String.valueOf(usage));

    tfResult1.setText(""); 
}

    }//GEN-LAST:event_cbClientName2ActionPerformed

    private void cbMonthWaterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbMonthWaterActionPerformed

    }//GEN-LAST:event_cbMonthWaterActionPerformed

    private void btnbilltypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbilltypeActionPerformed
 
UIManager.put("OptionPane.background", new Color(80, 125, 208));
UIManager.put("Panel.background", new Color(80, 125, 208));
UIManager.put("OptionPane.messageForeground", Color.WHITE);
UIManager.put("OptionPane.messageFont", new Font("Bahnschrift", Font.PLAIN, 12));
UIManager.put("Button.background", Color.WHITE);
UIManager.put("Button.foreground", new Color(80, 125, 208));
UIManager.put("Button.font", new Font("Bahnschrift", Font.PLAIN, 12));

String[] billTypes = {"Water Bill", "Electric Bill"};
String selectedType = (String) JOptionPane.showInputDialog(
    this,
    "Select Bill Type:",
    "Choose Bill Type",
    JOptionPane.QUESTION_MESSAGE,
    null,
    billTypes,
    billTypes[0]
);

if (selectedType == null) return;

String client = "";
boolean found = false;


while (true) {
    client = JOptionPane.showInputDialog(this, "Enter Client Name:");
    if (client == null) return; 
    if (client.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter a valid client name!");
        continue;
    }


    if (selectedType.equals("Water Bill")) {
        DefaultTableModel model = (DefaultTableModel) tblWaterBill.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equalsIgnoreCase(client)) {
                found = true;
                break;
            }
        }
        if (found) break;
        else JOptionPane.showMessageDialog(this, "⚠️ Client name not found in Water Bills! Try again.");
    }
    else if (selectedType.equals("Electric Bill")) {
        DefaultTableModel model = (DefaultTableModel) tblElectricBill.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equalsIgnoreCase(client)) {
                found = true;
                break;
            }
        }
        if (found) break;
        else JOptionPane.showMessageDialog(this, "⚠️ Client name not found in Electric Bills! Try again.");
    }
}


DefaultTableModel filteredModel = new DefaultTableModel();
filteredModel.setColumnIdentifiers(new String[]{"Client", "Month", "Prev", "Curr", "Usage", "Total", "Status"});

if (selectedType.equals("Water Bill")) {
    DefaultTableModel model = (DefaultTableModel) tblWaterBill.getModel();
    for (int i = 0; i < model.getRowCount(); i++) {
        if (model.getValueAt(i, 0).toString().equalsIgnoreCase(client)) {
            filteredModel.addRow(new Object[]{
                model.getValueAt(i, 0),
                model.getValueAt(i, 1),
                model.getValueAt(i, 2),
                model.getValueAt(i, 3),
                model.getValueAt(i, 4),
                model.getValueAt(i, 5),
                model.getValueAt(i, 6)
            });
        }
    }
    showBillPopup(client, "Water Bill", filteredModel);
}
else if (selectedType.equals("Electric Bill")) {
    DefaultTableModel model = (DefaultTableModel) tblElectricBill.getModel();
    for (int i = 0; i < model.getRowCount(); i++) {
        if (model.getValueAt(i, 0).toString().equalsIgnoreCase(client)) {
            filteredModel.addRow(new Object[]{
                model.getValueAt(i, 0),
                model.getValueAt(i, 1),
                model.getValueAt(i, 2),
                model.getValueAt(i, 3),
                model.getValueAt(i, 4),
                model.getValueAt(i, 5),
                model.getValueAt(i, 6)
            });
        }
    }
    showBillPopup(client, "Electric Bill", filteredModel);
}

    }//GEN-LAST:event_btnbilltypeActionPerformed

    private void tfphoneKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfphoneKeyTyped
         char c = evt.getKeyChar();
        if (!Character.isDigit(c)){
            evt.consume();
        }
    }//GEN-LAST:event_tfphoneKeyTyped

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
    private javax.swing.JTable TableUsers;
    private javax.swing.JButton addbtn;
    private javax.swing.JButton addbtn3;
    private javax.swing.JPanel background;
    private javax.swing.JButton btnAddElectric;
    private javax.swing.JButton btnCompute;
    private javax.swing.JButton btnComputeElectric;
    private javax.swing.JComboBox<String> btnSelectClient;
    private javax.swing.JButton btnadd;
    private javax.swing.JButton btnbilltype;
    private javax.swing.JButton btnclear;
    private javax.swing.JButton btndelete;
    private javax.swing.JComboBox<String> cbClientName2;
    private javax.swing.JComboBox<String> cbMonthElectric;
    private javax.swing.JComboBox<String> cbMonthWater;
    private javax.swing.JPanel checkout;
    private javax.swing.JPanel checkout1;
    private javax.swing.JButton checkoutbtn;
    private javax.swing.JButton clearbtn;
    private javax.swing.JButton clearbtn1;
    private javax.swing.JButton deletebtn;
    private javax.swing.JPanel electric1;
    private javax.swing.JPanel electricbills;
    private javax.swing.JButton electricbillsbtn;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JPanel lobbyPanel;
    private javax.swing.JButton logoutBtn;
    private javax.swing.JButton manageusersbtn;
    private javax.swing.JPanel rightPanel;
    private javax.swing.JScrollPane scrollTransactions;
    private javax.swing.JTable tblElectricBill;
    private javax.swing.JTable tblTransaction;
    private javax.swing.JTable tblWaterBill;
    private javax.swing.JTextField tfResult;
    private javax.swing.JTextField tfResult1;
    private javax.swing.JTextField tfaddress;
    private javax.swing.JTextField tfemail;
    private javax.swing.JTextField tfname;
    private javax.swing.JPasswordField tfpassword;
    private javax.swing.JTextField tfphone;
    private javax.swing.JTextField tfusername;
    private javax.swing.JTextField txtClientName;
    private javax.swing.JTextField txtClientName1;
    private javax.swing.JTextField txtCurrentReading;
    private javax.swing.JTextField txtCurrentReading1;
    private javax.swing.JTextField txtPreviousReading;
    private javax.swing.JTextField txtPreviousReading1;
    private javax.swing.JLabel txtTotalAmount;
    private javax.swing.JTextField txtUsage;
    private javax.swing.JTextField txtUsage1;
    private javax.swing.JPanel user1;
    private javax.swing.JPanel users;
    private javax.swing.JPanel water1;
    private javax.swing.JPanel waterbills;
    private javax.swing.JButton waterbillsbtn;
    // End of variables declaration//GEN-END:variables

}