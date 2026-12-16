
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

public class EventFrame extends javax.swing.JFrame {

    public static ArrayList<Classes.Event> Event_List = new ArrayList<>();
    private static EventFrame _instance;

    public EventFrame() {
        initComponents();
        _instance = this;
        this.setTitle("Manage Events");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        this.setResizable(true);
        
        applyCustomLayout();
        setupButton();
        setupTable();
        setupSearch();
        loadEventsToTable();
        this.pack();
    }

    private void applyCustomLayout() {
        this.setLayout(new BorderLayout());
        
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        headerPanel.setOpaque(false);
        
        headerPanel.add(Add_Event_Btn);
        headerPanel.add(Edit_Event_Btn);
        headerPanel.add(Delete_Event_Btn);
        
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
        styleBtn(Add_Event_Btn, "Schedule New Event", false);
        styleBtn(Edit_Event_Btn, "Edit Selected", false);
        styleBtn(Delete_Event_Btn, "Delete Selected", true);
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
                for (Classes.Event e : Event_List) {
                    if (e.title.toLowerCase().contains(text) || e.code.toLowerCase().contains(text)) {
                        model.addRow(new Object[]{e.code, e.title, e.date, e.startHour, e.endHour, e.maxParticipants});
                    }
                }
            }
        });
    }

    public void loadEventsToTable() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        for (Classes.Event e : Event_List) {
            model.addRow(new Object[]{e.code, e.title, e.date, e.startHour, e.endHour, e.maxParticipants});
        }
    }

    public static void staticLoadEventsToTable() {
        if (_instance != null) _instance.loadEventsToTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel6 = new javax.swing.JPanel();
        Edit_Event_Btn = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        Delete_Event_Btn = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        Search_Label = new javax.swing.JLabel();
        Search_TextField = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        Add_Event_Btn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Code", "Title", "Date", "Start Hour", "End Hour", "max Participants"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        Edit_Event_Btn.setText("Edit Selected");
        Edit_Event_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Edit_Event_BtnActionPerformed(evt);
            }
        });

        Delete_Event_Btn.setText("Delete Selected");
        Delete_Event_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Delete_Event_BtnActionPerformed(evt);
            }
        });

        Add_Event_Btn.setText("Schedule new Event");
        Add_Event_Btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Add_Event_BtnActionPerformed(evt);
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

    private void Edit_Event_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an event to edit.");
            return;
        }
        String code = (String) jTable1.getValueAt(row, 0);
        Classes.Event target = null;
        for (Classes.Event e : Event_List) {
            if (e.code.equals(code)) { target = e; break; }
        }
        if (target == null) return;

        javax.swing.JTextField titleField = new javax.swing.JTextField(target.title, 20);
        javax.swing.JTextField dateField  = new javax.swing.JTextField(target.date, 20);
        javax.swing.JTextField startField = new javax.swing.JTextField(String.valueOf(target.startHour), 5);
        javax.swing.JTextField endField   = new javax.swing.JTextField(String.valueOf(target.endHour), 5);
        javax.swing.JTextField maxField   = new javax.swing.JTextField(String.valueOf(target.maxParticipants), 5);
        Object[] fields = {
            "Title:",            titleField,
            "Date:",             dateField,
            "Start Hour:",       startField,
            "End Hour:",         endField,
            "Max Participants:", maxField
        };
        int result = javax.swing.JOptionPane.showConfirmDialog(
            this, fields, "Edit Event", javax.swing.JOptionPane.OK_CANCEL_OPTION);
        if (result != javax.swing.JOptionPane.OK_OPTION) return;

        String title = titleField.getText().trim();
        String date  = dateField.getText().trim();
        String start = startField.getText().trim();
        String end   = endField.getText().trim();
        String max   = maxField.getText().trim();
        if (title.isEmpty() || date.isEmpty() || start.isEmpty() || end.isEmpty() || max.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "All fields are required.", "Validation Error", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            target.title           = title;
            target.date            = date;
            target.startHour       = Integer.parseInt(start);
            target.endHour         = Integer.parseInt(end);
            target.maxParticipants = Integer.parseInt(max);
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Start Hour, End Hour, and Max Participants must be numbers.", "Validation Error", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        loadEventsToTable();
    }

    private void Delete_Event_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int row = jTable1.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an event to delete.");
            return;
        }
        String code = (String) jTable1.getValueAt(row, 0);
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this event?", "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            Event_List.removeIf(e -> e.code.equals(code));
            loadEventsToTable();
        }
    }

    private void Add_Event_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new SubFrames.Schedule_Event().setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Event_Btn;
    private javax.swing.JButton Delete_Event_Btn;
    private javax.swing.JButton Edit_Event_Btn;
    private javax.swing.JTextField Search_TextField;
    private javax.swing.JLabel Search_Label;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private static javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
