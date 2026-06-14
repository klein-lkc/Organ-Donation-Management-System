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
import model.Donor;
import model.EBloodType;
import model.EOrganType;
import model.EUrgencyLevel;
import model.Hospital;
import model.MatchTest;
import model.Patient;
import service.DonorService;
import service.HospitalService;
import service.MatchTestService;
import service.PatientService;
import util.Exportation;


/**
 *
 * @author PC
 */
public class MatchTestPanel extends javax.swing.JPanel {

    /**
     * Creates new form patientframe
     */
    private DefaultTableModel tableModel = new DefaultTableModel();
    
    private List<Donor> donorList = new ArrayList<>();
private List<Patient> patientList = new ArrayList<>();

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

private void loadPatients() {
    try {
        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
        PatientService service = (PatientService) theRegistry.lookup("Patient-service");
        patientList = service.findAllPatientRecord();
        patientbx.removeAllItems();
        patientbx.addItem("-- Select Patient --");
        for (Patient p : patientList) {
            patientbx.addItem(p.getPatientID() + " - " + p.getP_fullName());
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
}
    
    public void refreshTable() throws RemoteException {
        System.out.println("refreshTable called");
       try {
        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
        MatchTestService service = (MatchTestService) theRegistry.lookup("MatchTest-service");
        List<MatchTest> tests = service.findAllMatchTestRecord();

        DefaultTableModel model = (DefaultTableModel) matchTable.getModel();
        model.setRowCount(0);
        model.setColumnCount(0);

        model.addColumn("Test ID");
        model.addColumn("DATE");
        model.addColumn("DONOR");
        model.addColumn("PATIENT");
        model.addColumn("BLOOD COMPAT.");
        model.addColumn("TISSUE COMPAT.");
        model.addColumn("SCORE");
        model.addColumn("RESULT");
        model.addColumn("NOTES");

        for (MatchTest t : tests) {
            Object[] row = {
                t.getTestId(),
                t.getTestdate(),
                t.getDonor()   != null ? t.getDonor().getDonorId()     : "N/A",
                t.getPatient() != null ? t.getPatient().getPatientID() : "N/A",
                t.isBloodCompatible()   ? "YES" : "NO",
                t.isTissueCompatible()  ? "YES" : "NO",
                t.getCompatibilityScore() + "%",
                t.getResult(),
                t.getM_notes()
            };
            model.addRow(row);
        }

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Erreur chargement : " + ex.getMessage());
    }
    }
    
    
    public MatchTestPanel() throws RemoteException {
        initComponents();
         loadDonors();    
         loadPatients();
         refreshTable();
         
         matchTable.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        int row = matchTable.getSelectedRow();
        if (row != -1) {
            // 1. Récupérer les identifiants textuels stockés dans la table (ex: "1" ou "N/A")
            String donorIdStr   = matchTable.getValueAt(row, 2).toString();
            String patientIdStr = matchTable.getValueAt(row, 3).toString();
            
            // 2. Sélectionner le bon donneur dans le donorbx
            if (donorIdStr.equals("N/A")) {
                donorbx.setSelectedIndex(0);
            } else {
                for (int i = 1; i < donorbx.getItemCount(); i++) {
                    if (donorbx.getItemAt(i).toString().startsWith(donorIdStr + " -")) {
                        donorbx.setSelectedIndex(i);
                        break;
                    }
                }
            }
            
            // 3. Sélectionner le bon patient dans le patientbx
            if (patientIdStr.equals("N/A")) {
                patientbx.setSelectedIndex(0);
            } else {
                for (int i = 1; i < patientbx.getItemCount(); i++) {
                    if (patientbx.getItemAt(i).toString().startsWith(patientIdStr + " -")) {
                        patientbx.setSelectedIndex(i);
                        break;
                    }
                }
            }
            
            // 4. Charger les notes (colonne index 8)
            Object notesObj = matchTable.getValueAt(row, 8);
            notestxt.setText(notesObj != null ? notesObj.toString() : "");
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
matchTable.setBackground(new java.awt.Color(15, 25, 50));
matchTable.setForeground(new java.awt.Color(200, 220, 255));
matchTable.setGridColor(new java.awt.Color(40, 70, 120));
matchTable.setRowHeight(32);
matchTable.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
matchTable.setSelectionBackground(new java.awt.Color(0, 150, 100));
matchTable.setSelectionForeground(new java.awt.Color(255, 255, 255));
matchTable.getTableHeader().setBackground(new java.awt.Color(0, 80, 140));
matchTable.getTableHeader().setForeground(new java.awt.Color(0, 153, 153));
matchTable.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
matchTable.setShowVerticalLines(true);
matchTable.setShowHorizontalLines(true);
matchTable.setIntercellSpacing(new java.awt.Dimension(1, 1));
jScrollPane1.getViewport().setBackground(new java.awt.Color(15, 25, 50));
matchTable.setFillsViewportHeight(true);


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
        jLabel2 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        notestxt = new javax.swing.JTextField();
        patientbx = new javax.swing.JComboBox<>();
        registerBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        viewBtn = new javax.swing.JButton();
        searchBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        donorbx = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        matchTable = new javax.swing.JTable();

        setBackground(new java.awt.Color(12, 24, 37));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(8, 15, 26));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(79, 195, 247));
        jLabel1.setText("Matching test ");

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
                .addComponent(exportExcelBtn)
                .addGap(18, 18, 18))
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
        jLabel4.setText("Matchtest Info");
        jPanel5.add(jLabel4);
        jLabel4.setBounds(10, 10, 240, 32);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(96, 128, 160));
        jLabel2.setText("PATIENT ");
        jPanel5.add(jLabel2);
        jLabel2.setBounds(30, 180, 150, 20);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(96, 128, 160));
        jLabel9.setText("NOTES");
        jPanel5.add(jLabel9);
        jLabel9.setBounds(30, 320, 150, 20);

        notestxt.setBackground(new java.awt.Color(30, 41, 72));
        notestxt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        notestxt.setForeground(new java.awt.Color(220, 230, 255));
        notestxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                notestxtActionPerformed(evt);
            }
        });
        jPanel5.add(notestxt);
        notestxt.setBounds(30, 360, 210, 31);

        patientbx.setBackground(new java.awt.Color(30, 41, 72));
        patientbx.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        patientbx.setForeground(new java.awt.Color(220, 230, 255));
        jPanel5.add(patientbx);
        patientbx.setBounds(30, 230, 210, 31);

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

        donorbx.setBackground(new java.awt.Color(30, 41, 72));
        donorbx.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        donorbx.setForeground(new java.awt.Color(220, 230, 255));
        jPanel5.add(donorbx);
        donorbx.setBounds(30, 110, 210, 31);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(96, 128, 160));
        jLabel3.setText("DONOR");
        jPanel5.add(jLabel3);
        jLabel3.setBounds(30, 70, 150, 20);

        jSplitPane1.setLeftComponent(jPanel5);

        jPanel6.setBackground(new java.awt.Color(12, 24, 37));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jScrollPane2.setBackground(new java.awt.Color(0, 0, 153));

        matchTable.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        matchTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Test ID", "DATE", "DONOR", "PATIENT", "BLOOD COMPATIBLE", "TISSUE COMPATIBLE", "SCORE", "RESULT", "NOTES"
            }
        ));
        jScrollPane2.setViewportView(matchTable);

        jPanel6.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jSplitPane1.setRightComponent(jPanel6);

        jPanel3.add(jSplitPane1, java.awt.BorderLayout.CENTER);

        add(jPanel3, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void notestxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_notestxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_notestxtActionPerformed

    private void registerBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerBtnActionPerformed
        // TODO add your handling code here:
       if (donorbx.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Please select a Donor", 
            "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (patientbx.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Please select a Patient", 
            "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
    
        Donor selectedDonor     = donorList.get(donorbx.getSelectedIndex() - 1);
        Patient selectedPatient = patientList.get(patientbx.getSelectedIndex() - 1);

        // create a match test 
        MatchTest matchObj = new MatchTest();
        matchObj.setDonor(selectedDonor);
        matchObj.setPatient(selectedPatient);
        matchObj.setM_notes(notestxt.getText().trim());

        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
        MatchTestService service = (MatchTestService) theRegistry.lookup("MatchTest-service");

        service.registerMatchTestRecord(matchObj);

        // displays detailled result
        JOptionPane.showMessageDialog(this,
            "MatchTest RECORDED !\n\n" +
            "Donor   : " + selectedDonor.getDonorId() 
                         + " (" + selectedDonor.getD_bloodGroup() + ")\n" +
            "Patient : " + selectedPatient.getPatientID() 
                         + " (" + selectedPatient.getP_bloodGroup() + ")\n\n" +
            "The compatibility score was calculated automatically.\n" +
            "Consult the table to see the result..",
            "SUCCESS", JOptionPane.INFORMATION_MESSAGE);

        refreshTable();
        

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error : " + ex.getMessage(), 
            "ERREUR", JOptionPane.ERROR_MESSAGE);
    }
    
    }//GEN-LAST:event_registerBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        // TODO add your handling code here:
        int selectedRow = matchTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a match test from the table to update!", "VALIDATION", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (donorbx.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Please select a Donor", "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (patientbx.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Please select a Patient", "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        // 1. Récupérer l'ID auto-généré (colonne 0) de la ligne sélectionnée
        int testId = Integer.parseInt(matchTable.getValueAt(selectedRow, 0).toString());
        
        // 2. Récupérer les entités sélectionnées dans les listes locales
        Donor selectedDonor     = donorList.get(donorbx.getSelectedIndex() - 1);
        Patient selectedPatient = patientList.get(patientbx.getSelectedIndex() - 1);

        // 3. Initialiser l'objet avec son ID existant
        MatchTest matchObj = new MatchTest();
        matchObj.setTestId(testId); 
        matchObj.setDonor(selectedDonor);
        matchObj.setPatient(selectedPatient);
        matchObj.setM_notes(notestxt.getText().trim());
        matchObj.setTestdate(new Date()); 

        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
        MatchTestService service = (MatchTestService) theRegistry.lookup("MatchTest-service");

        service.updateMatchTestRecord(matchObj);

        JOptionPane.showMessageDialog(this, "Match Test UPDATED successfully!", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
        refreshTable();
        clearBtnActionPerformed(null);

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error updating: " + ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
    }
        
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        // TODO add your handling code here:
        int selectedRow = matchTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a match test from the table to delete!", "VALIDATION", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    // Récupérer l'ID depuis la première colonne
    int testId = Integer.parseInt(matchTable.getValueAt(selectedRow, 0).toString());
    
    int confirmation = JOptionPane.showConfirmDialog(this, 
        "Are you sure you want to delete Match Test ID: " + testId + "?", 
        "CONFIRMATION", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
    if (confirmation == JOptionPane.YES_OPTION) {
        try {
            MatchTest matchObj = new MatchTest();
            matchObj.setTestId(testId);
            
            Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
            MatchTestService service = (MatchTestService) theRegistry.lookup("MatchTest-service");
            
            service.deleteMatchTestRecord(matchObj);
            
            JOptionPane.showMessageDialog(this, "Match Test DELETED successfully!", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
            refreshTable();
            clearBtnActionPerformed(null);
            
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
    notestxt.setText("");
    patientbx.setSelectedIndex(0);
    donorbx.setSelectedIndex(0);
    }//GEN-LAST:event_clearBtnActionPerformed

    private void exportExcelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportExcelBtnActionPerformed
        // TODO add your handling code here:
        Exportation.exportExcel(matchTable, "MatchTests", "MatchTests_" + new java.util.Date().getTime());
    }//GEN-LAST:event_exportExcelBtnActionPerformed

    private void exportCsvBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportCsvBtnActionPerformed
        // TODO add your handling code here:
         Exportation.exportCSV(matchTable, "MatchTests_" + new java.util.Date().getTime());
    }//GEN-LAST:event_exportCsvBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton clearBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JComboBox<String> donorbx;
    private javax.swing.JButton exportCsvBtn;
    private javax.swing.JButton exportExcelBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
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
    private javax.swing.JTable matchTable;
    private javax.swing.JTextField notestxt;
    private javax.swing.JComboBox<String> patientbx;
    private javax.swing.JButton registerBtn;
    private javax.swing.JButton searchBtn;
    private javax.swing.JButton updateBtn;
    private javax.swing.JButton viewBtn;
    // End of variables declaration//GEN-END:variables
}
