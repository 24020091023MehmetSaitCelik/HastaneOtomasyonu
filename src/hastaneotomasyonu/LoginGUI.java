
package hastaneotomasyonu;

import Helper.DBConnection;
import Helper.helper;
import Model.Bashekim;
import static hastaneotomasyonu.BashekimGUI.bashekim;
import java.sql.*;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;


public class LoginGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoginGUI.class.getName());

    private DBConnection conn =new DBConnection();
    public LoginGUI() {
        initComponents();
        
    
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jProgressBar1 = new javax.swing.JProgressBar();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lbl_logo = new javax.swing.JLabel();
        w_tabpane = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        lbl_tc = new javax.swing.JLabel();
        lbl_sifre = new javax.swing.JLabel();
        jTextField_tc = new javax.swing.JTextField();
        jPasswordField_Sifre = new javax.swing.JPasswordField();
        btn_giris = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        lbl_tc1 = new javax.swing.JLabel();
        doktor_tc = new javax.swing.JTextField();
        lbl_sifre1 = new javax.swing.JLabel();
        doktor_sifre = new javax.swing.JPasswordField();
        btn_doktor = new javax.swing.JButton();

        jLabel2.setText("jLabel2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Hastane Otomasyonu");

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        jLabel1.setText("Hastane Yönetim Sistemine Hoşgeldiniz");

        lbl_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/hastaneotomasyonu/saglik.png"))); // NOI18N
        lbl_logo.setText("jLabel2");

        lbl_tc.setText("T.C Numaranız :");

        lbl_sifre.setText("Şifre :");

        btn_giris.setText("Giriş Yap");
        btn_giris.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_girisActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_sifre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_tc, javax.swing.GroupLayout.DEFAULT_SIZE, 87, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextField_tc)
                    .addComponent(jPasswordField_Sifre, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE))
                .addContainerGap(241, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_giris, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_tc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField_tc, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_sifre, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPasswordField_Sifre, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addComponent(btn_giris)
                .addGap(15, 15, 15))
        );

        w_tabpane.addTab("Hasta Girişi", jPanel1);

        lbl_tc1.setText("T.C Numaranız :");

        lbl_sifre1.setText("Şifre :");

        btn_doktor.setText("Giriş Yap");
        btn_doktor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_doktorActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_sifre1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_tc1, javax.swing.GroupLayout.DEFAULT_SIZE, 87, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(doktor_tc)
                    .addComponent(doktor_sifre, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE))
                .addContainerGap(241, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_doktor, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_tc1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(doktor_tc, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE))
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_sifre1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(doktor_sifre, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addComponent(btn_doktor)
                .addGap(15, 15, 15))
        );

        w_tabpane.addTab("Doktor Girişi", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(w_tabpane, javax.swing.GroupLayout.PREFERRED_SIZE, 479, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(133, 133, 133)
                        .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(13, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(54, 54, 54))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(w_tabpane, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(110, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_doktorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_doktorActionPerformed
 String tc = doktor_tc.getText();
    String pass = new String(doktor_sifre.getPassword());

    if (tc.length() == 0 || pass.length() == 0) {
        helper.showMsg("fill");
    } else {
        try {
            Connection con = conn.connDb();
            // Doktor Girişi sekmesinden hem doktorlar hem başhekimler girebilir
            String query = "SELECT * FROM user WHERE tcno = ? AND password = ? AND (type = 'doktor' OR type = 'bashekim')";
            PreparedStatement prst = con.prepareStatement(query);
            prst.setString(1, tc);
            prst.setString(2, pass);
            ResultSet rs = prst.executeQuery();

            if (rs.next()) {
                String type = rs.getString("type");
                
                if (type.equals("doktor")) {
                    Model.Doctor doctor = new Model.Doctor();
                    doctor.setId(rs.getInt("id"));
                    doctor.setTcno(rs.getString("tcno"));
                    doctor.setName(rs.getString("name"));
                    doctor.setPassword(rs.getString("password"));
                    doctor.setType(rs.getString("type"));
                    
                    DoctorGUI dGUI = new DoctorGUI(doctor); // Nesneyi gönderiyoruz (Hata almamak için şart!)
                    dGUI.setVisible(true);
                    dispose(); 
                } else if (type.equals("bashekim")) {
                    Model.Bashekim bhekim = new Model.Bashekim();
                    bhekim.setId(rs.getInt("id"));
                    bhekim.setTcno(rs.getString("tcno"));
                    bhekim.setName(rs.getString("name"));
                    bhekim.setPassword(rs.getString("password"));
                    bhekim.setType(rs.getString("type"));
                    
                    BashekimGUI bGUI = new BashekimGUI(bhekim);
                    bGUI.setVisible(true);
                    dispose();
                }
            } else {
                helper.showMsg("Hatalı TC veya Şifre!");
            }
            rs.close();
            prst.close();
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    }//GEN-LAST:event_btn_doktorActionPerformed

    private void btn_girisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_girisActionPerformed
      // 1. Alanların boş olup olmadığını kontrol et
    if (jTextField_tc.getText().length() == 0 || new String(jPasswordField_Sifre.getPassword()).length() == 0) {
        helper.showMsg("fill");
    } else {
        try {
            Connection con = conn.connDb();
            // 2. Veritabanında sadece hastaları sorgula
            String query = "SELECT * FROM user WHERE tcno = ? AND password = ? AND type = 'hasta'";
            PreparedStatement prst = con.prepareStatement(query);
            prst.setString(1, jTextField_tc.getText());
            prst.setString(2, new String(jPasswordField_Sifre.getPassword()));
            ResultSet rs = prst.executeQuery();

            if (rs.next()) {
                // 3. Hasta nesnesini doldur
                Model.Patient patient = new Model.Patient();
                patient.setId(rs.getInt("id"));
                patient.setTcno(rs.getString("tcno"));
                patient.setName(rs.getString("name"));
                patient.setPassword(rs.getString("password"));
                patient.setType(rs.getString("type"));
                
                // 4. Hasta ekranına yönlendir ve Login'i kapat
                HastaGUI hGUI = new HastaGUI(patient);
                hGUI.setVisible(true);
                dispose();
            } else {
                helper.showMsg("Hatalı Hasta Bilgisi!");
            }
            rs.close();
            prst.close();
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    }//GEN-LAST:event_btn_girisActionPerformed

  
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

     
        java.awt.EventQueue.invokeLater(() -> new LoginGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_doktor;
    private javax.swing.JButton btn_giris;
    private javax.swing.JPasswordField doktor_sifre;
    private javax.swing.JTextField doktor_tc;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPasswordField jPasswordField_Sifre;
    private javax.swing.JProgressBar jProgressBar1;
    private javax.swing.JTextField jTextField_tc;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_sifre;
    private javax.swing.JLabel lbl_sifre1;
    private javax.swing.JLabel lbl_tc;
    private javax.swing.JLabel lbl_tc1;
    private javax.swing.JTabbedPane w_tabpane;
    // End of variables declaration//GEN-END:variables
}
