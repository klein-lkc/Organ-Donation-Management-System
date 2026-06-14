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
import model.Donor;
import service.DonorService;
import util.Exportation;


/**
 *
 * @author PC
 */
public class DonorPanel extends javax.swing.JPanel {

    /**
     * Creates new form patientframe
     */
    private DefaultTableModel tableModel = new DefaultTableModel();
    
    
    public void refreshTable() throws RemoteException {
        System.out.println("refreshTable called");
        try {
            Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
            DonorService service = (DonorService) theRegistry.lookup("Donor-service");
            List<Donor> donors = service.findAllDonorRecords();

            DefaultTableModel model = (DefaultTableModel) donorTable.getModel();
            model.setRowCount(0);      // vider les lignes
            model.setColumnCount(0);   // vider les colonnes

            // Recréer les colonnes
            model.addColumn("Donor ID");
            model.addColumn("DONOR NAME");
            model.addColumn("AGE");
            model.addColumn("EMAIL");
            model.addColumn("BLOOD GROUP");
            model.addColumn("MEDICAL APT");
            model.addColumn("REGISTRATION DATE");
            

            for (Donor d: donors) {
                Object[] row = {
                    d.getDonorId(),
                    d.getD_fullName(),
                    d.getAge(),
                    d.getEmail(),
                    d.getD_bloodGroup(),
                    d.isMedicallApt()? "YES": "NO",
                    d.getD_registrationDate()
                };
                model.addRow(row);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement : " + ex.getMessage());
        }
    }
    
    
    public DonorPanel() throws RemoteException {
        initComponents();
         refreshTable();
         
         donorTable.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        int row = donorTable.getSelectedRow();
        if (row != -1) {
            // Remplir les champs textes
            donorIdtxt.setText(donorTable.getValueAt(row, 0).toString());
            donorNametxt.setText(donorTable.getValueAt(row, 1).toString());
            agetxt.setText(donorTable.getValueAt(row, 2).toString());
            emailtxt.setText(donorTable.getValueAt(row, 3).toString());
            
            // Sélectionner l'Enum dans le JComboBox (Blood Group)
            String bloodGroup = donorTable.getValueAt(row, 4).toString();
            bloodgroupbx.setSelectedItem(bloodGroup);
            
            // Gérer le JComboBox de l'aptitude médicale (YES / NO)
            String medicalApt = donorTable.getValueAt(row, 5).toString();
            // Si la valeur est un booléen (true/false) dans ton tableau :
            if (medicalApt.equalsIgnoreCase("true") || medicalApt.equalsIgnoreCase("YES")) {
                medicalAptbx.setSelectedItem("YES");
            } else {
                medicalAptbx.setSelectedItem("NO");
            }
            
            // Désactiver le champ ID (Clé Primaire non modifiable)
            donorIdtxt.setEditable(false);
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
donorTable.setBackground(new java.awt.Color(15, 25, 50));
donorTable.setForeground(new java.awt.Color(200, 220, 255));
donorTable.setGridColor(new java.awt.Color(40, 70, 120));
donorTable.setRowHeight(32);
donorTable.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
donorTable.setSelectionBackground(new java.awt.Color(0, 150, 100));
donorTable.setSelectionForeground(new java.awt.Color(255, 255, 255));
donorTable.getTableHeader().setBackground(new java.awt.Color(0, 80, 140));
donorTable.getTableHeader().setForeground(new java.awt.Color(0, 153, 153));
donorTable.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
donorTable.setShowVerticalLines(true);
donorTable.setShowHorizontalLines(true);
donorTable.setIntercellSpacing(new java.awt.Dimension(1, 1));
jScrollPane1.getViewport().setBackground(new java.awt.Color(15, 25, 50));
donorTable.setFillsViewportHeight(true);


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
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        donorIdtxt = new javax.swing.JTextField();
        donorNametxt = new javax.swing.JTextField();
        medicalAptbx = new javax.swing.JComboBox<>();
        registerBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        viewBtn = new javax.swing.JButton();
        searchBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        agetxt = new javax.swing.JTextField();
        emailtxt = new javax.swing.JTextField();
        bloodgroupbx = new javax.swing.JComboBox<>();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        donorTable = new javax.swing.JTable();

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
                .addGap(39, 39, 39)
                .addComponent(exportCsvBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 65, Short.MAX_VALUE)
                .addComponent(exportExcelBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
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
        jLabel4.setText("Donor Information");
        jPanel5.add(jLabel4);
        jLabel4.setBounds(16, 5, 218, 32);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(96, 128, 160));
        jLabel3.setText("DONOR ID");
        jPanel5.add(jLabel3);
        jLabel3.setBounds(20, 50, 150, 20);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(96, 128, 160));
        jLabel5.setText("DONOR NAME");
        jPanel5.add(jLabel5);
        jLabel5.setBounds(20, 140, 150, 20);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(96, 128, 160));
        jLabel6.setText("AGE ");
        jPanel5.add(jLabel6);
        jLabel6.setBounds(20, 210, 150, 20);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(96, 128, 160));
        jLabel7.setText("EMAIL");
        jPanel5.add(jLabel7);
        jLabel7.setBounds(20, 290, 150, 20);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(96, 128, 160));
        jLabel8.setText("BLOOD GROUP");
        jPanel5.add(jLabel8);
        jLabel8.setBounds(20, 380, 150, 20);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(96, 128, 160));
        jLabel9.setText("MEDICAL APT");
        jPanel5.add(jLabel9);
        jLabel9.setBounds(20, 470, 150, 20);

        donorIdtxt.setBackground(new java.awt.Color(30, 41, 72));
        donorIdtxt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        donorIdtxt.setForeground(new java.awt.Color(220, 230, 255));
        jPanel5.add(donorIdtxt);
        donorIdtxt.setBounds(20, 90, 210, 31);

        donorNametxt.setBackground(new java.awt.Color(30, 41, 72));
        donorNametxt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        donorNametxt.setForeground(new java.awt.Color(220, 230, 255));
        donorNametxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                donorNametxtActionPerformed(evt);
            }
        });
        jPanel5.add(donorNametxt);
        donorNametxt.setBounds(20, 170, 210, 31);

        medicalAptbx.setBackground(new java.awt.Color(30, 41, 72));
        medicalAptbx.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        medicalAptbx.setForeground(new java.awt.Color(220, 230, 255));
        medicalAptbx.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "YES", "NO" }));
        jPanel5.add(medicalAptbx);
        medicalAptbx.setBounds(20, 510, 210, 31);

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

        agetxt.setBackground(new java.awt.Color(30, 41, 72));
        agetxt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        agetxt.setForeground(new java.awt.Color(220, 230, 255));
        agetxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agetxtActionPerformed(evt);
            }
        });
        jPanel5.add(agetxt);
        agetxt.setBounds(20, 250, 210, 31);

        emailtxt.setBackground(new java.awt.Color(30, 41, 72));
        emailtxt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        emailtxt.setForeground(new java.awt.Color(220, 230, 255));
        emailtxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailtxtActionPerformed(evt);
            }
        });
        jPanel5.add(emailtxt);
        emailtxt.setBounds(20, 330, 210, 31);

        bloodgroupbx.setBackground(new java.awt.Color(30, 41, 72));
        bloodgroupbx.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        bloodgroupbx.setForeground(new java.awt.Color(220, 230, 255));
        bloodgroupbx.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A_POSITIVE", "A_NEGATIVE", "B_POSITIVE", "B_NEGATIVE", "AB_POSITIVE", "AB_NEGATIVE", "O_POSITIVE", "O_NEGATIVE" }));
        jPanel5.add(bloodgroupbx);
        bloodgroupbx.setBounds(20, 420, 210, 31);

        jSplitPane1.setLeftComponent(jPanel5);

        jPanel6.setBackground(new java.awt.Color(12, 24, 37));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jScrollPane2.setBackground(new java.awt.Color(0, 0, 153));

        donorTable.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        donorTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "DONOR ID", "DONOR NAME", "AGE", "EMAIL", "Blood Group", "Medical APT", "Registration Date"
            }
        ));
        jScrollPane2.setViewportView(donorTable);

        jPanel6.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jSplitPane1.setRightComponent(jPanel6);

        jPanel3.add(jSplitPane1, java.awt.BorderLayout.CENTER);

        add(jPanel3, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void registerBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerBtnActionPerformed
        // TODO add your handling code here:
        if (donorIdtxt.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Donor ID can't be empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!donorIdtxt.getText().matches("DON-[0-9]{4}")) {
            JOptionPane.showMessageDialog(this, "Donor ID must have format DON-####", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (donorNametxt.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "donor name can't be empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (agetxt.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "age can't be empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if(emailtxt.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"Email can't be Empty","VALIDATION",JOptionPane.ERROR_MESSAGE);
            return;
        }
       if(!emailtxt.getText().trim().matches("^[a-zA-Z0-9._-]+@gmail\\.com$")){
            JOptionPane.showMessageDialog(this,"phone number must have only number and 10 digits","VALIDATION",JOptionPane.ERROR_MESSAGE);
            return;
        }
       int age = Integer.parseInt(agetxt.getText().trim());

        if (age < 18 || age > 65) {
            JOptionPane.showMessageDialog(this, "Donor age must be between 18 and 65", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }
        else{
             try {

    Donor donorObj = new Donor();
    donorObj.setDonorId(donorIdtxt.getText().trim());
    donorObj.setD_fullName(donorNametxt.getText().trim());
    donorObj.setAge(age);
    donorObj.setEmail(emailtxt.getText().trim());
    donorObj.setD_bloodGroup(EBloodType.valueOf(bloodgroupbx.getSelectedItem().toString()));
    donorObj.setMedicallApt(medicalAptbx.getSelectedItem().toString().equals("YES"));
    donorObj.setD_registrationDate(new Date());
    

    Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
    DonorService service = (DonorService) theRegistry.lookup("Donor-service");

    service.registerDonorRecord(donorObj); 

    JOptionPane.showMessageDialog(this, "Donor RECORDED !", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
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
       if (donorIdtxt.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please select a donor from the table first!", "VALIDATION", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (donorNametxt.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "donor name can't be empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (agetxt.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "age can't be empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (emailtxt.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Email can't be Empty", "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!emailtxt.getText().trim().matches("^[a-zA-Z0-9._-]+@gmail\\.com$")) {
        JOptionPane.showMessageDialog(this, "Invalid email format (must be @gmail.com)", "VALIDATION", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        int age = Integer.parseInt(agetxt.getText().trim());
        if (age < 18 || age > 65) {
            JOptionPane.showMessageDialog(this, "Donor age must be between 18 and 65", "VALIDATION", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Donor donorObj = new Donor();
        donorObj.setDonorId(donorIdtxt.getText().trim());
        donorObj.setD_fullName(donorNametxt.getText().trim());
        donorObj.setAge(age);
        donorObj.setEmail(emailtxt.getText().trim());
        donorObj.setD_bloodGroup(EBloodType.valueOf(bloodgroupbx.getSelectedItem().toString()));
        donorObj.setMedicallApt(medicalAptbx.getSelectedItem().toString().equals("YES"));
        donorObj.setD_registrationDate(new Date()); // Conserve la date courante pour la mise à jour

        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
        DonorService service = (DonorService) theRegistry.lookup("Donor-service");

        service.updateDonorRecord(donorObj);

        JOptionPane.showMessageDialog(this, "Donor UPDATED !", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
        refreshTable();
        donorIdtxt.setEditable(true);

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Age must be an integer", "VALIDATION", JOptionPane.ERROR_MESSAGE);
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage(), "ERREUR", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        // TODO add your handling code here:
        int selectedRow = donorTable.getSelectedRow(); // Remplace par le nom exact de ton JTable s'il diffère
    
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a donor from the table first!", "VALIDATION", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    String donorId = donorTable.getValueAt(selectedRow, 0).toString();
    String donorName = donorTable.getValueAt(selectedRow, 1).toString();
    
    int confirmation = JOptionPane.showConfirmDialog(this, 
        "Are you sure you want to delete the donor: " + donorName + " (" + donorId + ")?", 
        "CONFIRMATION", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
    if (confirmation == JOptionPane.YES_OPTION) {
        try {
            Donor donorObj = new Donor();
            donorObj.setDonorId(donorId);
            
            Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 3159);
            DonorService service = (DonorService) theRegistry.lookup("Donor-service");
            
            Donor deletedObj = service.deleteDonorRecord(donorObj);
            
            if (deletedObj != null) {
                JOptionPane.showMessageDialog(this, "Donor DELETED successfully!", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
                clearBtnActionPerformed(null); // Appelle ta méthode d'effacement des champs
                donorIdtxt.setEditable(true);
            } else {
                JOptionPane.showMessageDialog(this, "Could not delete. Donor might not exist or has active constraints.", "ERROR", JOptionPane.ERROR_MESSAGE);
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
    donorIdtxt.setText("");
    donorNametxt.setText("");
    agetxt.setText("");
    emailtxt.setText("");
    bloodgroupbx.setSelectedIndex(0);
    medicalAptbx.setSelectedIndex(0);
    }//GEN-LAST:event_clearBtnActionPerformed

    private void agetxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agetxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_agetxtActionPerformed

    private void emailtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailtxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailtxtActionPerformed

    private void donorNametxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_donorNametxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_donorNametxtActionPerformed

    private void exportExcelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportExcelBtnActionPerformed
        // TODO add your handling code here:
        Exportation.exportExcel(donorTable, "Donors", "Donors_" + new java.util.Date().getTime());
    }//GEN-LAST:event_exportExcelBtnActionPerformed

    private void exportCsvBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportCsvBtnActionPerformed
        // TODO add your handling code here:
        Exportation.exportCSV(donorTable, "Donors_" + new java.util.Date().getTime());
    }//GEN-LAST:event_exportCsvBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField agetxt;
    private javax.swing.JComboBox<String> bloodgroupbx;
    private javax.swing.JButton clearBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JTextField donorIdtxt;
    private javax.swing.JTextField donorNametxt;
    private javax.swing.JTable donorTable;
    private javax.swing.JTextField emailtxt;
    private javax.swing.JButton exportCsvBtn;
    private javax.swing.JButton exportExcelBtn;
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JComboBox<String> medicalAptbx;
    private javax.swing.JButton registerBtn;
    private javax.swing.JButton searchBtn;
    private javax.swing.JButton updateBtn;
    private javax.swing.JButton viewBtn;
    // End of variables declaration//GEN-END:variables
}
