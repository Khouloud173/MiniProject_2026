package Application_Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import com.formdev.flatlaf.FlatLightLaf;

public class MainMenuFrame extends JFrame {

    public MainMenuFrame() {
        initComponents();
        this.setTitle("Campus Event Registration System");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        
        // Enable maximization
        this.setResizable(true);

        // Apply layout improvements after initComponents
        applyCustomLayout();

        // ✅ Consistent theme for all buttons based on screenshot
        applyScreenshotButtonStyle(Manage_Students_Btn);
        applyScreenshotButtonStyle(Manage_Organizers_Btn);
        applyScreenshotButtonStyle(Manage_Rooms_Btn);
        applyScreenshotButtonStyle(Manage_Equipments_Btn);
        applyScreenshotButtonStyle(Manage_Event_Btn);
        applyScreenshotButtonStyle(Register_Event_Btn);
        applyScreenshotButtonStyle(Report_Btn);

        // Exit button — same style as Delete Selected
        Exit_Btn.setBackground(new Color(225, 235, 245));
        Exit_Btn.setForeground(new Color(51, 51, 51));
        Exit_Btn.setFocusPainted(false);
        Exit_Btn.setBorder(BorderFactory.createLineBorder(new Color(200, 210, 230), 1));
        Exit_Btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        Exit_Btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        Exit_Btn.setPreferredSize(new Dimension(250, 60));
        Exit_Btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                Exit_Btn.setBackground(new Color(211, 47, 47));
                Exit_Btn.setForeground(Color.WHITE);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                Exit_Btn.setBackground(new Color(225, 235, 245));
                Exit_Btn.setForeground(new Color(51, 51, 51));
            }
        });
    }

    private void applyCustomLayout() {
        // Use GridBagLayout for the content pane to keep everything centered
        this.getContentPane().setLayout(new GridBagLayout());
        
        // Create a container panel for all elements
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        
        // Title Section
        jLabel1.setAlignmentX(Component.CENTER_ALIGNMENT);
        jLabel1.setFont(new Font("Segoe UI", Font.PLAIN, 36)); // Larger, cleaner font like screenshot
        jLabel1.setForeground(new Color(26, 35, 126));
        centerPanel.add(jLabel1);
        
        centerPanel.add(Box.createRigidArea(new Dimension(0, 80))); // Large gap before buttons
        
        // Button Grid: 3 columns as per screenshot
        JPanel gridPanel = new JPanel(new GridLayout(3, 3, 30, 25)); // 3 rows, 3 columns, with gaps
        gridPanel.setOpaque(false);
        
        // Row 1
        gridPanel.add(Manage_Students_Btn);
        gridPanel.add(Manage_Organizers_Btn);
        gridPanel.add(Manage_Rooms_Btn);
        
        // Row 2
        gridPanel.add(Manage_Equipments_Btn);
        gridPanel.add(Manage_Event_Btn);
        gridPanel.add(Register_Event_Btn);
        
        // Row 3
        gridPanel.add(Report_Btn);
        gridPanel.add(new JLabel("")); // Empty space in middle of bottom row
        gridPanel.add(Exit_Btn); // Exit button at bottom right
        
        centerPanel.add(gridPanel);

        this.getContentPane().removeAll();
        this.getContentPane().add(centerPanel, new GridBagConstraints());
    }
    
    private void applyScreenshotButtonStyle(JButton btn) {
        // Light blue background as seen in screenshot
        btn.setBackground(new Color(225, 235, 245)); 
        btn.setForeground(new Color(51, 51, 51));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(200, 210, 230), 1));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        btn.setPreferredSize(new Dimension(250, 60)); // Standard size for the grid

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(100, 149, 200));
                btn.setForeground(new Color(26, 35, 126));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(225, 235, 245));
                btn.setForeground(new Color(51, 51, 51));
            }
        });
    }

    @SuppressWarnings({"unchecked", "unused"})
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        Report_Btn = new javax.swing.JButton();
        Manage_Equipments_Btn = new javax.swing.JButton();
        Manage_Event_Btn = new javax.swing.JButton();
        Register_Event_Btn = new javax.swing.JButton();
        Exit_Btn = new javax.swing.JButton();
        Manage_Students_Btn = new javax.swing.JButton();
        Manage_Organizers_Btn = new javax.swing.JButton();
        Manage_Rooms_Btn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setAutoRequestFocus(false);
        setBackground(new java.awt.Color(244, 247, 250));
        setResizable(false);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(26, 35, 126));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Campus Event Registration System");
        jLabel1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        Report_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Report_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Report_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Report_Btn.setText("View Reports");
        Report_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Report_Btn.addActionListener(this::Report_BtnActionPerformed);

        Manage_Equipments_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Manage_Equipments_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Manage_Equipments_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Manage_Equipments_Btn.setText("Manage Equipment");
        Manage_Equipments_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Manage_Equipments_Btn.addActionListener(this::Manage_Equipments_BtnActionPerformed);

        Manage_Event_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Manage_Event_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Manage_Event_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Manage_Event_Btn.setText("Manage Events");
        Manage_Event_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Manage_Event_Btn.addActionListener(this::Manage_Event_BtnActionPerformed);

        Register_Event_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Register_Event_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Register_Event_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Register_Event_Btn.setText("Register for Event");
        Register_Event_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Register_Event_Btn.addActionListener(this::Register_Event_BtnActionPerformed);

        Exit_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Exit_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Exit_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Exit_Btn.setText("Exit");
        Exit_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Exit_Btn.addActionListener(this::Exit_BtnActionPerformed);

        Manage_Students_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Manage_Students_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Manage_Students_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Manage_Students_Btn.setText("Manage Students");
        Manage_Students_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Manage_Students_Btn.addActionListener(this::Manage_Students_BtnActionPerformed);

        Manage_Organizers_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Manage_Organizers_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Manage_Organizers_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Manage_Organizers_Btn.setText("Manage Organizers");
        Manage_Organizers_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Manage_Organizers_Btn.addActionListener(this::Manage_Organizers_BtnActionPerformed);

        Manage_Rooms_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Manage_Rooms_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Manage_Rooms_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Manage_Rooms_Btn.setText("Manage Rooms");
        Manage_Rooms_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Manage_Rooms_Btn.setRolloverEnabled(false);
        Manage_Rooms_Btn.addActionListener(this::Manage_Rooms_BtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(82, 82, 82)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Manage_Students_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Report_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Manage_Equipments_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Manage_Event_Btn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Manage_Organizers_Btn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Manage_Rooms_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, 218, Short.MAX_VALUE)
                    .addComponent(Register_Event_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Exit_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(119, 119, 119))
            .addGroup(layout.createSequentialGroup()
                .addGap(178, 178, 178)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 447, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(jLabel1)
                .addGap(57, 57, 57)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Manage_Students_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Manage_Organizers_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Manage_Rooms_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Register_Event_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Manage_Equipments_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Manage_Event_Btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Report_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Exit_Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(90, 90, 90))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Report_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new ReportFrame().setVisible(true);
    }

    private void Manage_Equipments_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new EquipmentFrame().setVisible(true);
    }

    private void Manage_Event_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new EventFrame().setVisible(true);
    }

    private void Register_Event_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new RegistrationFrame().setVisible(true);
    }

    private void Exit_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        System.exit(0);
    }

    private void Manage_Students_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new StudentFrame().setVisible(true);
    }

    private void Manage_Organizers_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new OrganizerFrame().setVisible(true);
    }

    private void Manage_Rooms_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new RoomFrame().setVisible(true);
    }



    public static void main(String[] args) {
        try {
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (UnsupportedLookAndFeelException ex) {
            System.err.println("Failed to initialize FlatLaf");
        }
        java.awt.EventQueue.invokeLater(() -> new MainMenuFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Exit_Btn;
    private javax.swing.JButton Manage_Equipments_Btn;
    private javax.swing.JButton Manage_Event_Btn;
    private javax.swing.JButton Manage_Organizers_Btn;
    private javax.swing.JButton Manage_Rooms_Btn;
    private javax.swing.JButton Manage_Students_Btn;
    private javax.swing.JButton Register_Event_Btn;
    private javax.swing.JButton Report_Btn;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
