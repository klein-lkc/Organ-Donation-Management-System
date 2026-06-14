/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import static java.util.Collections.list;
import java.util.List;
import java.util.Objects;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.BloodDetails;
import model.EBloodType;
import model.Donor;
import service.BloodService;
import service.DonorService;
import util.Exportation;


/**
 *
 * @author PC
 */
public class bloodDetailsPanel extends javax.swing.JPanel {

    /**
     * Creates new form patientframe
     */
    private DefaultTableModel tableModel = new DefaultTableModel();
    
    private List<Donor> donorList = new ArrayList<>();

private void loadDonors() {
    try {
        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
        DonorService service = (DonorService) theRegistry.lookup("Donor-service");
        donorList = service.findAllDonorRecords();

        donorbx.removeAllItems();
        donorbx.addItem("-- Select Donor --");
        for (Donor d : donorList) {
            donorbx.addItem(d.getDonorId() + " - " + d.getD_fullName());
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
}
    public void refreshTable() throws RemoteException {
        System.out.println("refreshTable called");
        try {
        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
        BloodService service = (BloodService) theRegistry.lookup("Blood-Service");
        List<BloodDetails> bloods = service.findAllBloodDetailRecord();

        DefaultTableModel model = (DefaultTableModel) bloodTable.getModel();
        model.setRowCount(0);
        model.setColumnCount(0);

        model.addColumn("Blood ID");
        model.addColumn("BLOOD TYPE");
        model.addColumn("HEMOGLOBIN");
        model.addColumn("HIV NEGATIVE");
        model.addColumn("HEPATITIS NEGATIVE");
        model.addColumn("LAST TEST DATE");
        model.addColumn("DONOR");

        for (BloodDetails b : bloods) {
            Object[] row = {
                b.getBloodId(),
                b.getBloodType(),
                b.getHemoglobinLevel(),
                b.isHivNegative() ? "YES" : "NO",
                b.isHepatitisNegative() ? "YES" : "NO",
                b.getLastTestDate(),
                b.getDonor() != null ? b.getDonor().getDonorId() : "N/A"
            };
            model.addRow(row);
        }

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Erreur chargement : " + ex.getMessage());
    }
    }
    
    
    public bloodDetailsPanel() throws RemoteException {
        initComponents();
         loadDonors();
         refreshTable();
         
         bloodTable.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        int row = bloodTable.getSelectedRow();
        if (row != -1) {
            bloodgroupbx.setSelectedItem(bloodTable.getValueAt(row, 1).toString());
            hemoglobintxt.setText(bloodTable.getValueAt(row, 2).toString());
            hivbx.setSelectedItem(bloodTable.getValueAt(row, 3).toString());
            hepatitisbx.setSelectedItem(bloodTable.getValueAt(row, 4).toString());
            String linkedDonorId = bloodTable.getValueAt(row, 6).toString();
            
            if (linkedDonorId.equals("N/A")) {
                donorbx.setSelectedIndex(0);
            } else {
                
                for (int i = 1; i < donorbx.getItemCount(); i++) {
                    if (donorbx.getItemAt(i).toString().startsWith(linkedDonorId)) {
                        donorbx.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }
    }
});
         
        jPanel4.setLayout(new java.awt.GridLayout(1, 4, 8, 8));
jPanel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(8,12,8,12));

String[] labels  = {"TOTAL","COMPATIBLE","WAITING","CRITICAL"};
String[] valeurs = {"29","5","0","4"};
java.awt.Color[] couleurs = {
    new java.awt.Color(79,195,247),
    new java.awt.Color(26,170,110),
    new java.awt.Color(224,160,32),
    new java.awt.Color(224,96,96)
};

for (int i = 0; i < 4; i++) {
    javax.swing.JPanel carte = new javax.swing.JPanel(new java.awt.BorderLayout());
    carte.setBackground(new java.awt.Color(8,15,26));
    carte.setBorder(javax.swing.BorderFactory.createCompoundBorder(
        javax.swing.BorderFactory.createLineBorder(new java.awt.Color(26,58,92)),
        javax.swing.BorderFactory.createEmptyBorder(5,12,5,12)
    ));
    javax.swing.JLabel lbl = new javax.swing.JLabel(labels[i]);
    lbl.setForeground(new java.awt.Color(68,102,136));
    lbl.setFont(new java.awt.Font("Segoe UI",0,9));
    javax.swing.JLabel val = new javax.swing.JLabel(valeurs[i]);
    val.setForeground(couleurs[i]);
    val.setFont(new java.awt.Font("Segoe UI",1,22));
    carte.add(lbl, java.awt.BorderLayout.NORTH);
    carte.add(val, java.awt.BorderLayout.CENTER);
    jPanel4.add(carte);
}
//[0,153,153]
bloodTable.setBackground(new java.awt.Color(15, 25, 50));
bloodTable.setForeground(new java.awt.Color(200, 220, 255));
bloodTable.setGridColor(new java.awt.Color(40, 70, 120));
bloodTable.setRowHeight(32);
bloodTable.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
bloodTable.setSelectionBackground(new java.awt.Color(0, 150, 100));
bloodTable.setSelectionForeground(new java.awt.Color(255, 255, 255));
bloodTable.getTableHeader().setBackground(new java.awt.Color(0, 80, 140));
bloodTable.getTableHeader().setForeground(new java.awt.Color(0, 153, 153));
bloodTable.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
bloodTable.setShowVerticalLines(true);
bloodTable.setShowHorizontalLines(true);
bloodTable.setIntercellSpacing(new java.awt.Dimension(1, 1));
jScrollPane1.getViewport().setBackground(new java.awt.Color(15, 25, 50));
bloodTable.setFillsViewportHeight(true);


    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        exportCsvBtn = new javax.swing.JButton();
        exportExcelBtn = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jSplitPane1 = new javax.swing.JSplitPane();
        jPanel5 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        hemoglobintxt = new javax.swing.JTextField();
        hivbx = new javax.swing.JComboBox<>();
        registerBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        viewBtn = new javax.swing.JButton();
        searchBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        bloodgroupbx = new javax.swing.JComboBox<>();
        donorbx = new javax.swing.JComboBox<>();
        hepatitisbx = new javax.swing.JComboBox<>();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        bloodTable = new javax.swing.JTable();

        setBackground(new java.awt.Color(12, 24, 37));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(8, 15, 26));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(79, 195, 247));
        jLabel1.setText("Donor Registry");

