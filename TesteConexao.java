
import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {

    public static void main(String[] args) {

        try {
            Connection conexao = Conexao.conectar();

            System.out.println("Conexao realizada com sucesso!");

            conexao.close();

        } catch (SQLException erro) {
            System.out.println("Erro ao conectar: " + erro.getMessage());
        }
    }
}
