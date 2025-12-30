package Model;

import java.sql.*;
import java.util.ArrayList;

public class Doctor extends User {

    Connection con;
    Statement st;
    ResultSet rs;
    PreparedStatement preparedStatement;
        

    public Doctor() {
        super();
    }

    public Doctor(int id, String tcno, String name, String password, String type) {
        super(id, tcno, name, password, type);
    }

    // Çalışma saati eklerken varsayılan durumu 'a' (müsait) olarak kaydediyoruz
    public boolean addWhours(int doctor_id, String doctor_name, String wdate) throws SQLException {
        boolean key = false;
        String query = "INSERT INTO whours (doctor_id, doctor_name, wdate, status) VALUES (?,?,?,?)";
        
        try {
            con = conn.connDb();
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setInt(1, doctor_id);
            preparedStatement.setString(2, doctor_name);
            preparedStatement.setString(3, wdate);
            preparedStatement.setString(4, "a"); // Yeni eklenen saat her zaman müsaittir
            preparedStatement.executeUpdate();
            key = true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (preparedStatement != null) preparedStatement.close();
            if (con != null) con.close();
        }
        return key;
    }

    public ArrayList<Whours> getWhoursList(int doctor_id) throws SQLException {
        ArrayList<Whours> list = new ArrayList<>();
        Whours obj;
        try {
            con = conn.connDb();
            st = con.createStatement();
            // Sorguyu değişkene aldık ve sadece müsait ('a') olanları seçtik
            String query = "SELECT * FROM whours WHERE doctor_id = " + doctor_id + " AND status ='a'";
            rs = st.executeQuery(query); // <-- BU SATIR EKSİKTİ, EKLEDİM.

            while (rs.next()) {
                obj = new Whours();
                obj.setId(rs.getInt("id"));
                obj.setDoctor_id(rs.getInt("doctor_id"));
                obj.setDoctor_name(rs.getString("doctor_name"));
                obj.setWdate(rs.getString("wdate"));
                obj.setStatus(rs.getString("status"));
                list.add(obj);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (con != null) con.close();
        }
        return list;
    }
}