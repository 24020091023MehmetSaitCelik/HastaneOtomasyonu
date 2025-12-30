package Model;

import java.util.ArrayList;
import java.sql.*;

public class Bashekim extends User {

    
    Statement st = null;
    ResultSet rs = null;
    PreparedStatement preparedStatement = null;

    public Bashekim(int id, String tcno, String name, String password, String type) {
        super(id, tcno, name, password, type);
    }

    public Bashekim() {}

    
    public ArrayList<User> getDoctorList() throws SQLException {
        ArrayList<User> list = new ArrayList<>();
        Connection con = conn.connDb(); 
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM user WHERE type = 'doktor'");
            while (rs.next()) {
                User obj = new User();
                obj.setId(rs.getInt("id"));
                obj.setTcno(rs.getString("tcno"));
                obj.setName(rs.getString("name"));
                obj.setPassword(rs.getString("password"));
                obj.setType(rs.getString("type"));
                list.add(obj);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (con != null) con.close(); 
            if (con != null) con.close(); 
        }
        return list;
    }


    public boolean addDoctor(String tcno, String password, String name) throws SQLException {
        String query = "INSERT INTO user (tcno, password, name, type) VALUES (?, ?, ?, ?)";
        boolean key = false;
        Connection con = conn.connDb();
        try {
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, tcno);
            preparedStatement.setString(2, password);
            preparedStatement.setString(3, name);
            preparedStatement.setString(4, "doktor");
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

 
    public boolean deleteDoctor(int id) throws SQLException {
        String query = "DELETE FROM user WHERE id = ?";
        boolean key = false;
        Connection con = conn.connDb();
        try {
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setInt(1, id);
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

   
    public boolean addClinic(String name) throws SQLException {
        String query = "INSERT INTO clinic (name) VALUES (?)";
        boolean key = false;
        Connection con = conn.connDb();
        try {
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, name);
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

    
    public boolean deleteClinic(int id) throws SQLException {
        String query = "DELETE FROM clinic WHERE id = ?";
        boolean key = false;
        Connection con = conn.connDb();
        try {
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setInt(1, id);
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
    public boolean updateClinic(int id, String name) throws SQLException {
    String query = "UPDATE clinic SET name = ? WHERE id = ?";
    boolean key = false;
    Connection con = conn.connDb(); //
    try {
        preparedStatement = con.prepareStatement(query);
        preparedStatement.setString(1, name);
        preparedStatement.setInt(2, id);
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
    public boolean addWorker(int user_id, int clinic_id) throws SQLException {
    String query = "INSERT INTO worker (user_id, clinic_id) VALUES (?, ?)";
    boolean key = false;
    Connection con = conn.connDb();
    try {
        preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1, user_id);
        preparedStatement.setInt(2, clinic_id);
        preparedStatement.executeUpdate();
        key = true;
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        if (con != null) con.close();
    }
    return key;
}
    public ArrayList<User> getClinicDoctorList(int clinic_id) throws SQLException {
    ArrayList<User> list = new ArrayList<>();
    Connection con = conn.connDb();
    try {
        st = con.createStatement();
        // worker ve user tablolarını birleştirerek doktor bilgilerini çekiyoruz
        rs = st.executeQuery("SELECT u.id, u.tcno, u.type, u.password, u.name FROM worker w LEFT JOIN user u ON w.user_id = u.id WHERE w.clinic_id = " + clinic_id);
        while (rs.next()) {
            User obj = new User();
            obj.setId(rs.getInt("id"));
            obj.setTcno(rs.getString("tcno"));
            obj.setName(rs.getString("name"));
            obj.setPassword(rs.getString("password"));
            obj.setType(rs.getString("type"));
            list.add(obj);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } finally {
        if (con != null) con.close();
    }
    return list;
}
    
 public ArrayList<Appointment> getAppointmentList() throws SQLException {
    ArrayList<Appointment> list = new ArrayList<>();
    Connection con = conn.connDb();
    try {
        st = con.createStatement();
        rs = st.executeQuery("SELECT * FROM appointment");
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
        if (rs != null) rs.close();
        if (st != null) st.close();
        if (con != null) con.close();
    }
    return list;
}
    
}