import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.Scanner;

public class SelectClientDialog extends JDialog {

    private JList<String> clientList;
    private DefaultListModel<String> listModel;
    private JButton btnSelect;
    private String selectedClientName;

    public SelectClientDialog(JFrame parent, boolean modal) {
        super(parent, modal);
        setTitle("Select Client");
        setSize(320, 420);
        setLayout(new BorderLayout());
        setLocationRelativeTo(parent);
        getContentPane().setBackground(new Color(82, 132, 255)); // main background color

        // ===== Header Label =====
        JLabel headerLabel = new JLabel("Select Client", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Bahnschrift", Font.BOLD, 16));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setOpaque(true);
        headerLabel.setBackground(new Color(82, 132, 255));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(headerLabel, BorderLayout.NORTH);

        // ===== Client List =====
        listModel = new DefaultListModel<>();
        clientList = new JList<>(listModel);
        clientList.setFont(new Font("Bahnschrift", Font.PLAIN, 13));
        clientList.setSelectionBackground(new Color(51, 102, 204));
        clientList.setSelectionForeground(Color.WHITE);
        clientList.setBackground(Color.WHITE);
        clientList.setForeground(Color.BLACK);
        clientList.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JScrollPane scroll = new JScrollPane(clientList);
        scroll.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        add(scroll, BorderLayout.CENTER);

        // ===== Select Button =====
        btnSelect = new JButton("Select Client");
        btnSelect.setFont(new Font("Bahnschrift", Font.BOLD, 13));
        btnSelect.setBackground(Color.WHITE);
        btnSelect.setForeground(new Color(82, 132, 255));
        btnSelect.setFocusPainted(false);
        btnSelect.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));

        // Add hover effect
        btnSelect.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSelect.setBackground(new Color(82, 132, 255));
                btnSelect.setForeground(Color.WHITE);
                btnSelect.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSelect.setBackground(Color.WHITE);
                btnSelect.setForeground(new Color(82, 132, 255));
                btnSelect.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
            }
        });

        add(btnSelect, BorderLayout.SOUTH);

        // ===== Load Clients =====
        loadClientsFromFile();

        // ===== Button Action =====
        btnSelect.addActionListener(e -> {
            selectedClientName = clientList.getSelectedValue();
            if (selectedClientName != null) {
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a client!");
            }
        });
    }

    private void loadClientsFromFile() {
        File file = new File("clients.txt");
        if (!file.exists()) return;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String username = parts[1].trim();
                    listModel.addElement(username);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error reading clients.txt: " + ex.getMessage());
        }
    }

    public String getSelectedClientName() {
        return selectedClientName;
    }
}
