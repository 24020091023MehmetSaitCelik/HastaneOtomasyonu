package hastaneotomasyonu;

import Model.Clinic;
import Model.Patient;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;

public class HastaGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HastaGUI.class.getName());
    
    private Patient patient; // Giriş yapan hasta nesnesi
    private Clinic clinic = new Clinic(); // Poliklinik işlemleri için
    private DefaultTableModel clinicModel;
    private Object[] clinicData;
    private DefaultTableModel doctorModel;
    private Object[] doctorData;

    public HastaGUI(Patient patient) throws SQLException {
        this.patient = patient;
        initComponents();
        
        // Poliklinik Tablo Ayarları
        clinicModel = new DefaultTableModel();
        Object[] colClinic = {"ID", "Poliklinik Adı"};
        clinicModel.setColumnIdentifiers(colClinic);
        clinicData = new Object[2];
        table_clinic.setModel(clinicModel);
        
        // Doktor Tablo Ayarları
        doctorModel = new DefaultTableModel();
        Object[] colDoctor = {"ID", "Doktor Adı"};
        doctorModel.setColumnIdentifiers(colDoctor);
        doctorData = new Object[2];
        table_doctor.setModel(doctorModel);

        // Poliklinikleri veritabanından çek ve tabloya bas
        updateClinicModel();
        
        // Hoşgeldiniz yazısını güncelle
        lbl_hosgeldin.setText("Hoşgeldiniz Sayın " + patient.getName());
    }

    // Poliklinik tablosunu güncelleyen metot
    public void updateClinicModel() throws SQLException {
        DefaultTableModel clearModel = (DefaultTableModel) table_clinic.getModel();
        clearModel.setRowCount(0);
        for (int i = 0; i < clinic.getList().size(); i++) {
            clinicData[0] = clinic.getList().get(i).getId();
            clinicData[1] = clinic.getList().get(i).getName();
            clinicModel.addRow(clinicData);
        }
    }
    
    
    
    
    public HastaGUI() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table_clinic = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        table_doctor = new javax.swing.JTable();
        btn_selClinic = new javax.swing.JButton();
        btn_makeAppoint = new javax.swing.JButton();
        lbl_hosgeldin = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        table_clinic.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(table_clinic);

        table_doctor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(table_doctor);

        btn_selClinic.setText("Poliklinik Seç");
        btn_selClinic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_selClinicActionPerformed(evt);
            }
        });

        btn_makeAppoint.setText("Randevu Al");
        btn_makeAppoint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_makeAppointActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_selClinic)
                    .addComponent(btn_makeAppoint, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 273, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addComponent(btn_selClinic)
                        .addGap(64, 64, 64)
                        .addComponent(btn_makeAppoint)))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Randevu Sistemi", jPanel1);

        lbl_hosgeldin.setText("Hoşgeldiniz ");

        jButton1.setText("Çıkış Yap");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(lbl_hosgeldin, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(98, 98, 98)
                .addComponent(jButton1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_hosgeldin, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_selClinicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_selClinicActionPerformed
   int row = table_clinic.getSelectedRow(); // Seçilen satırı al
    if (row >= 0) {
        // Seçilen polikliniğin ID'sini tablodan çekiyoruz
        String selClinicID = table_clinic.getValueAt(row, 0).toString();
        int clinicID = Integer.parseInt(selClinicID);
        
        // Sağdaki doktor tablosunu temizleyelim
        DefaultTableModel clearModel = (DefaultTableModel) table_doctor.getModel();
        clearModel.setRowCount(0);
        
        try {
            // Başhekim sınıfındaki getClinicDoctorList metodunu kullanarak doktorları çekiyoruz
            Model.Bashekim bashekim = new Model.Bashekim(); 
            for (int i = 0; i < bashekim.getClinicDoctorList(clinicID).size(); i++) {
                doctorData[0] = bashekim.getClinicDoctorList(clinicID).get(i).getId();
                doctorData[1] = bashekim.getClinicDoctorList(clinicID).get(i).getName();
                doctorModel.addRow(doctorData);
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
    } else {
        Helper.helper.showMsg("Lütfen bir poliklinik seçin!");
    }
    }//GEN-LAST:event_btn_selClinicActionPerformed

    private void btn_makeAppointActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_makeAppointActionPerformed
    int row = table_doctor.getSelectedRow();
    if (row >= 0) {
        // Seçilen doktorun ID ve Name bilgisini alıyoruz
        int doctorID = Integer.parseInt(table_doctor.getValueAt(row, 0).toString());
        String doctorName = table_doctor.getValueAt(row, 1).toString();
        
        // AppointGUI'ye hasta nesnesini, doktor ID'sini ve adını gönderiyoruz
        try {
            AppointGUI aGUI = new AppointGUI(doctorID, doctorName, patient);
            aGUI.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    } else {
        Helper.helper.showMsg("Lütfen listeden bir doktor seçin!");
    }
    }//GEN-LAST:event_btn_makeAppointActionPerformed

    public static void main(String args[]) {

        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

            java.awt.EventQueue.invokeLater(() -> new HastaGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_makeAppoint;
    private javax.swing.JButton btn_selClinic;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lbl_hosgeldin;
    private javax.swing.JTable table_clinic;
    private javax.swing.JTable table_doctor;
    // End of variables declaration//GEN-END:variables
}
