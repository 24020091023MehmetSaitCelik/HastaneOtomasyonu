package Model;

import java.sql.*;
import java.util.ArrayList;

public class Patient extends User {
    Connection con;
    Statement st;
    ResultSet rs;
    PreparedStatement preparedStatement;

    public Patient() { super(); }

    public Patient(int id, String tcno, String name, String password, String type) {
        super(id, tcno, name, password, type);
    }
    
    // Randevuyu veritabanındaki appointment tablosuna kaydeder
    public boolean addAppointment(int doctor_id, int patient_id, String doctor_name, String patient_name, String app_date) throws SQLException {
        String query = "INSERT INTO appointment (doctor_id, doctor_name, patient_id, patient_name, app_date) VALUES (?, ?, ?, ?, ?)";
        boolean key = false;
        Connection con = conn.connDb();
        try {
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setInt(1, doctor_id);
            preparedStatement.setString(2, doctor_name);
            preparedStatement.setInt(3, patient_id);
            preparedStatement.setString(4, patient_name);
            preparedStatement.setString(5, app_date);
            preparedStatement.executeUpdate();
            key = true;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (preparedStatement != null) preparedStatement.close();
            if (con != null) con.close();
        }
        return key;
    }

    // Randevu alınan saati 'p' (pasif) durumuna getirir ki başkası alamasın
    public boolean updateWhourStatus(int doctor_id, String wdate) throws SQLException {
        String query = "UPDATE whours SET status = 'p' WHERE doctor_id = ? AND wdate = ?";
        boolean key = false;
        Connection con = conn.connDb();
        try {
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setInt(1, doctor_id);
            preparedStatement.setString(2, wdate);
            preparedStatement.executeUpdate();
            key = true;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (preparedStatement != null) preparedStatement.close();
            if (con != null) con.close();
        }
        return key;
    }

    // Hastanın kendi randevularını listelemesi için (Gelecek adımda kullanacağız)
    public ArrayList<Appointment> getPatientAppointList(int patient_id) throws SQLException {
        ArrayList<Appointment> list = new ArrayList<>();
        Connection con = conn.connDb();
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM appointment WHERE patient_id = " + patient_id);
            while (rs.next()) {
                Appointment obj = new Appointment();
                obj.setId(rs.getInt("id"));
                obj.setDoctorId(rs.getInt("doctor_id"));
                obj.setDoctorName(rs.getString("doctor_name"));
                obj.setPatientId(rs.getInt("patient_id"));
                obj.setPatientName(rs.getString("patient_name"));
                obj.setAppDate(rs.getString("app_date"));
                list.add(obj);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (con != null) con.close();
        }
        return list;
    }
}