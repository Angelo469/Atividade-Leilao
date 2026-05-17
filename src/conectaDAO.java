import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class conectaDAO {
    
    public Connection connectDB(){
        Connection conn = null;
        try {
            // URL de conexão com o banco uc11 e a sua senha Angolo10
            String url = "jdbc:mysql://localhost:3306/uc11?useTimezone=true&serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true";
            String usuario = "root";
            String senha = "Angolo10"; 
            
            conn = DriverManager.getConnection(url, usuario, senha);
            
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro Conexao DAO: " + erro.getMessage());
        }
        return conn;
    }
}