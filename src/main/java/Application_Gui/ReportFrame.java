package Application_Gui;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;

public final class ReportFrame extends javax.swing.JFrame {

    private static ReportFrame _instance;

    public ReportFrame() {
        initComponents();
        this.setTitle("Registration Reports");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        
        // Enable maximization
        this.setResizable(true);
        
        // Apply layout improvements after initComponents
        applyCustomLayout();
        
        _instance = this;
        setupTable();
        loadReportToTable();
        this.pack();
    }

    private void applyCustomLayout() {
        // Fix layout for resizing while keeping NetBeans components
        this.setLayout(new BorderLayout());
        this.add(jScrollPane2, BorderLayout.CENTER);
        
        // Fix: Enable horizontal scrollbar for many columns
        jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        
        // Set preferred column widths for better visibility
        int[] widths = {60, 100, 80, 120, 150, 60, 120, 80, 150, 100, 80, 80, 100};
        for (int i = 0; i < widths.length && i < jTable1.getColumnCount(); i++) {
            jTable1.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        
        // Add padding around the table
        jScrollPane2.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20),
            BorderFactory.createLineBorder(new Color(200, 215, 230), 1)
        ));
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible) loadReportToTable();
        super.setVisible(visible);
    }

    private void setupTable() {
        jScrollPane2.getViewport().setBackground(Color.WHITE);
        StudentFrame.applyTableStyle(jTable1);
    }

    public void loadReportToTable() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        
        if (RegistrationFrame.Registration_List != null) {
            for (Classes.Registration r : RegistrationFrame.Registration_List) {
                model.addRow(new Object[]{
                    r.id, 
                    r.date, 
                    r.status,
                    r.student.name, 
                    r.student.email, 
                    r.student.level, 
                    r.student.department,
                    r.event.code, 
                    r.event.title, 
                    r.event.date, 
                    r.event.startHour, 
                    r.event.endHour, 
                    r.event.maxParticipants
                });
            }
        }
    }

    public static void staticRefresh() {
        if (_instance != null) _instance.loadReportToTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Reg ID", "Reg Date ", "Status", "Student Name", "Email", "Level", "Departement", "Event Code", "Event Title", "Event Date", "Start Hour", "End Hour", "Max Participants"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 988, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 588, Short.MAX_VALUE)
                .addContainerGap())
        );

    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
