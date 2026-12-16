
package Application_Gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public final class RegistrationFrame extends javax.swing.JFrame {

    public static ArrayList<Classes.Registration> Registration_List = new ArrayList<>();

    // Second student combo box
    private javax.swing.JLabel SelectStudent2_Label;
    private javax.swing.JComboBox<String> SelectStudent2_ComboBox;

    public RegistrationFrame() {
        initComponents();
        this.setTitle("Register for Event");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        this.setResizable(true);
        
        SelectStudent2_Label = new javax.swing.JLabel("Select Student 2 (optional):");
        SelectStudent2_ComboBox = new javax.swing.JComboBox<>();
        SelectStudent2_ComboBox.insertItemAt("-- None --", 0);
        SelectStudent2_ComboBox.setSelectedIndex(0);

        applyCustomLayout();
        setupComponents();
        setupTable();
        setupSearch();
        loadCombos();
        loadRegistrationsToTable();
    }

    private void applyCustomLayout() {
        this.setLayout(new BorderLayout());
        
        JPanel headerPanel = new JPanel(new GridBagLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        headerPanel.add(SelectStudent_Label, gbc);
        gbc.gridx = 1;
        headerPanel.add(SelectStudent_ComboBox, gbc);
        
        gbc.gridx = 2;
        headerPanel.add(SelectEvent_Label, gbc);
        gbc.gridx = 3;
        headerPanel.add(SelectEvent_ComboBox, gbc);

        // Second student row
        gbc.gridy = 1;
        gbc.gridx = 0;
        headerPanel.add(SelectStudent2_Label, gbc);
        gbc.gridx = 1;
        headerPanel.add(SelectStudent2_ComboBox, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0; gbc.gridwidth = 1;
        headerPanel.add(RegisterStudent_Btn, gbc);
        
        gbc.gridx = 1;
        headerPanel.add(CancelRegistration_Btn, gbc);
        
        gbc.gridx = 2;
        headerPanel.add(Search_Label, gbc);
        gbc.gridx = 3;
        headerPanel.add(Search_TextField, gbc);
        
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

    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            loadCombos();
            loadRegistrationsToTable();
        }
        super.setVisible(visible);
    }

    private void setupComponents() {
        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Color labelColor = new Color(26, 35, 126);

        SelectEvent_Label.setFont(labelFont);
        SelectEvent_Label.setForeground(labelColor);
        Search_Label.setFont(labelFont);
        Search_Label.setForeground(labelColor);
        SelectStudent_Label.setFont(labelFont);
        SelectStudent_Label.setForeground(labelColor);

        styleButton(RegisterStudent_Btn, false);
        styleButton(CancelRegistration_Btn, true);
        
        SelectStudent_ComboBox.setPreferredSize(new Dimension(250, 35));
        SelectStudent2_ComboBox.setPreferredSize(new Dimension(250, 35));
        SelectEvent_ComboBox.setPreferredSize(new Dimension(250, 35));
        Search_TextField.setPreferredSize(new Dimension(200, 35));

        SelectStudent2_Label.setFont(labelFont);
        SelectStudent2_Label.setForeground(labelColor);
    }
    
    private void styleButton(javax.swing.JButton btn, boolean isDanger) {
        btn.setBackground(new Color(225, 235, 245));
        btn.setForeground(new Color(51, 51, 51));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(200, 210, 230), 1));
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        btn.setPreferredSize(new Dimension(180, 45));
        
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
        Search_TextField.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { filter(); }
            @Override public void removeUpdate(DocumentEvent e) { filter(); }
            @Override public void changedUpdate(DocumentEvent e) { filter(); }
            private void filter() {
                String text = Search_TextField.getText().toLowerCase().trim();
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0);
                for (Classes.Registration r : Registration_List) {
                    if (r.student.name.toLowerCase().contains(text) || r.event.title.toLowerCase().contains(text)) {
                        model.addRow(new Object[]{r.id, r.student.name, r.event.code, r.event.title, r.date, r.status});
                    }
                }
            }
        });
    }

    public void loadCombos() {
        SelectStudent_ComboBox.removeAllItems();
        SelectStudent2_ComboBox.removeAllItems();
        SelectStudent2_ComboBox.addItem("-- None --");
        for (Classes.Student s : StudentFrame.Students_List) {
            SelectStudent_ComboBox.addItem(s.name);
            SelectStudent2_ComboBox.addItem(s.name);
        }
        SelectEvent_ComboBox.removeAllItems();
        for (Classes.Event e : EventFrame.Event_List) {
            SelectEvent_ComboBox.addItem(e.code + " - " + e.title);
        }
    }

    public void loadRegistrationsToTable() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        for (Classes.Registration r : Registration_List) {
            model.addRow(new Object[]{r.id, r.student.name, r.event.code, r.event.title, r.date, r.status});
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        SelectEvent_Label = new javax.swing.JLabel();
        SelectStudent_ComboBox = new javax.swing.JComboBox<>();
        SelectEvent_ComboBox = new javax.swing.JComboBox<>();
        SelectStudent_Label = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        CancelRegistration_Btn = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        Search_Label = new javax.swing.JLabel();
        Search_TextField = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        RegisterStudent_Btn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        SelectEvent_Label.setText("Select an Event:");

        SelectStudent_ComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        SelectEvent_ComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        SelectStudent_Label.setText("Select Student:");

        CancelRegistration_Btn.setText("Cancel Registration");
        CancelRegistration_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelRegistration_BtnActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Reg ID", "Student Name", "Event Code", "Event Title", "Date", "Status"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        Search_Label.setText("Search :");

        RegisterStudent_Btn.setText("Register Student");
        RegisterStudent_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegisterStudent_BtnActionPerformed(evt);
            }
        });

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
    }// </editor-fold>                        

    private void RegisterStudent_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int sIdx = SelectStudent_ComboBox.getSelectedIndex();
        int eIdx = SelectEvent_ComboBox.getSelectedIndex();
        if (sIdx == -1 || eIdx == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Please select a student and an event.", "Error",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        Classes.Student s = StudentFrame.Students_List.get(sIdx);
        Classes.Event e = EventFrame.Event_List.get(eIdx);

        // Check if student already registered in another event (max 1 event per student)
        if (!s.registeredEvents.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                s.name + " is already registered in \"" + s.registeredEvents.get(0).title + "\".\n" +
                "A student can only be registered in 1 event.", "Registration Limit Reached",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Check if event is full
        if (e.isFull()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Event \"" + e.title + "\" is full!", "Registration Failed",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Check if student already registered in this event
        for (Classes.Registration existing : Registration_List) {
            if (existing.student == s && existing.event == e) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    s.name + " is already registered in \"" + e.title + "\".", "Duplicate Registration",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        // Check schedule conflict
        for (Classes.Event registered : s.registeredEvents) {
            if (registered.hasConflict(e)) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Schedule conflict for " + s.name + " between \"" +
                    registered.title + "\" and \"" + e.title + "\".", "Conflict Detected",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        // All checks passed — register
        e.addStudent(s);
        s.registerToEvent(e);

        String id = String.valueOf(Registration_List.size() + 1);
        Classes.Registration r = new Classes.Registration(
            id, s, e,
            new java.text.SimpleDateFormat("yyyy-MM-dd").format(new Date()),
            "Confirmed"
        );
        Registration_List.add(r);
        loadRegistrationsToTable();
        ReportFrame.staticRefresh();
        javax.swing.JOptionPane.showMessageDialog(this,
            s.name + " registered successfully in \"" + e.title + "\"!",
            "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void CancelRegistration_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = jTable1.getSelectedRow();
        if (row == -1) return;
        String id = String.valueOf(jTable1.getValueAt(row, 0));
        Registration_List.removeIf(r -> r.id.equals(id));
        loadRegistrationsToTable();
        ReportFrame.staticRefresh();
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton CancelRegistration_Btn;
    private javax.swing.JButton RegisterStudent_Btn;
    private javax.swing.JComboBox<String> SelectEvent_ComboBox;
    private javax.swing.JLabel SelectEvent_Label;
    private javax.swing.JComboBox<String> SelectStudent_ComboBox;
    private javax.swing.JLabel SelectStudent_Label;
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
    // End of variables declaration                   
}
