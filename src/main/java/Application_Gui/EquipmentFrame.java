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
import javax.swing.DefaultListModel;
import javax.swing.JPanel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public final class EquipmentFrame extends javax.swing.JFrame {

    public static ArrayList<Classes.Equipment> Equipment_List = new ArrayList<>();
    private static EquipmentFrame _instance;

    public EquipmentFrame() {
        initComponents();
        _instance = this;
        this.setTitle("Manage Equipment");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(244, 247, 250));
        this.setResizable(true);

        applyCustomLayout();
        setupButtons();
        setupSearch();
        loadEquipmentToList();
        this.pack();
    }

    private void applyCustomLayout() {
        this.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        topPanel.setOpaque(false);
        topPanel.add(Add_Equipment_Btn);
        topPanel.add(Edit_Equipment_Btn);
        topPanel.add(Delete_Equipment_Btn);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        searchPanel.setOpaque(false);
        searchPanel.add(Search_Label);
        searchPanel.add(Search_TextField);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.add(topPanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);

        this.add(headerPanel, BorderLayout.NORTH);
        this.add(jScrollPane1, BorderLayout.CENTER);

        jScrollPane1.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(0, 20, 20, 20),
            BorderFactory.createLineBorder(new Color(200, 215, 230), 1)
        ));
    }

    private void setupButtons() {
        styleBtn(Add_Equipment_Btn, false);
        styleBtn(Edit_Equipment_Btn, false);
        styleBtn(Delete_Equipment_Btn, true);
    }

    private void styleBtn(javax.swing.JButton btn, boolean isDanger) {
        btn.setBackground(new Color(225, 235, 245));
        btn.setForeground(new Color(51, 51, 51));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(200, 210, 230), 1));
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(180, 45));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 15));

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

    private void setupSearch() {
        Search_Label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        Search_Label.setForeground(new Color(26, 35, 126));
        Search_TextField.setPreferredSize(new Dimension(200, 35));
        Search_TextField.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { filter(); }
            @Override public void removeUpdate(DocumentEvent e) { filter(); }
            @Override public void changedUpdate(DocumentEvent e) { filter(); }
            private void filter() {
                String text = Search_TextField.getText().toLowerCase().trim();
                DefaultListModel<String> model = new DefaultListModel<>();
                for (Classes.Equipment eq : Equipment_List) {
                    if (eq.name.toLowerCase().contains(text)) {
                        model.addElement(eq.name + " [Qty: " + eq.quantity + "]");
                    }
                }
                Equipment_List_Display.setModel(model);
            }
        });
    }

    public static void loadEquipmentToList() {
        if (_instance == null) return;
        DefaultListModel<String> model = new DefaultListModel<>();
        for (Classes.Equipment e : Equipment_List) {
            String display = e.name + " [Qty: " + e.quantity + "]";
            model.addElement(display);
        }
        _instance.Equipment_List_Display.setModel(model);
    }

    // Keep old name for compatibility with Add_Equipment subframe
    public static void staticLoadEquipmentToTable() {
        loadEquipmentToList();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        Add_Equipment_Btn    = new javax.swing.JButton();
        Edit_Equipment_Btn   = new javax.swing.JButton();
        Delete_Equipment_Btn = new javax.swing.JButton();
        Search_Label         = new javax.swing.JLabel();
        Search_TextField     = new javax.swing.JTextField();
        jScrollPane1         = new javax.swing.JScrollPane();
        Equipment_List_Display = new javax.swing.JList<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Add_Equipment_Btn.setText("Add Equipment");
        Add_Equipment_Btn.addActionListener(evt -> Add_Equipment_BtnActionPerformed(evt));

        Edit_Equipment_Btn.setText("Edit Selected");
        Edit_Equipment_Btn.addActionListener(evt -> Edit_Equipment_BtnActionPerformed(evt));

        Delete_Equipment_Btn.setText("Delete Selected");
        Delete_Equipment_Btn.addActionListener(evt -> Delete_Equipment_BtnActionPerformed(evt));

        Search_Label.setText("Search :");

        Equipment_List_Display.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        Equipment_List_Display.setFixedCellHeight(35);
        Equipment_List_Display.setSelectionBackground(new Color(100, 149, 200));
        Equipment_List_Display.setSelectionForeground(new Color(26, 35, 126));
        jScrollPane1.setViewportView(Equipment_List_Display);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );

        pack();
    }

    private void Add_Equipment_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        new SubFrames.Add_Equipment().setVisible(true);
    }

    private void Edit_Equipment_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int idx = Equipment_List_Display.getSelectedIndex();
        if (idx == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an equipment to edit.");
            return;
        }
        Classes.Equipment target = Equipment_List.get(idx);

        javax.swing.JTextField nameField = new javax.swing.JTextField(target.name, 20);
        javax.swing.JSpinner qtySpinner = new javax.swing.JSpinner(
            new javax.swing.SpinnerNumberModel(target.quantity, 0, 1000, 1));
        Object[] fields = {"Equipment Name:", nameField, "Quantity:", qtySpinner};
        int result = javax.swing.JOptionPane.showConfirmDialog(this, fields, "Edit Equipment",
            javax.swing.JOptionPane.OK_CANCEL_OPTION);
        if (result == javax.swing.JOptionPane.OK_OPTION) {
            target.name = nameField.getText().trim();
            target.quantity = (int) qtySpinner.getValue();
            loadEquipmentToList();
        }
    }

    private void Delete_Equipment_BtnActionPerformed(java.awt.event.ActionEvent evt) {
        int idx = Equipment_List_Display.getSelectedIndex();
        if (idx == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an equipment to delete.");
            return;
        }
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this equipment?", "Confirm Delete",
            javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            Equipment_List.remove(idx);
            loadEquipmentToList();
        }
    }

    // Variables declaration
    private javax.swing.JButton Add_Equipment_Btn;
    private javax.swing.JButton Delete_Equipment_Btn;
    private javax.swing.JButton Edit_Equipment_Btn;
    private javax.swing.JLabel Search_Label;
    private javax.swing.JTextField Search_TextField;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JList<String> Equipment_List_Display;
}
