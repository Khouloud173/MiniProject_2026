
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

public class RoomFrame extends javax.swing.JFrame {

    public static ArrayList<Classes.Room> Room_List = new ArrayList<>();
    private static RoomFrame _instance;

    public RoomFrame() {
        initComponents();
        _instance = this;
        this.setTitle("Manage Rooms");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        this.setResizable(true);
        
        applyCustomLayout();
        setupButton();
        setupTable();
        setupSearch();
        loadRoomsToTable();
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
        if (jPanel9 != null) jPanel9.setVisible(false);
        if (jPanel10 != null) jPanel10.setVisible(false);
    }

    private void setupButton() {
        styleBtn(AddNewStudent_Btn, "Add New Room", false);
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
        StudentFrame.applyTableStyle(jTable1);
        jScrollPane2.getViewport().setBackground(Color.WHITE);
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
                for (Classes.Room r : Room_List) {
                    if (r.roomNumber.toLowerCase().contains(text) || r.building.toLowerCase().contains(text)) {
                        model.addRow(new Object[]{r.roomNumber, r.building, r.capacity});
                    }
                }
            }
        });
    }

    public void loadRoomsToTable() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        for (Classes.Room r : Room_List) {
            model.addRow(new Object[]{r.roomNumber, r.building, r.capacity});
        }
    }

    public static void staticLoadRoomsToTable() {
        if (_instance != null) _instance.loadRoomsToTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel6 = new javax.swing.JPanel();
        EditSelected_Btn = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        DeleteSelected_Btn = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        Search_TextField = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        AddNewStudent_Btn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel6.setLayout(new java.awt.BorderLayout());

        EditSelected_Btn.setBackground(new java.awt.Color(224, 230, 237));
        EditSelected_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        EditSelected_Btn.setForeground(new java.awt.Color(51, 51, 51));
        EditSelected_Btn.setText("Edit Selected");
        EditSelected_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        EditSelected_Btn.addActionListener(this::EditSelected_BtnActionPerformed);
        jPanel6.add(EditSelected_Btn, java.awt.BorderLayout.CENTER);

        jPanel4.setLayout(new java.awt.BorderLayout());

        jTable1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Room Number", "Building", "Capacity"
            }
        ));
        jTable1.setToolTipText("");
        jScrollPane2.setViewportView(jTable1);

        jScrollPane3.setViewportView(jScrollPane2);

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1014, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addGap(0, 12, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel4.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel7.setLayout(new java.awt.BorderLayout());

        DeleteSelected_Btn.setBackground(new java.awt.Color(224, 230, 237));
        DeleteSelected_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        DeleteSelected_Btn.setForeground(new java.awt.Color(51, 51, 51));
        DeleteSelected_Btn.setText("Delete Selected");
        DeleteSelected_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        DeleteSelected_Btn.addActionListener(this::DeleteSelected_BtnActionPerformed);
        jPanel7.add(DeleteSelected_Btn, java.awt.BorderLayout.PAGE_START);

        jLabel5.setBackground(new java.awt.Color(224, 230, 237));
        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(26, 35, 126));
        jLabel5.setText("Search :");
        jLabel5.setPreferredSize(new java.awt.Dimension(100, 21));

        Search_TextField.setPreferredSize(new java.awt.Dimension(100, 21));
        Search_TextField.addActionListener(this::Search_TextFieldActionPerformed);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 71, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Search_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Search_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel5.setLayout(new java.awt.BorderLayout());

        AddNewStudent_Btn.setBackground(new java.awt.Color(224, 230, 237));
        AddNewStudent_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        AddNewStudent_Btn.setForeground(new java.awt.Color(51, 51, 51));
        AddNewStudent_Btn.setText("Add New Room");
        AddNewStudent_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        AddNewStudent_Btn.addActionListener(this::AddNewStudent_BtnActionPerformed);
        jPanel5.add(AddNewStudent_Btn, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(51, 51, 51)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(55, 55, 55)
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 1092, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void EditSelected_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a room to edit.");
            return;
        }
        String roomNum = (String) jTable1.getValueAt(row, 0);
        Classes.Room target = null;
        for (Classes.Room r : Room_List) {
            if (r.roomNumber.equals(roomNum)) { target = r; break; }
        }
        if (target == null) return;

        javax.swing.JTextField buildingField = new javax.swing.JTextField(target.building, 20);
        javax.swing.JSpinner capSpinner = new javax.swing.JSpinner(new javax.swing.SpinnerNumberModel(target.capacity, 1, 1000, 1));
        Object[] fields = {
            "Building:", buildingField,
            "Capacity:", capSpinner
        };
        int result = javax.swing.JOptionPane.showConfirmDialog(this, fields, "Edit Room", javax.swing.JOptionPane.OK_CANCEL_OPTION);
        if (result == javax.swing.JOptionPane.OK_OPTION) {
            target.building = buildingField.getText().trim();
            target.capacity = (int) capSpinner.getValue();
            loadRoomsToTable();
        }
    }

    private void DeleteSelected_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a room to delete.");
            return;
        }
        String roomNum = (String) jTable1.getValueAt(row, 0);
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this room?", "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            Room_List.removeIf(r -> r.roomNumber.equals(roomNum));
            loadRoomsToTable();
        }
    }

    private void AddNewStudent_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new SubFrames.Add_Room().setVisible(true);
    }

    private void Search_TextFieldActionPerformed(java.awt.event.ActionEvent evt) {
        // handled by DocumentListener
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
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private static javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
