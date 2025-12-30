package hastaneotomasyonu;

import Model.Patient;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import Helper.helper;

public class AppointGUI extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AppointGUI.class.getName());
    
    // Değişkenleri burada, sınıfın hemen başında topluyoruz
    private int doctorID;
    private String doctorName;
    private Patient patient;
    private DefaultTableModel whoursModel;
    private Object[] whoursData;

    public AppointGUI(int doctorID, String doctorName, Patient patient) throws SQLException {
        this.doctorID = doctorID;
        this.doctorName = doctorName;
        this.patient = patient;
        initComponents();
        
        // Başlığı dinamik yapalım
        jLabel1.setText("Doktor: " + doctorName);

        // Tabloyu ayarla
        whoursModel = new DefaultTableModel();
        Object[] colWhoursName = {"ID", "Tarih"};
        whoursModel.setColumnIdentifiers(colWhoursName);
        whoursData = new Object[2];
        table_whours.setModel(whoursModel);

        // Doktorun çalışma saatlerini getir
        updateWhoursModel();
    }

    public void updateWhoursModel() throws SQLException {
        DefaultTableModel clearModel = (DefaultTableModel) table_whours.getModel();
        clearModel.setRowCount(0);
        Model.Doctor doctor = new Model.Doctor();
        
        // Sadece o doktora ait saatleri listeliyoruz
        for (int i = 0; i < doctor.getWhoursList(doctorID).size(); i++) {
            whoursData[0] = doctor.getWhoursList(doctorID).get(i).getId();
            whoursData[1] = doctor.getWhoursList(doctorID).get(i).getWdate();
            whoursModel.addRow(whoursData);
        }
    }
    public AppointGUI() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        table_whours = new javax.swing.JTable();
        btn_addAppoint = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        table_whours.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(table_whours);

        btn_addAppoint.setText("Randevu Al");
        btn_addAppoint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_addAppointActionPerformed(evt);
            }
        });

        jLabel1.setText("Doktor [Adı] - Randevu Saatleri");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(208, 208, 208)
                        .addComponent(btn_addAppoint))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(193, 193, 193)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_addAppoint)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_addAppointActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_addAppointActionPerformed
     int selRow = table_whours.getSelectedRow();
        if (selRow >= 0) {
            String date = table_whours.getValueAt(selRow, 1).toString();
            try {
                // 1. Randevuyu oluştur (Patient modeline bu metodu eklemeliyiz)
                boolean control = patient.addAppointment(doctorID, patient.getId(), doctorName, patient.getName(), date);
                if (control) {
                    // 2. Çalışma saatini rezerve et/durumunu değiştir (status='p')
                    boolean updateWhour = patient.updateWhourStatus(doctorID, date);
                    if (updateWhour) {
                        helper.showMsg("success");
                        updateWhoursModel(); // Tabloyu yenile
                    }
                } else {
                    helper.showMsg("error");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            helper.showMsg("Lütfen geçerli bir tarih seçiniz!");
        }
    
    }//GEN-LAST:event_btn_addAppointActionPerformed

    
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

       
        java.awt.EventQueue.invokeLater(() -> new AppointGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_addAppoint;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable table_whours;
    // End of variables declaration//GEN-END:variables
    }
