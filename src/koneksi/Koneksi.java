package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {
    
    private static Connection mysqlconfig;
    
    public static Connection configDB() throws SQLException {
        try {
            // Cek apakah koneksi belum ada atau sudah terputus
            if (mysqlconfig == null || mysqlconfig.isClosed()) {
                
                String url = "jdbc:mysql://localhost:3306/db_foodgo"; 
                String user = "root"; 
                String pass = "";    
                

                Class.forName("com.mysql.jdbc.Driver");
                
                mysqlconfig = DriverManager.getConnection(url, user, pass);
            }
        } catch (Exception e) {
            System.err.println("Koneksi gagal: " + e.getMessage());
            JOptionPane.showMessageDialog(null, 
                    "Koneksi Database Gagal!\nPastikan MySQL di XAMPP sudah menyala.\n\nError: " + e.getMessage(), 
                    "Error Koneksi", 
                    JOptionPane.ERROR_MESSAGE);
        }
        
        return mysqlconfig;
    }
}