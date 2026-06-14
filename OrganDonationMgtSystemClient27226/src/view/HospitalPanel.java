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
import java.util.Date;
import static java.util.Collections.list;
import java.util.List;
import java.util.Objects;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.EBloodType;
import model.EOrganType;
import model.EUrgencyLevel;
import model.Hospital;
import service.HospitalService;
import util.Exportation;


/**
 *
 * @author PC
 */
public class HospitalPanel extends javax.swing.JPanel {

    /**
     * Creates new form patientframe
     */
    private DefaultTableModel tableModel = new DefaultTableModel();
    
    
    public void refreshTable() throws RemoteException {
        System.out.println("refreshTable called");
        try {
            Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
            HospitalService service = (HospitalService) theRegistry.lookup("Hospital-service");
            List<Hospital> hospitals = service.findAllHospitalRecord();

            DefaultTableModel model = (DefaultTableModel) patientTable.getModel();
            model.setRowCount(0);      // vider les lignes
            model.setColumnCount(0);   // vider les colonnes

            // Recréer les colonnes
            model.addColumn("Hospital ID");
            model.addColumn("NAME");
            model.addColumn("ADDRESS");
            model.addColumn("PHONE");
            model.addColumn("EMAIL");
            model.addColumn("CODE POSTAL");
            model.addColumn("CITY");
            

            for (Hospital h: hospitals) {
                Object[] row = {
                    h.getHospitalId(),
                    h.getHospitalName(),
                    h.getAddress(),
                    h.getH_phone(),
                    h.getEmail(),
                    h.getCodePostal(),
                    h.getCity()
                };
                model.addRow(row);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement : " + ex.getMessage());
        }
    }
    
    
    public HospitalPanel() throws RemoteException {
        initComponents();
         refreshTable();
         
         
patientTable.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        int row = patientTable.getSelectedRow();
        if (row != -1) {
            // Remplir les champs avec les données de la ligne
            hospitalIdtxt.setText(patientTable.getValueAt(row, 0).toString());
            hospitaltxt.setText(patientTable.getValueAt(row, 1).toString());
            addresstxt1.setText(patientTable.getValueAt(row, 2).toString());
            phoneNumbertxt1.setText(patientTable.getValueAt(row, 3).toString());
            emailtxt1.setText(patientTable.getValueAt(row, 4).toString());
            postalcodetxt.setText(patientTable.getValueAt(row, 5).toString());
            // Sélectionner la ville dans le combobox
            String city = patientTable.getValueAt(row, 6).toString();
            citybx.setSelectedItem(city);
            // Désactiver le champ ID (ne peut pas changer la PK)
            hospitalIdtxt.setEditable(false);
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
patientTable.setBackground(new java.awt.Color(15, 25, 50));
patientTable.setForeground(new java.awt.Color(200, 220, 255));
patientTable.setGridColor(new java.awt.Color(40, 70, 120));
patientTable.setRowHeight(32);
patientTable.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
patientTable.setSelectionBackground(new java.awt.Color(0, 150, 100));
patientTable.setSelectionForeground(new java.awt.Color(255, 255, 255));
patientTable.getTableHeader().setBackground(new java.awt.Color(0, 80, 140));
patientTable.getTableHeader().setForeground(new java.awt.Color(0, 153, 153));
patientTable.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
patientTable.setShowVerticalLines(true);
patientTable.setShowHorizontalLines(true);
patientTable.setIntercellSpacing(new java.awt.Dimension(1, 1));
jScrollPane1.getViewport().setBackground(new java.awt.Color(15, 25, 50));
patientTable.setFillsViewportHeight(true);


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
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        hospitalIdtxt = new javax.swing.JTextField();
        hospitaltxt = new javax.swing.JTextField();
        postalcodetxt = new javax.swing.JTextField();
        citybx = new javax.swing.JComboBox<>();
        registerBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        viewBtn = new javax.swing.JButton();
        searchBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        addresstxt1 = new javax.swing.JTextField();
        phoneNumbertxt1 = new javax.swing.JTextField();
        emailtxt1 = new javax.swing.JTextField();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        patientTable = new javax.swing.JTable();

        setBackground(new java.awt.Color(12, 24, 37));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(8, 15, 26));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(79, 195, 247));
        jLabel1.setText("Hospital Registry");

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
                .addComponent(exportExcelBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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
        jLabel4.setText("Hospital Information");
        jPanel5.add(jLabel4);
        jLabel4.setBounds(10, 10, 240, 32);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(96, 128, 160));
        jLabel2.setText("CITY");
        jPanel5.add(jLabel2);
        jLabel2.setBounds(20, 560, 150, 20);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(96, 128, 160));
        jLabel3.setText("HOSPITAL ID");
        jPanel5.add(jLabel3);
        jLabel3.setBounds(20, 50, 150, 20);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(96, 128, 160));
        jLabel5.setText("HOSPITAL NAME");
        jPanel5.add(jLabel5);
        jLabel5.setBounds(20, 140, 150, 20);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(96, 128, 160));
        jLabel6.setText("ADDRESS");
        jPanel5.add(jLabel6);
        jLabel6.setBounds(20, 210, 150, 20);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(96, 128, 160));
        jLabel7.setText("PHONE NUMBER");
        jPanel5.add(jLabel7);
        jLabel7.setBounds(20, 290, 150, 20);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(96, 128, 160));
        jLabel8.setText("EMAIL");
        jPanel5.add(jLabel8);
        jLabel8.setBounds(20, 380, 150, 20);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(96, 128, 160));
        jLabel9.setText("POSTAL CODE");
        jPanel5.add(jLabel9);
        jLabel9.setBounds(20, 470, 150, 20);

        hospitalIdtxt.setBackground(new java.awt.Color(30, 41, 72));
        hospitalIdtxt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        hospitalIdtxt.setForeground(new java.awt.Color(220, 230, 255));
        jPanel5.add(hospitalIdtxt);
        hospitalIdtxt.setBounds(20, 90, 210, 31);

        hospitaltxt.setBackground(new java.awt.Color(30, 41, 72));
        hospitaltxt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        hospitaltxt.setForeground(new java.awt.Color(220, 230, 255));
        hospitaltxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hospitaltxtActionPerformed(evt);
            }
        });
        jPanel5.add(hospitaltxt);
        hospitaltxt.setBounds(20, 170, 210, 31);

        postalcodetxt.setBackground(new java.awt.Color(30, 41, 72));
        postalcodetxt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        postalcodetxt.setForeground(new java.awt.Color(220, 230, 255));
        postalcodetxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                postalcodetxtActionPerformed(evt);
            }
        });
        jPanel5.add(postalcodetxt);
        postalcodetxt.setBounds(20, 510, 210, 31);

        citybx.setBackground(new java.awt.Color(30, 41, 72));
        citybx.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        citybx.setForeground(new java.awt.Color(220, 230, 255));
        citybx.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "KIGALI", "BUTARE", "MUHANGA", "NYANGA" }));
        jPanel5.add(citybx);
        citybx.setBounds(20, 590, 210, 31);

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

        addresstxt1.setBackground(new java.awt.Color(30, 41, 72));
        addresstxt1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        addresstxt1.setForeground(new java.awt.Color(220, 230, 255));
        addresstxt1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addresstxt1ActionPerformed(evt);
            }
        });
        jPanel5.add(addresstxt1);
        addresstxt1.setBounds(20, 250, 210, 31);

        phoneNumbertxt1.setBackground(new java.awt.Color(30, 41, 72));
        phoneNumbertxt1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        phoneNumbertxt1.setForeground(new java.awt.Color(220, 230, 255));
        phoneNumbertxt1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                phoneNumbertxt1ActionPerformed(evt);
            }
        });
        jPanel5.add(phoneNumbertxt1);
        phoneNumbertxt1.setBounds(20, 330, 210, 31);

        emailtxt1.setBackground(new java.awt.Color(30, 41, 72));
        emailtxt1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        emailtxt1.setForeground(new java.awt.Color(220, 230, 255));
        emailtxt1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailtxt1ActionPerformed(evt);
            }
        });
        jPanel5.add(emailtxt1);
        emailtxt1.setBounds(20, 410, 210, 31);

        jSplitPane1.setLeftComponent(jPanel5);

        jPanel6.setBackground(new java.awt.Color(12, 24, 37));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jScrollPane2.setBackground(new java.awt.Color(0, 0, 153));

        patientTable.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        patientTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "HOSPITAL ID", "HOSPITAL NAME", "ADDRESS", "PHONE NUMBER", "EMAIL", "POSTAL CODE", "CITY"
            }
        ));
        jScrollPane2.setViewportView(patientTable);

        jPanel6.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jSplitPane1.setRightComponent(jPanel6);

        jPanel3.add(jSplitPane1, java.awt.BorderLayout.CENTER);

        add(jPanel3, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void postalcodetxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_postalcodetxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_postalcodetxtActionPerformed

    private void registerBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerBtnActionPerformed
        // TODO add your handling code here:
        if (hospitalIdtxt.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hospital ID can't be empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!hospitalIdtxt.getText().matches("HOD-[0-9]{4}")) {
            JOptionPane.showMessageDialog(this, "hospital ID must have format HOD-####", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (hospitaltxt.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "hospital name can't be empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (postalcodetxt.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "code postal can't be empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(emailtxt1.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"Email can't be Empty","VALIDATION",JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(phoneNumbertxt1.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"phone number can't be Empty","VALIDATION",JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(addresstxt1.getText().trim().isEmpty()){
             JOptionPane.showMessageDialog(this,"address can't be Empty","VALIDATION",JOptionPane.ERROR_MESSAGE);
             return;
        }
        
        if(!emailtxt1.getText().matches("^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")){
            JOptionPane.showMessageDialog(this,"invalid email","VALIDATION",JOptionPane.ERROR_MESSAGE);  
            return;
        }
       if(!phoneNumbertxt1.getText().trim().matches("[0-9]{10}$")){
            JOptionPane.showMessageDialog(this,"phone number must have only number and 10 digits","VALIDATION",JOptionPane.ERROR_MESSAGE);
            return;
        }
       if(!addresstxt1.getText().matches("^[a-zA-Z0 .,-]+$")){
            JOptionPane.showMessageDialog(this,"Address muust have only letter","VALIDATION",JOptionPane.ERROR_MESSAGE);
            return;
        }
        else{
             try {

    Hospital hospitalObj = new Hospital();
    hospitalObj.setHospitalId(hospitalIdtxt.getText().trim());
    hospitalObj.setHospitalName(hospitaltxt.getText().trim());
    hospitalObj.setAddress(addresstxt1.getText().trim());
    hospitalObj.setH_phone(phoneNumbertxt1.getText().trim());
    hospitalObj.setCity(citybx.getSelectedItem().toString());
    hospitalObj.setCodePostal(postalcodetxt.getText().trim());
    hospitalObj.setEmail(emailtxt1.getText().trim());
    

    Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
    HospitalService service = (HospitalService) theRegistry.lookup("Hospital-service");

    service.registerHospitalRecord(hospitalObj); // ← pas besoin de récupérer savedObj

    JOptionPane.showMessageDialog(this, "Hospital RECORDED !", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
    refreshTable();

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "---------", "VALIDATION", JOptionPane.ERROR_MESSAGE);
} catch (Exception ex) {
    ex.printStackTrace();
    JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage(), "ERREUR", JOptionPane.ERROR_MESSAGE);
}  
        }
    
    }//GEN-LAST:event_registerBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        // TODO add your handling code here:
        if (hospitalIdtxt.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, 
            "Please select a hospital from the table first!", 
            "VALIDATION", JOptionPane.WARNING_MESSAGE);
        return;
    }
    try {
        Hospital hospitalObj = new Hospital();
        hospitalObj.setHospitalId(hospitalIdtxt.getText().trim());
        hospitalObj.setHospitalName(hospitaltxt.getText().trim());
        hospitalObj.setAddress(addresstxt1.getText().trim());
        hospitalObj.setH_phone(phoneNumbertxt1.getText().trim());
        hospitalObj.setEmail(emailtxt1.getText().trim());
        hospitalObj.setCodePostal(postalcodetxt.getText().trim());
        hospitalObj.setCity(citybx.getSelectedItem().toString());

        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
        HospitalService service = (HospitalService) theRegistry.lookup("Hospital-service");
        service.updateHospitalRecord(hospitalObj);

        JOptionPane.showMessageDialog(this, "Hospital UPDATED !", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
        refreshTable();
        hospitalIdtxt.setEditable(true);
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage(), "ERREUR", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        // TODO add your handling code here:
    int selectedRow = patientTable.getSelectedRow();
    
    // 1. Vérifier si une ligne est sélectionnée
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a hospital from the table first!", "VALIDATION", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    // 2. Récupérer l'ID de l'hôpital sélectionné (première colonne)
    String hospitalId = patientTable.getValueAt(selectedRow, 0).toString();
    String hospitalName = patientTable.getValueAt(selectedRow, 1).toString();
    
    // 3. Demander une confirmation à l'utilisateur
    int confirmation = JOptionPane.showConfirmDialog(this, 
        "Are you sure you want to delete the hospital: " + hospitalName + " (" + hospitalId + ")?", 
        "CONFIRMATION", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
    if (confirmation == JOptionPane.YES_OPTION) {
        try {
            // 4. Instancier l'objet Hospital avec l'ID récupéré
            Hospital hospitalObj = new Hospital();
            hospitalObj.setHospitalId(hospitalId);
            
            // 5. Connexion au registre RMI (Même configuration que ton refreshTable)
            Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
            HospitalService service = (HospitalService) theRegistry.lookup("Hospital-service");
            
            // 6. Appel de la méthode de suppression
            Hospital deletedObj = service.deleteHospitalRecord(hospitalObj);
            
            if (deletedObj != null) {
                JOptionPane.showMessageDialog(this, "Hospital DELETED successfully!", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
                
                // 7. Rafraîchir le tableau et vider les champs texte
                refreshTable();
                clearBtnActionPerformed(null); 
                hospitalIdtxt.setEditable(true); // Réactiver l'édition de la PK si besoin
            } else {
                JOptionPane.showMessageDialog(this, "Could not delete. Hospital might not exist or has active constraints.", "ERROR", JOptionPane.ERROR_MESSAGE);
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
         hospitalIdtxt.setText("");
    hospitaltxt.setText("");
    addresstxt1.setText("");
    phoneNumbertxt1.setText("");
    emailtxt1.setText("");
    postalcodetxt.setText("");
    citybx.setSelectedIndex(0);
    }//GEN-LAST:event_clearBtnActionPerformed

    private void addresstxt1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addresstxt1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_addresstxt1ActionPerformed

    private void phoneNumbertxt1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_phoneNumbertxt1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_phoneNumbertxt1ActionPerformed

    private void emailtxt1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailtxt1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailtxt1ActionPerformed

    private void hospitaltxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hospitaltxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hospitaltxtActionPerformed

    private void exportExcelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportExcelBtnActionPerformed
        // TODO add your handling code here:
         Exportation.exportExcel(patientTable, "Hospitals", "Hospitals_" + new java.util.Date().getTime());
    }//GEN-LAST:event_exportExcelBtnActionPerformed

    private void exportCsvBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportCsvBtnActionPerformed
        // TODO add your handling code here:
        Exportation.exportCSV(patientTable, "Hospitals_" + new java.util.Date().getTime());
    }//GEN-LAST:event_exportCsvBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField addresstxt1;
    private javax.swing.JComboBox<String> citybx;
    private javax.swing.JButton clearBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JTextField emailtxt1;
    private javax.swing.JButton exportCsvBtn;
    private javax.swing.JButton exportExcelBtn;
    private javax.swing.JTextField hospitalIdtxt;
    private javax.swing.JTextField hospitaltxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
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
    private javax.swing.JTable patientTable;
    private javax.swing.JTextField phoneNumbertxt1;
    private javax.swing.JTextField postalcodetxt;
    private javax.swing.JButton registerBtn;
    private javax.swing.JButton searchBtn;
    private javax.swing.JButton updateBtn;
    private javax.swing.JButton viewBtn;
    // End of variables declaration//GEN-END:variables
}
