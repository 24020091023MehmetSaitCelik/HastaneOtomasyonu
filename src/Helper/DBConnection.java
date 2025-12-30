
package Helper;

import java.sql.*;

public class DBConnection {
    Connection c =null;

    public DBConnection() {
    }
    public Connection connDb(){
        try {
            this.c = DriverManager.getConnection( "jdbc:mariadb://localhost:3306/hospital?user=root&password=1234");
            return c;
        } catch (SQLException ex) {
            System.getLogger(DBConnection.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return c;
    }
    
    
    
}
