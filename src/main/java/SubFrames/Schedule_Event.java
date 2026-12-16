
package SubFrames;

import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.UIManager;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UnsupportedLookAndFeelException;

public class Schedule_Event extends javax.swing.JFrame {

    public Schedule_Event() {
        initComponents();
        this.setTitle("Schedule New Event");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        applyStyle();
        loadCombos();
    }

    private void loadCombos() {
        SelectRoom_ComboBox.removeAllItems();
        for (Classes.Room r : Application_Gui.RoomFrame.Room_List) {
            SelectRoom_ComboBox.addItem(r.roomNumber + " - " + r.building);
        }
        SelectOrganizer_ComboBox.removeAllItems();
        for (Classes.Organizer o : Application_Gui.OrganizerFrame.Organizer_List) {
            SelectOrganizer_ComboBox.addItem(o.clubName + " - " + o.name);
        }
    }

    private void applyStyle() {
        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
        Color primaryBlue = new Color(26, 35, 126);
        Color fieldBorderColor = new Color(200, 210, 230);

        // Style all components in the content pane
        for (java.awt.Component c : this.getContentPane().getComponents()) {
            if (c instanceof javax.swing.JLabel jLabel) {
                c.setFont(labelFont);
                c.setForeground(primaryBlue);
                jLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
            } else if (c instanceof javax.swing.JTextField || c instanceof javax.swing.JSpinner || c instanceof javax.swing.JComboBox) {
                c.setFont(fieldFont);
                if (c instanceof javax.swing.JTextField tf) {
                    tf.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(fieldBorderColor, 1),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                    ));
                }
                c.setPreferredSize(new Dimension(200, 35));
            }
        }

        // Style the "Schedule Event" Button
        Schedule_Event_Btn.setBackground(new Color(225, 235, 245));
        Schedule_Event_Btn.setForeground(new Color(51, 51, 51));
        Schedule_Event_Btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        Schedule_Event_Btn.setFocusPainted(false);
        Schedule_Event_Btn.setBorder(BorderFactory.createLineBorder(new Color(200, 210, 230), 1));
        Schedule_Event_Btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Schedule_Event_Btn.setPreferredSize(new Dimension(200, 50));

        Schedule_Event_Btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent evt) {
                Schedule_Event_Btn.setBackground(new Color(100, 149, 200));
                Schedule_Event_Btn.setForeground(Color.WHITE);
            }
            @Override public void mouseExited(MouseEvent evt) {
                Schedule_Event_Btn.setBackground(new Color(225, 235, 245));
                Schedule_Event_Btn.setForeground(new Color(51, 51, 51));
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        EventDate_TextField = new javax.swing.JTextField();
        StartHour_TextField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        EventCode_TextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        EventTitle_TextField = new javax.swing.JTextField();
        EndHour_TextField = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        SelectRoom_ComboBox = new javax.swing.JComboBox<>();
        SelectOrganizer_ComboBox = new javax.swing.JComboBox<>();
        MaxParticipants_Spinner = new javax.swing.JSpinner(new javax.swing.SpinnerNumberModel(1, 1, 1000, 1));
        Schedule_Event_Btn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel3.setText("Event Code :");
        jLabel2.setText("Start Hour :");
        jLabel4.setText("Event Date :");
        jLabel1.setText("Event Title :");
        jLabel5.setText("End Hour :");
        jLabel6.setText("Select Organizer :");
        jLabel7.setText("Select Room :");
        jLabel8.setText("Max Participants :");

        Schedule_Event_Btn.setText("Schedule Event");
        Schedule_Event_Btn.addActionListener(this::Schedule_Event_BtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(EventCode_TextField)
                            .addComponent(EventTitle_TextField)
                            .addComponent(EventDate_TextField)
                            .addComponent(StartHour_TextField)
                            .addComponent(EndHour_TextField)
                            .addComponent(MaxParticipants_Spinner)
                            .addComponent(SelectRoom_ComboBox, 0, 250, Short.MAX_VALUE)
                            .addComponent(SelectOrganizer_ComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addComponent(Schedule_Event_Btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EventCode_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EventTitle_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EventDate_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(StartHour_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EndHour_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(MaxParticipants_Spinner, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SelectRoom_ComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SelectOrganizer_ComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(Schedule_Event_Btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Schedule_Event_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        String code = EventCode_TextField.getText().trim();
        String title = EventTitle_TextField.getText().trim();
        String date = EventDate_TextField.getText().trim();
        String start = StartHour_TextField.getText().trim();
        String end = EndHour_TextField.getText().trim();
        int max = (int) MaxParticipants_Spinner.getValue();

        // --- 1. Empty field check ---
        if (code.isEmpty() || title.isEmpty() || date.isEmpty() || start.isEmpty() || end.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        // --- 2. Hour parsing & logical order check ---
        int startHour, endHour;
        try {
            startHour = Integer.parseInt(start);
            endHour   = Integer.parseInt(end);
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Start Hour and End Hour must be numbers!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (startHour < 0 || startHour > 23 || endHour < 0 || endHour > 23) {
            javax.swing.JOptionPane.showMessageDialog(this, "Hours must be between 0 and 23!", "Validation Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (endHour <= startHour) {
            javax.swing.JOptionPane.showMessageDialog(this, "End Hour must be greater than Start Hour!", "Validation Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        // --- 3. Duplicate event code check ---
        for (Classes.Event existing : Application_Gui.EventFrame.Event_List) {
            if (existing.code.equalsIgnoreCase(code)) {
                javax.swing.JOptionPane.showMessageDialog(this, "An event with code \"" + code + "\" already exists!", "Duplicate Code", javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        // --- 4. Resolve selected room ---
        int roomIdx = SelectRoom_ComboBox.getSelectedIndex();
        Classes.Room selectedRoom = null;
        if (roomIdx >= 0 && roomIdx < Application_Gui.RoomFrame.Room_List.size()) {
            selectedRoom = Application_Gui.RoomFrame.Room_List.get(roomIdx);
        }

        // --- 5. Room capacity vs max participants check ---
        if (selectedRoom != null && max > selectedRoom.capacity) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Max Participants (" + max + ") exceeds the room capacity (" + selectedRoom.capacity + ")!\n"
                + "Please reduce the participant count or choose a larger room.",
                "Capacity Exceeded", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        // --- 6. Room / date conflict check ---
        if (selectedRoom != null) {
            Classes.Event tempEvent = new Classes.Event(code, title, date, startHour, endHour, max);
            tempEvent.assignRoom(selectedRoom);
            for (Classes.Event existing : Application_Gui.EventFrame.Event_List) {
                if (existing.room != null
                        && existing.room.roomNumber.equals(selectedRoom.roomNumber)
                        && existing.room.building.equals(selectedRoom.building)
                        && tempEvent.hasConflict(existing)) {
                    javax.swing.JOptionPane.showMessageDialog(this,
                        "Room conflict detected!\n"
                        + "Room \"" + selectedRoom.roomNumber + " - " + selectedRoom.building + "\"\n"
                        + "is already booked on " + date + " from " + existing.startHour + "h to " + existing.endHour + "h\n"
                        + "by event: \"" + existing.title + "\".",
                        "Room Conflict", javax.swing.JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        }

        // --- 7. Build and save the event ---
        Classes.Event event = new Classes.Event(code, title, date, startHour, endHour, max);
        event.assignRoom(selectedRoom);

        int orgIdx = SelectOrganizer_ComboBox.getSelectedIndex();
        if (orgIdx >= 0 && orgIdx < Application_Gui.OrganizerFrame.Organizer_List.size()) {
            event.organizer = Application_Gui.OrganizerFrame.Organizer_List.get(orgIdx);
        }

        Application_Gui.EventFrame.Event_List.add(event);
        Application_Gui.EventFrame.staticLoadEventsToTable();
        javax.swing.JOptionPane.showMessageDialog(this, "Event scheduled successfully!", "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        this.dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField EndHour_TextField;
    private javax.swing.JTextField EventCode_TextField;
    private javax.swing.JTextField EventDate_TextField;
    private javax.swing.JTextField EventTitle_TextField;
    private javax.swing.JSpinner MaxParticipants_Spinner;
    private javax.swing.JButton Schedule_Event_Btn;
    private javax.swing.JComboBox<String> SelectOrganizer_ComboBox;
    private javax.swing.JComboBox<String> SelectRoom_ComboBox;
    private javax.swing.JTextField StartHour_TextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    // End of variables declaration//GEN-END:variables
}
