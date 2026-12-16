
package SubFrames;

import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;

public class Add_Student extends javax.swing.JFrame {

    public Add_Student() {
        initComponents();
        this.setTitle("Add New Student");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        applyStyle();
    }

    private void applyStyle() {
        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
        Color textColor = new Color(51, 51, 51);
        Color primaryBlue = new Color(26, 35, 126);
        Color fieldBorderColor = new Color(200, 210, 230);

        for (java.awt.Component c : this.getContentPane().getComponents()) {
            if (c instanceof javax.swing.JLabel) {
                c.setFont(labelFont);
                c.setForeground(primaryBlue);
            } else if (c instanceof javax.swing.JTextField) {
                c.setFont(fieldFont);
                c.setForeground(textColor);
                javax.swing.JTextField tf = (javax.swing.JTextField) c;
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(fieldBorderColor, 1),
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
                tf.setPreferredSize(new Dimension(200, 35));
            }
        }

        Add_Student_Btn.setBackground(new Color(225, 235, 245));
        Add_Student_Btn.setForeground(textColor);
        Add_Student_Btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        Add_Student_Btn.setFocusPainted(false);
        Add_Student_Btn.setBorder(BorderFactory.createLineBorder(new Color(200, 210, 230), 1));
        Add_Student_Btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Add_Student_Btn.setPreferredSize(new Dimension(200, 50));

        Add_Student_Btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent evt) {
                Add_Student_Btn.setBackground(new Color(100, 149, 200));
                Add_Student_Btn.setForeground(Color.WHITE);
            }
            @Override public void mouseExited(MouseEvent evt) {
                Add_Student_Btn.setBackground(new Color(225, 235, 245));
                Add_Student_Btn.setForeground(textColor);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        StudentLevel_TextField = new javax.swing.JTextField();
        StudentDepartement_TextField = new javax.swing.JTextField();
        Add_Student_Btn = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        StudentName_TextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        StudentEmail_TextField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Add_Student_Btn.setText("Add Student");
        Add_Student_Btn.addActionListener(this::Add_Student_BtnActionPerformed);

        jLabel3.setText("Name :");
        jLabel2.setText("Department :");
        jLabel4.setText("Level :");
        jLabel1.setText("Email :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(StudentName_TextField, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                            .addComponent(StudentEmail_TextField)
                            .addComponent(StudentLevel_TextField)
                            .addComponent(StudentDepartement_TextField)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addComponent(Add_Student_Btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(StudentName_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(StudentEmail_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(StudentLevel_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(StudentDepartement_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(Add_Student_Btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Add_Student_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        String name       = StudentName_TextField.getText().trim();
        String email      = StudentEmail_TextField.getText().trim();
        String level      = StudentLevel_TextField.getText().trim();
        String department = StudentDepartement_TextField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || level.isEmpty() || department.isEmpty()) {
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
                "Student name cannot consist of numbers only!", "Validation Error",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = 1;
        for (Classes.Student st : Application_Gui.StudentFrame.Students_List) {
            if (st.id >= id) id = st.id + 1;
        }
        Classes.Student s = new Classes.Student(id, name, email, level, department);
        Application_Gui.StudentFrame.Students_List.add(s);
        Application_Gui.StudentFrame.staticLoadStudentsToTable();
        this.dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Student_Btn;
    private javax.swing.JTextField StudentDepartement_TextField;
    private javax.swing.JTextField StudentEmail_TextField;
    private javax.swing.JTextField StudentLevel_TextField;
    private javax.swing.JTextField StudentName_TextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    // End of variables declaration//GEN-END:variables
}
