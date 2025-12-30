package Model;

import Helper.DBConnection;

public class User {
    private int id;
    private String tcno;
    private String name;
    private String password;
    private String type;
    DBConnection conn =new DBConnection();

    public User(int id, String tcno, String name, String password, String type) {
        this.id = id;
        this.tcno = tcno;
        this.name = name;
        this.password = password;
        this.type = type;
    }

    public User() {
    }

    public int getId() {
        return id;
    }

    public String getTcno() {
        return tcno;
    }

    public String getName() {
        return name;
    }
    public String getPassword() {
        return password;
    }

     
    public String getType() {
        return type;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTcno(String tcno) {
        this.tcno = tcno;
    }

    
    public void setName(String name) {
        this.name = name;
    }

    
    public void setPassword(String password) {
        this.password = password;
    }

    
    public void setType(String type) {
        this.type = type;
    }
    
    

    
}
