package Model;


import Helper.DBConnection;
import java.sql.*;
import java.util.ArrayList;

public class Clinic {
    private int id;
    private String name;
        DBConnection conn =new DBConnection();


    public Clinic() {
    }
    
   
    public Clinic(int id, String name) {
        super();
        this.id = id;
        this.name = name;
    }
 public ArrayList<Clinic> getList() throws SQLException {
        ArrayList<Clinic> list = new ArrayList<>();
        Clinic obj;
        
        Connection con = conn.connDb();
        Statement st = null;
        ResultSet rs = null;
        PreparedStatement preparedStatement=null;
        
        try{
            st=con.createStatement();
            rs=st.executeQuery("SELECT * FROM clinic");
            while(rs.next()){
                obj=new Clinic();
                obj.setId(rs.getInt("id"));
                obj.setName(rs.getString("name"));
                list.add(obj);
                
            }
            
        }catch(SQLException e){
            e.printStackTrace();
        }finally{
            st.close();
            rs.close();
            con.close();
        }
        
   
        return list;
    }
    
 
    public int getId() {
        return id;
    }

    
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
    
    
    
}
