package SubFrames; 

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import com.formdev.flatlaf.FlatLightLaf;

public class Add_Room extends javax.swing.JFrame {

    public Add_Room() {
        initComponents();
        this.setLocationRelativeTo(null);
        // Fond moderne bleuté
        this.getContentPane().setBackground(new Color(244, 247, 250));
        setupComponents();
    }

    private void setupComponents() {
        // --- Style des Labels ---
        for (javax.swing.JLabel lbl : new javax.swing.JLabel[]{jLabel3, jLabel1, jLabel4}) {
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
            lbl.setForeground(new Color(26, 35, 126));
            // Aligne le texte à droite pour un rendu propre et professionnel
           lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT); 
        
        }

        // --- Style des TextFields ---
        for (javax.swing.JTextField tf : new javax.swing.JTextField[]{RoomNumber_TextField, Building_TextField, Capacity_TextField}) {
            tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 200, 225), 1),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
            tf.setBackground(Color.WHITE);
            tf.setForeground(new Color(50, 50, 50));
            tf.setText(""); // Efface les textes par défaut "jTextField1", etc.
        }

        // --- Style du Bouton (jButton2) ---
        Add_Room_Btn.setBackground(new Color(220, 230, 240));
        Add_Room_Btn.setForeground(new Color(51, 51, 51));
        Add_Room_Btn.setFocusPainted(false);
        Add_Room_Btn.setBorderPainted(false);
        Add_Room_Btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Add_Room_Btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        // Effet Hover sur le bouton
        Add_Room_Btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent evt) {
                Add_Room_Btn.setBackground(new Color(100, 149, 200));
                Add_Room_Btn.setForeground(new Color(26, 35, 126));
            }
            @Override public void mouseExited(MouseEvent evt) {
                Add_Room_Btn.setBackground(new Color(220, 230, 240));
                Add_Room_Btn.setForeground(new Color(51, 51, 51));
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Capacity_TextField = new javax.swing.JTextField();
        Add_Room_Btn = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        RoomNumber_TextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        Building_TextField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Capacity_TextField.setPreferredSize(new java.awt.Dimension(100, 21));

        Add_Room_Btn.setBackground(new java.awt.Color(224, 230, 237));
        Add_Room_Btn.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        Add_Room_Btn.setForeground(new java.awt.Color(51, 51, 51));
        Add_Room_Btn.setText("Add Room");
        Add_Room_Btn.setPreferredSize(new java.awt.Dimension(200, 50));
        Add_Room_Btn.addActionListener(this::Add_Room_BtnActionPerformed);

        jLabel3.setBackground(new java.awt.Color(224, 230, 237));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(26, 35, 126));
        jLabel3.setText("Room Number :");
        jLabel3.setPreferredSize(new java.awt.Dimension(100, 21));

        jLabel4.setBackground(new java.awt.Color(224, 230, 237));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(26, 35, 126));
        jLabel4.setText("Capacity :");
        jLabel4.setPreferredSize(new java.awt.Dimension(100, 21));

        RoomNumber_TextField.setPreferredSize(new java.awt.Dimension(100, 21));

        jLabel1.setBackground(new java.awt.Color(224, 230, 237));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(26, 35, 126));
        jLabel1.setText("Building:");
        jLabel1.setPreferredSize(new java.awt.Dimension(100, 21));

        Building_TextField.setPreferredSize(new java.awt.Dimension(100, 21));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(Add_Room_Btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(48, 48, 48)
                        .addComponent(Capacity_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(RoomNumber_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(Building_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(RoomNumber_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Building_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Capacity_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(Add_Room_Btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(65, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Add_Room_BtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_Room_BtnActionPerformed
        String roomNumber = RoomNumber_TextField.getText().trim();
        String building   = Building_TextField.getText().trim();
        String capStr     = Capacity_TextField.getText().trim();

        if (roomNumber.isEmpty() || building.isEmpty() || capStr.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Please fill all fields!", "Validation Error",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int capacity;
        try {
            capacity = Integer.parseInt(capStr);
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Capacity must be a number!", "Validation Error",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        Classes.Room r = new Classes.Room(roomNumber, building, capacity);
        Application_Gui.RoomFrame.Room_List.add(r);
        Application_Gui.RoomFrame.staticLoadRoomsToTable();
        System.out.println("Room added successfully");
        this.dispose();
    }//GEN-LAST:event_Add_Room_BtnActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Room_Btn;
    private javax.swing.JTextField Building_TextField;
    private javax.swing.JTextField Capacity_TextField;
    private javax.swing.JTextField RoomNumber_TextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    // End of variables declaration//GEN-END:variables
}
