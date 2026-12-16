
package Application_Gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class OrganizerFrame extends javax.swing.JFrame {

    public static ArrayList<Classes.Organizer> Organizer_List = new ArrayList<>();
    private static OrganizerFrame _instance;

    public OrganizerFrame() {
        initComponents();
        _instance = this;
        this.setTitle("Manage Organizers");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        this.setResizable(true);
        
        applyCustomLayout();
        setupButton();
        setupTable();
        setupSearch();
        loadOrganizersToTable();
        this.pack();
    }

    private void applyCustomLayout() {
        this.setLayout(new BorderLayout());
        
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        headerPanel.setOpaque(false);
        
        headerPanel.add(Add_Organizer_Btn);
        headerPanel.add(Edit_Organizer_Btn);
        headerPanel.add(Delete_Organizer_Btn);
        
        headerPanel.add(javax.swing.Box.createHorizontalStrut(20));
        headerPanel.add(Search_Label);
        headerPanel.add(Search_TextField);
        
        this.add(headerPanel, BorderLayout.NORTH);
        this.add(jScrollPane2, BorderLayout.CENTER);
        
        jScrollPane2.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(0, 20, 20, 20),
            BorderFactory.createLineBorder(new Color(200, 215, 230), 1)
        ));
        
        if (jPanel4 != null) jPanel4.setVisible(false);
        if (jPanel5 != null) jPanel5.setVisible(false);
        if (jPanel6 != null) jPanel6.setVisible(false);
        if (jPanel7 != null) jPanel7.setVisible(false);
        if (jPanel9 != null) jPanel9.setVisible(false);
        if (jPanel10 != null) jPanel10.setVisible(false);
    }

    private void setupButton() {
        styleBtn(Add_Organizer_Btn, "Add New Organizer", false);
        styleBtn(Edit_Organizer_Btn, "Edit Selected", false);
        styleBtn(Delete_Organizer_Btn, "Delete Selected", true);
    }

    private void styleBtn(javax.swing.JButton btn, String text, boolean isDanger) {
        btn.setText(text);
        btn.setBackground(new Color(225, 235, 245));
        btn.setForeground(new Color(51, 51, 51));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(190, 55));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent evt) {
                btn.setBackground(isDanger ? new Color(211, 47, 47) : new Color(100, 149, 200));
                if (isDanger) btn.setForeground(Color.WHITE);
                else btn.setForeground(new Color(26, 35, 126));
            }
            @Override public void mouseExited(MouseEvent evt) {
                btn.setBackground(new Color(225, 235, 245));
                btn.setForeground(new Color(51, 51, 51));
            }
        });
    }

    private void setupTable() {
        StudentFrame.applyTableStyle(jTable1);
        jScrollPane2.getViewport().setBackground(Color.WHITE);
    }

    private void setupSearch() {
        Search_Label.setText("Search:");
        Search_Label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        Search_Label.setForeground(new Color(26, 35, 126));

        Search_TextField.setPreferredSize(new Dimension(220, 45));
        Search_TextField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        Search_TextField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 210, 230), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        Search_TextField.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { filter(); }
            @Override public void removeUpdate(DocumentEvent e) { filter(); }
            @Override public void changedUpdate(DocumentEvent e) { filter(); }
            private void filter() {
                String text = Search_TextField.getText().toLowerCase().trim();
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0);
                for (Classes.Organizer o : Organizer_List) {
                    if (o.name.toLowerCase().contains(text) || o.clubName.toLowerCase().contains(text)) {
                        model.addRow(new Object[]{o.id, o.name, o.email, o.clubName});
                    }
                }
            }
        });
    }

    public void loadOrganizersToTable() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        for (Classes.Organizer o : Organizer_List) {
            model.addRow(new Object[]{o.id, o.name, o.email, o.clubName});
        }
    }

    public static void staticLoadOrganizersToTable() {
        if (_instance != null) _instance.loadOrganizersToTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel6 = new javax.swing.JPanel();
        Edit_Organizer_Btn = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        Delete_Organizer_Btn = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        Search_Label = new javax.swing.JLabel();
        Search_TextField = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        Add_Organizer_Btn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Name", "Email", "Club Name"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        Edit_Organizer_Btn.setText("Edit Selected");
        Edit_Organizer_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Edit_Organizer_BtnActionPerformed(evt);
            }
        });

        Delete_Organizer_Btn.setText("Delete Selected");
        Delete_Organizer_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Delete_Organizer_BtnActionPerformed(evt);
            }
        });

        Add_Organizer_Btn.setText("Add New Organizer");
        Add_Organizer_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Add_Organizer_BtnActionPerformed(evt);
            }
        });

        Search_Label.setText("Search :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Edit_Organizer_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an organizer to edit.");
            return;
        }
        int id = (int) jTable1.getValueAt(row, 0);
        Classes.Organizer target = null;
        for (Classes.Organizer o : Organizer_List) {
            if (o.id == id) { target = o; break; }
        }
        if (target == null) return;

        javax.swing.JTextField nameField  = new javax.swing.JTextField(target.name, 20);
        javax.swing.JTextField emailField = new javax.swing.JTextField(target.email, 20);
        javax.swing.JTextField clubField  = new javax.swing.JTextField(target.clubName, 20);
        Object[] fields = {
            "Name:",     nameField,
            "Email:",    emailField,
            "Club Name:", clubField
        };
        int result = javax.swing.JOptionPane.showConfirmDialog(
            this, fields, "Edit Organizer", javax.swing.JOptionPane.OK_CANCEL_OPTION);
        if (result != javax.swing.JOptionPane.OK_OPTION) return;

        String name  = nameField.getText().trim();
        String email = emailField.getText().trim();
        String club  = clubField.getText().trim();
        if (name.isEmpty() || email.isEmpty() || club.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "All fields are required.", "Validation Error", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!email.contains("@")) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Invalid email! Email must contain '@'.", "Validation Error",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        target.name     = name;
        target.email    = email;
        target.clubName = club;
        loadOrganizersToTable();
    }

    private void Delete_Organizer_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an organizer to delete.");
            return;
        }
        int id = (int) jTable1.getValueAt(row, 0);
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this organizer?", "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            Organizer_List.removeIf(o -> o.id == id);
            loadOrganizersToTable();
        }
    }

    private void Add_Organizer_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new SubFrames.Add_Organizer().setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Organizer_Btn;
    private javax.swing.JButton Delete_Organizer_Btn;
    private javax.swing.JButton Edit_Organizer_Btn;
    private javax.swing.JTextField Search_TextField;
    private javax.swing.JLabel Search_Label;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
