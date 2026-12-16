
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

public class StudentFrame extends javax.swing.JFrame {

    public static ArrayList<Classes.Student> Students_List = new ArrayList<>();
    private static StudentFrame _instance;

    public StudentFrame() {
        initComponents();
        _instance = this;
        this.setTitle("Manage Students");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        this.setResizable(true);
        
        applyCustomLayout();
        setupButton();
        setupTable();
        setupSearch();
        loadStudentsToTable();
        this.pack();
    }

    private void applyCustomLayout() {
        this.setLayout(new BorderLayout());
        
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        headerPanel.setOpaque(false);
        
        headerPanel.add(AddNewStudent_Btn);
        headerPanel.add(EditSelected_Btn);
        headerPanel.add(DeleteSelected_Btn);
        
        headerPanel.add(javax.swing.Box.createHorizontalStrut(20));
        headerPanel.add(jLabel5);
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
        if (jPanel8 != null) jPanel8.setVisible(false);
        if (jPanel9 != null) jPanel9.setVisible(false);
        if (jPanel10 != null) jPanel10.setVisible(false);
    }

    private void setupButton() {
        styleBtn(AddNewStudent_Btn, "Add New Student", false);
        styleBtn(EditSelected_Btn, "Edit Selected", false);
        styleBtn(DeleteSelected_Btn, "Delete Selected", true);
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
        applyTableStyle(jTable1);
        jScrollPane2.getViewport().setBackground(Color.WHITE);
    }

    public static void applyTableStyle(javax.swing.JTable table) {
        table.setRowHeight(42);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFocusable(false);
        table.setRowSelectionAllowed(true);
        table.setSelectionBackground(new Color(100, 149, 200));
        table.setSelectionForeground(new Color(26, 35, 126));

        javax.swing.table.DefaultTableCellRenderer cellRenderer = new javax.swing.table.DefaultTableCellRenderer() {
            @Override public java.awt.Component getTableCellRendererComponent(
                    javax.swing.JTable t, Object v, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                setFont(new Font("Segoe UI", Font.PLAIN, 14));
                setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 228, 240)));
                if (sel) { setBackground(new Color(100, 149, 200)); setForeground(new Color(26, 35, 126)); }
                else if (row % 2 == 0) { setBackground(Color.WHITE); setForeground(new Color(50, 50, 50)); }
                else { setBackground(new Color(235, 242, 250)); setForeground(new Color(50, 50, 50)); }
                return this;
            }
        };
        for (int i = 0; i < table.getColumnCount(); i++)
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);

        table.getTableHeader().setPreferredSize(new Dimension(0, 50));
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override public java.awt.Component getTableCellRendererComponent(
                    javax.swing.JTable t, Object v, boolean sel, boolean foc, int row, int col) {
                javax.swing.JLabel lbl = new javax.swing.JLabel(v == null ? "" : v.toString());
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
                lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                lbl.setOpaque(true);
                lbl.setBackground(new Color(225, 235, 245));
                lbl.setForeground(new Color(26, 35, 126));
                lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(180, 200, 225)));
                return lbl;
            }
        });
    }

    private void setupSearch() {
        jLabel5.setText("Search:");
        jLabel5.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabel5.setForeground(new Color(26, 35, 126));
        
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
                for (Classes.Student s : Students_List) {
                    if (s.name.toLowerCase().contains(text) || s.department.toLowerCase().contains(text)) {
                        model.addRow(new Object[]{s.id, s.name, s.email, s.level, s.department});
                    }
                }
            }
        });
    }

    public void loadStudentsToTable() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        for (Classes.Student s : Students_List) {
            model.addRow(new Object[]{s.id, s.name, s.email, s.level, s.department});
        }
    }

    public static void staticLoadStudentsToTable() {
        if (_instance != null) _instance.loadStudentsToTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel5 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        DeleteSelected_Btn = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        EditSelected_Btn = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        Search_TextField = new javax.swing.JTextField();
        jPanel8 = new javax.swing.JPanel();
        AddNewStudent_Btn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Name", "Email", "Level", "Departement"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        DeleteSelected_Btn.setText("Delete Selected");
        DeleteSelected_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteSelected_BtnActionPerformed(evt);
            }
        });

        EditSelected_Btn.setText("Edit Selected");
        EditSelected_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EditSelected_BtnActionPerformed(evt);
            }
        });

        AddNewStudent_Btn.setText("Add New Student");
        AddNewStudent_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddNewStudent_BtnActionPerformed(evt);
            }
        });

        jLabel5.setText("Search :");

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

    private void EditSelected_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a student to edit.");
            return;
        }
        int id = (int) jTable1.getValueAt(row, 0);
        Classes.Student target = null;
        for (Classes.Student s : Students_List) {
            if (s.id == id) { target = s; break; }
        }
        if (target == null) return;

        javax.swing.JTextField nameField = new javax.swing.JTextField(target.name, 20);
        javax.swing.JTextField emailField = new javax.swing.JTextField(target.email, 20);
        javax.swing.JTextField levelField = new javax.swing.JTextField(target.level, 10);
        javax.swing.JTextField deptField = new javax.swing.JTextField(target.department, 20);
        Object[] fields = {
            "Name:", nameField,
            "Email:", emailField,
            "Level:", levelField,
            "Department:", deptField
        };
        int result = javax.swing.JOptionPane.showConfirmDialog(this, fields, "Edit Student", javax.swing.JOptionPane.OK_CANCEL_OPTION);
        if (result == javax.swing.JOptionPane.OK_OPTION) {
            String newEmail = emailField.getText().trim();
            if (!newEmail.contains("@")) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Invalid email! Email must contain '@'.", "Validation Error",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }
            target.name = nameField.getText().trim();
            target.email = newEmail;
            target.level = levelField.getText().trim();
            target.department = deptField.getText().trim();
            loadStudentsToTable();
        }
    }

    private void DeleteSelected_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a student to delete.");
            return;
        }
        int id = (int) jTable1.getValueAt(row, 0);
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this student?", "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            Students_List.removeIf(s -> s.id == id);
            loadStudentsToTable();
        }
    }

    private void AddNewStudent_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new SubFrames.Add_Student().setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddNewStudent_Btn;
    private javax.swing.JButton DeleteSelected_Btn;
    private javax.swing.JButton EditSelected_Btn;
    private javax.swing.JTextField Search_TextField;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
