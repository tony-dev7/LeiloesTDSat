
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class conectaDAO {

    public Connection connectDB() {

        Connection conn = null;

        String url = "jdbc:mysql://localhost:3306/uc11";
        String usuario = "root";
        String senha = "14162528";

        try {
            conn = DriverManager.getConnection(url, usuario, senha);

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null,
                    "Erro ConectaDAO: " + erro.getMessage());
        }

        return conn;
    }
}
