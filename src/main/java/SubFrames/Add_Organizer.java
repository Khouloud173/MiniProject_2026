package SubFrames;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Add_Organizer extends javax.swing.JFrame {

    public Add_Organizer() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        applyStyle();
    }

    private void applyStyle() {
        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
        Color primaryBlue = new Color(26, 35, 126);

        for (java.awt.Component c : this.getContentPane().getComponents()) {
            if (c instanceof javax.swing.JLabel) {
                c.setFont(labelFont);
                c.setForeground(primaryBlue);
                ((javax.swing.JLabel) c).setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
            } else if (c instanceof javax.swing.JTextField) {
                c.setFont(fieldFont);
            }
        }

        Add_Organizer_Btn.setBackground(new Color(220, 230, 240));
        Add_Organizer_Btn.setForeground(new Color(51, 51, 51));
        Add_Organizer_Btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        Add_Organizer_Btn.setFocusPainted(false);
        Add_Organizer_Btn.setBorderPainted(false);
        Add_Organizer_Btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Add_Organizer_Btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent evt) {
                Add_Organizer_Btn.setBackground(new Color(100, 149, 200));
                Add_Organizer_Btn.setForeground(primaryBlue);
            }
            @Override public void mouseExited(MouseEvent evt) {
                Add_Organizer_Btn.setBackground(new Color(220, 230, 240));
                Add_Organizer_Btn.setForeground(new Color(51, 51, 51));
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ClubName_TextField = new javax.swing.JTextField();
        Add_Organizer_Btn = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        OrganizerName_TextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        OrganizerEmail_TextField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        ClubName_TextField.setPreferredSize(new java.awt.Dimension(100, 21));

        Add_Organizer_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Add_Organizer_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Add_Organizer_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Add_Organizer_Btn.setText("Add Organizer");
        Add_Organizer_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Add_Organizer_Btn.addActionListener(this::Add_Organizer_BtnActionPerformed);

        jLabel3.setBackground(new java.awt.Color(224, 230, 237));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(26, 35, 126));
        jLabel3.setText("Organizer Name :");
        jLabel3.setPreferredSize(new java.awt.Dimension(100, 21));

        jLabel4.setBackground(new java.awt.Color(224, 230, 237));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(26, 35, 126));
        jLabel4.setText("Club Name :");
        jLabel4.setPreferredSize(new java.awt.Dimension(100, 21));

        OrganizerName_TextField.setPreferredSize(new java.awt.Dimension(100, 21));

        jLabel1.setBackground(new java.awt.Color(224, 230, 237));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(26, 35, 126));
        jLabel1.setText("Organizer Email :");
        jLabel1.setPreferredSize(new java.awt.Dimension(100, 21));

        OrganizerEmail_TextField.setPreferredSize(new java.awt.Dimension(100, 21));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(57, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ClubName_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(OrganizerName_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(OrganizerEmail_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(Add_Organizer_Btn, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(OrganizerName_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(OrganizerEmail_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ClubName_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(Add_Organizer_Btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(65, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Add_Organizer_BtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_Organizer_BtnActionPerformed
        String name     = OrganizerName_TextField.getText().trim();
        String email    = OrganizerEmail_TextField.getText().trim();
        String clubName = ClubName_TextField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || clubName.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Please fill all fields!", "Validation Error",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!email.contains("@")) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Invalid email! Email must contain '@'.", "Validation Error",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Name must not be purely numeric
        if (name.matches("[0-9]+")) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Organizer name cannot consist of numbers only!", "Validation Error",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = Application_Gui.OrganizerFrame.Organizer_List.size() + 1;
        Classes.Organizer o = new Classes.Organizer(id, name, email, clubName);
        Application_Gui.OrganizerFrame.Organizer_List.add(o);
        Application_Gui.OrganizerFrame.staticLoadOrganizersToTable();
        System.out.println("Organizer added successfully");
        this.dispose();
    }//GEN-LAST:event_Add_Organizer_BtnActionPerformed

    /**
     * @param args the command line arguments
     */
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Organizer_Btn;
    private javax.swing.JTextField ClubName_TextField;
    private javax.swing.JTextField OrganizerEmail_TextField;
    private javax.swing.JTextField OrganizerName_TextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    // End of variables declaration//GEN-END:variables
}