        jPanel2.setBackground(new java.awt.Color(8, 15, 26));

        exportCsvBtn.setBackground(new java.awt.Color(26, 170, 110));
        exportCsvBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        exportCsvBtn.setForeground(new java.awt.Color(255, 255, 255));
        exportCsvBtn.setText("Export CSV");
        exportCsvBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exportCsvBtnActionPerformed(evt);
            }
        });

        exportExcelBtn.setBackground(new java.awt.Color(21, 101, 192));
        exportExcelBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        exportExcelBtn.setForeground(new java.awt.Color(255, 255, 255));
        exportExcelBtn.setText("export excel");
        exportExcelBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exportExcelBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(exportCsvBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 94, Short.MAX_VALUE)
                .addComponent(exportExcelBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(exportCsvBtn)
                    .addComponent(exportExcelBtn))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(540, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(155, 155, 155)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(12, 24, 37));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(8, 15, 26));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1302, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jPanel3.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        jSplitPane1.setDividerLocation(260);
        jSplitPane1.setDividerSize(1);

        jPanel5.setBackground(new java.awt.Color(8, 15, 26));
        jPanel5.setLayout(null);

        jLabel4.setBackground(new java.awt.Color(128, 203, 196));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(128, 203, 196));
        jLabel4.setText(" Blood Information");
        jPanel5.add(jLabel4);
        jLabel4.setBounds(16, 5, 219, 32);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(96, 128, 160));
        jLabel5.setText("HEMOGLOBIN ");
        jPanel5.add(jLabel5);
        jLabel5.setBounds(20, 140, 150, 20);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(96, 128, 160));
        jLabel6.setText("HIV ");
        jPanel5.add(jLabel6);
        jLabel6.setBounds(20, 220, 150, 20);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(96, 128, 160));
        jLabel7.setText("HEPATITIS B ");
        jPanel5.add(jLabel7);
        jLabel7.setBounds(20, 330, 150, 20);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(96, 128, 160));
        jLabel8.setText("BLOOD GROUP");
        jPanel5.add(jLabel8);
        jLabel8.setBounds(20, 60, 150, 20);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(96, 128, 160));
        jLabel9.setText("DONOR ");
        jPanel5.add(jLabel9);
        jLabel9.setBounds(20, 440, 150, 20);

        hemoglobintxt.setBackground(new java.awt.Color(30, 41, 72));
        hemoglobintxt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        hemoglobintxt.setForeground(new java.awt.Color(220, 230, 255));
        hemoglobintxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hemoglobintxtActionPerformed(evt);
            }
        });
        jPanel5.add(hemoglobintxt);
        hemoglobintxt.setBounds(20, 170, 210, 31);

        hivbx.setBackground(new java.awt.Color(30, 41, 72));
        hivbx.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        hivbx.setForeground(new java.awt.Color(220, 230, 255));
        hivbx.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "YES", "NO" }));
        jPanel5.add(hivbx);
        hivbx.setBounds(20, 260, 210, 31);

        registerBtn.setBackground(new java.awt.Color(26, 170, 110));
        registerBtn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        registerBtn.setText("REGISTER");
        registerBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerBtnActionPerformed(evt);
            }
        });
        jPanel5.add(registerBtn);
        registerBtn.setBounds(20, 630, 230, 33);

        deleteBtn.setBackground(new java.awt.Color(192, 57, 43));
        deleteBtn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        deleteBtn.setText("DELETE");
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });
        jPanel5.add(deleteBtn);
        deleteBtn.setBounds(140, 680, 110, 33);

        updateBtn.setBackground(new java.awt.Color(21, 101, 192));
        updateBtn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        updateBtn.setText("UPDATE");
        updateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateBtnActionPerformed(evt);
            }
        });
        jPanel5.add(updateBtn);
        updateBtn.setBounds(20, 680, 110, 33);

        viewBtn.setBackground(new java.awt.Color(10, 32, 24));
        viewBtn.setForeground(new java.awt.Color(26, 170, 110));
        viewBtn.setText("VIEW ALL");
        viewBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewBtnActionPerformed(evt);
            }
        });
        jPanel5.add(viewBtn);
        viewBtn.setBounds(140, 720, 110, 30);

        searchBtn.setBackground(new java.awt.Color(45, 90, 122));
        searchBtn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        searchBtn.setText("SEARCH");
        searchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchBtnActionPerformed(evt);
            }
        });
        jPanel5.add(searchBtn);
        searchBtn.setBounds(20, 720, 110, 33);

        clearBtn.setBackground(new java.awt.Color(26, 32, 48));
        clearBtn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        clearBtn.setForeground(new java.awt.Color(170, 170, 170));
        clearBtn.setText("CLEAR");
        clearBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearBtnActionPerformed(evt);
            }
        });
        jPanel5.add(clearBtn);
        clearBtn.setBounds(20, 760, 220, 33);

        bloodgroupbx.setBackground(new java.awt.Color(30, 41, 72));
        bloodgroupbx.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        bloodgroupbx.setForeground(new java.awt.Color(220, 230, 255));
        bloodgroupbx.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A_POSITIVE", "A_NEGATIVE", "B_POSITIVE", "B_NEGATIVE", "AB_POSITIVE", "AB_NEGATIVE", "O_POSITIVE", "O_NEGATIVE" }));
        jPanel5.add(bloodgroupbx);
        bloodgroupbx.setBounds(20, 90, 210, 31);

        donorbx.setBackground(new java.awt.Color(30, 41, 72));
        donorbx.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        donorbx.setForeground(new java.awt.Color(220, 230, 255));
        donorbx.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "YES", "NO" }));
        donorbx.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                donorbxActionPerformed(evt);
            }
        });
        jPanel5.add(donorbx);
        donorbx.setBounds(20, 480, 210, 31);

        hepatitisbx.setBackground(new java.awt.Color(30, 41, 72));
        hepatitisbx.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        hepatitisbx.setForeground(new java.awt.Color(220, 230, 255));
        hepatitisbx.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "YES", "NO" }));
        hepatitisbx.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hepatitisbxActionPerformed(evt);
            }
        });
        jPanel5.add(hepatitisbx);
        hepatitisbx.setBounds(20, 370, 210, 31);

        jSplitPane1.setLeftComponent(jPanel5);

        jPanel6.setBackground(new java.awt.Color(12, 24, 37));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jScrollPane2.setBackground(new java.awt.Color(0, 0, 153));

        bloodTable.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        bloodTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "BLOOD ID", "BLOOD TYPE", "HEMOGLOBIN", "HIV NEGATIVE", "HEPATITIS NEGATIVE ", "LAST TEST DATE", "DONOR"
            }
        ));
        jScrollPane2.setViewportView(bloodTable);

        jPanel6.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jSplitPane1.setRightComponent(jPanel6);

        jPanel3.add(jSplitPane1, java.awt.BorderLayout.CENTER);

        add(jPanel3, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void registerBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerBtnActionPerformed
        // TODO add your handling code here:
       if (hemoglobintxt.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Hemoglobin level can't be empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (donorbx.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Please select a Donor", "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        double hemoglobin = Double.parseDouble(hemoglobintxt.getText().trim());

        if (hemoglobin <= 0) {
            JOptionPane.showMessageDialog(this, "Hemoglobin level must be greater than 0", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }

        
        Donor selectedDonor = donorList.get(donorbx.getSelectedIndex() - 1);

        
        BloodDetails bloodObj = new BloodDetails();
        bloodObj.setBloodType(EBloodType.valueOf(bloodgroupbx.getSelectedItem().toString()));
        bloodObj.setHemoglobinLevel(hemoglobin);
        bloodObj.setHivNegative(hivbx.getSelectedItem().toString().equals("YES"));
        bloodObj.setHepatitisNegative(hepatitisbx.getSelectedItem().toString().equals("YES"));
        bloodObj.setLastTestDate(new Date());
        bloodObj.setDonor(selectedDonor);

        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
        BloodService service = (BloodService) theRegistry.lookup("Blood-Service");

        service.registerBloodDetailsRecord(bloodObj);

        JOptionPane.showMessageDialog(this, "Blood Details RECORDED !", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
        refreshTable();

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Hemoglobin must be a decimal number (ex: 13.5)", "VALIDATION", JOptionPane.ERROR_MESSAGE);
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage(), "ERREUR", JOptionPane.ERROR_MESSAGE);
    }
    
    }//GEN-LAST:event_registerBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        // TODO add your handling code here:
        int selectedRow = bloodTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a blood record from the table first to update!", "VALIDATION", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (hemoglobintxt.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Hemoglobin level can't be empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (donorbx.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Please select a Donor", "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        double hemoglobin = Double.parseDouble(hemoglobintxt.getText().trim());
        if (hemoglobin <= 0) {
            JOptionPane.showMessageDialog(this, "Hemoglobin level must be greater than 0", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int bloodId = Integer.parseInt(bloodTable.getValueAt(selectedRow, 0).toString());
        
       
        Donor selectedDonor = donorList.get(donorbx.getSelectedIndex() - 1);

      
        BloodDetails bloodObj = new BloodDetails();
        bloodObj.setBloodId(bloodId); 
        bloodObj.setBloodType(EBloodType.valueOf(bloodgroupbx.getSelectedItem().toString()));
        bloodObj.setHemoglobinLevel(hemoglobin);
        bloodObj.setHivNegative(hivbx.getSelectedItem().toString().equals("YES"));
        bloodObj.setHepatitisNegative(hepatitisbx.getSelectedItem().toString().equals("YES"));
        bloodObj.setLastTestDate(new Date());
        bloodObj.setDonor(selectedDonor);

        
        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
        BloodService service = (BloodService) theRegistry.lookup("Blood-Service");

        service.updateBloodDetailsRecord(bloodObj);

        JOptionPane.showMessageDialog(this, "Blood Details UPDATED !", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
        refreshTable();
        clearBtnActionPerformed(null);

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Hemoglobin must be a decimal number (ex: 13.5)", "VALIDATION", JOptionPane.ERROR_MESSAGE);
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage(), "ERREUR", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        // TODO add your handling code here:
        int selectedRow = bloodTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a blood record from the table first!", "VALIDATION", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    
    int bloodId = Integer.parseInt(bloodTable.getValueAt(selectedRow, 0).toString());
    String bloodType = bloodTable.getValueAt(selectedRow, 1).toString();
    String donorId = bloodTable.getValueAt(selectedRow, 6).toString();
    
    int confirmation = JOptionPane.showConfirmDialog(this, 
        "Are you sure you want to delete this blood record?\nID: " + bloodId + " | Type: " + bloodType + " | Donor: " + donorId, 
        "CONFIRMATION", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
    if (confirmation == JOptionPane.YES_OPTION) {
        try {
            BloodDetails bloodObj = new BloodDetails();
            bloodObj.setBloodId(bloodId);
            
            Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
            BloodService service = (BloodService) theRegistry.lookup("Blood-Service");
            
            BloodDetails deletedObj = service.deleteBloodDetailsRecord(bloodObj);
            
            if (deletedObj != null) {
                JOptionPane.showMessageDialog(this, "Blood record DELETED successfully!", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
                clearBtnActionPerformed(null);
            } else {
                JOptionPane.showMessageDialog(this, "Could not delete. The record might not exist or has active database constraints.", "ERROR", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error during deletion: " + ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchBtnActionPerformed

    private void viewBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewBtnActionPerformed
        // TODO add your handling code here:
        try {
    refreshTable();
} catch (Exception e) {
    e.printStackTrace();
}
    }//GEN-LAST:event_viewBtnActionPerformed

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
        // TODO add your handling code here:
    hemoglobintxt.setText("");
    bloodgroupbx.setSelectedIndex(0);
    hivbx.setSelectedIndex(0);
    hepatitisbx.setSelectedIndex(0);
    donorbx.setSelectedIndex(0);
    }//GEN-LAST:event_clearBtnActionPerformed

    private void hemoglobintxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hemoglobintxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hemoglobintxtActionPerformed

    private void hepatitisbxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hepatitisbxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hepatitisbxActionPerformed

    private void donorbxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_donorbxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_donorbxActionPerformed

    private void exportCsvBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportCsvBtnActionPerformed
        // TODO add your handling code here:
        Exportation.exportCSV(bloodTable, "BloodDetails_" + new java.util.Date().getTime());
    }//GEN-LAST:event_exportCsvBtnActionPerformed

    private void exportExcelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportExcelBtnActionPerformed
        // TODO add your handling code here:
        Exportation.exportExcel(bloodTable, "BloodDetails", "BloodDetails_" + new java.util.Date().getTime());
    }//GEN-LAST:event_exportExcelBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bloodTable;
    private javax.swing.JComboBox<String> bloodgroupbx;
    private javax.swing.JButton clearBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JComboBox<String> donorbx;
    private javax.swing.JButton exportCsvBtn;
    private javax.swing.JButton exportExcelBtn;
    private javax.swing.JTextField hemoglobintxt;
    private javax.swing.JComboBox<String> hepatitisbx;
    private javax.swing.JComboBox<String> hivbx;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JButton registerBtn;
    private javax.swing.JButton searchBtn;
    private javax.swing.JButton updateBtn;
    private javax.swing.JButton viewBtn;
    // End of variables declaration//GEN-END:variables
}
