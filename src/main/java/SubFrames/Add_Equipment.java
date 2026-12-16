
package SubFrames;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.UIManager;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UnsupportedLookAndFeelException;

public class Add_Equipment extends javax.swing.JFrame {

    public Add_Equipment() {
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
                ((javax.swing.JLabel) c).setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
            } else if (c instanceof javax.swing.JTextField || c instanceof javax.swing.JSpinner) {
                c.setFont(fieldFont); // Applique la police au Spinner aussi !
            }
        }

        Add_New_Equipment_Btn.setBackground(new Color(220, 230, 240));
        Add_New_Equipment_Btn.setForeground(new Color(51, 51, 51));
        Add_New_Equipment_Btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        Add_New_Equipment_Btn.setFocusPainted(false);
        Add_New_Equipment_Btn.setBorderPainted(false);
        Add_New_Equipment_Btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Add_New_Equipment_Btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent evt) {
                Add_New_Equipment_Btn.setBackground(new Color(100, 149, 200));
                Add_New_Equipment_Btn.setForeground(primaryBlue);
            }
            @Override public void mouseExited(MouseEvent evt) {
                Add_New_Equipment_Btn.setBackground(new Color(220, 230, 240));
                Add_New_Equipment_Btn.setForeground(new Color(51, 51, 51));
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        Number_Spinner = new javax.swing.JSpinner();
        EquipmentName_TextField = new javax.swing.JTextField();
        Add_New_Equipment_Btn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel5.setBackground(new java.awt.Color(224, 230, 237));
        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(26, 35, 126));
        jLabel5.setText(" Equipment Name :");
        jLabel5.setPreferredSize(new java.awt.Dimension(100, 21));

        jLabel8.setBackground(new java.awt.Color(224, 230, 237));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(26, 35, 126));
        jLabel8.setText("Number :");
        jLabel8.setPreferredSize(new java.awt.Dimension(100, 21));

        EquipmentName_TextField.setPreferredSize(new java.awt.Dimension(100, 21));
        EquipmentName_TextField.addActionListener(this::EquipmentName_TextFieldActionPerformed);

        Add_New_Equipment_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Add_New_Equipment_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Add_New_Equipment_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Add_New_Equipment_Btn.setText("Add New Equipment");
        Add_New_Equipment_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Add_New_Equipment_Btn.addActionListener(this::Add_New_Equipment_BtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(89, 89, 89)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25)
                        .addComponent(Number_Spinner, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(EquipmentName_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Add_New_Equipment_Btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(75, 75, 75))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(70, 70, 70)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EquipmentName_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Number_Spinner))
                .addGap(28, 28, 28)
                .addComponent(Add_New_Equipment_Btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Add_New_Equipment_BtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_New_Equipment_BtnActionPerformed
        String name = EquipmentName_TextField.getText().trim();
        int qty = (Integer) Number_Spinner.getValue();

        if (name.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Please enter equipment name!", "Validation Error",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = 1;
        for (Classes.Equipment e : Application_Gui.EquipmentFrame.Equipment_List) {
            if (e.id >= id) id = e.id + 1;
        }
        Classes.Equipment eq = new Classes.Equipment(id, name, qty);
        Application_Gui.EquipmentFrame.Equipment_List.add(eq);
        Application_Gui.EquipmentFrame.staticLoadEquipmentToTable();
        System.out.println("Equipment added successfully");
        this.dispose();
    }//GEN-LAST:event_Add_New_Equipment_BtnActionPerformed

    private void EquipmentName_TextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EquipmentName_TextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_EquipmentName_TextFieldActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_New_Equipment_Btn;
    private javax.swing.JTextField EquipmentName_TextField;
    private javax.swing.JSpinner Number_Spinner;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    // End of variables declaration//GEN-END:variables
}
