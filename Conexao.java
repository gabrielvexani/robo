
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Conexao {

    public static Connection conectar() throws SQLException {

        Properties propriedades = new Properties();

        try (FileInputStream arquivo = new FileInputStream("config.properties")) {

            propriedades.load(arquivo);

        } catch (IOException erro) {

            throw new SQLException("Nao foi possivel carregar o arquivo de configuracao.");
        }

        String url = propriedades.getProperty("url");
        String usuario = propriedades.getProperty("usuario");
        String senha = propriedades.getProperty("senha");

        if (url == null || usuario == null || senha == null) {
            throw new SQLException("Configuracao do banco incompleta!");
        }

        return DriverManager.getConnection(url, usuario, senha);
    }
}
