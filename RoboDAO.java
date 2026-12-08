

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RoboDAO {

    // Cadastra um robo no banco de dados
    public void inserir(Robo robo) throws SQLException {

        String sql = "INSERT INTO robo "
                + "(codigo, nome, ataque, defesa, energia, vitorias, "
                + "derrotas, empates, pontos, tipo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, robo.getCodigo());
            comando.setString(2, robo.getNome());
            comando.setInt(3, robo.getAtaque());
            comando.setInt(4, robo.getDefesa());
            comando.setInt(5, robo.getEnergia());
            comando.setInt(6, robo.getVitorias());
            comando.setInt(7, robo.getDerrotas());
            comando.setInt(8, robo.getEmpates());
            comando.setInt(9, robo.getPontos());
            comando.setString(10, robo.getTipo());

            comando.executeUpdate();
        }
    }

    // Lista todos os robos cadastrados
    public ArrayList<Robo> listar() throws SQLException {

        ArrayList<Robo> robos = new ArrayList<>();

        String sql = "SELECT * FROM robo ORDER BY codigo";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                int codigo = resultado.getInt("codigo");
                String nome = resultado.getString("nome");
                int ataque = resultado.getInt("ataque");
                int defesa = resultado.getInt("defesa");
                int energia = resultado.getInt("energia");
                int vitorias = resultado.getInt("vitorias");
                int derrotas = resultado.getInt("derrotas");
                int empates = resultado.getInt("empates");
                int pontos = resultado.getInt("pontos");
                String tipo = resultado.getString("tipo");

                Robo robo;

                if (tipo.equals("Ofensivo")) {
                    robo = new RoboOfensivo(codigo, nome, ataque, defesa,
                            energia, vitorias, derrotas, empates, pontos);

                } else if (tipo.equals("Defensivo")) {
                    robo = new RoboDefensivo(codigo, nome, ataque, defesa,
                            energia, vitorias, derrotas, empates, pontos);

                } else {
                    robo = new RoboEquilibrado(codigo, nome, ataque, defesa,
                            energia, vitorias, derrotas, empates, pontos);
                }

                robos.add(robo);
            }
        }

        return robos;
    }

    // Verifica se um codigo ja esta cadastrado
    public boolean existeCodigo(int codigo) throws SQLException {

        String sql = "SELECT codigo FROM robo WHERE codigo = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, codigo);

            try (ResultSet resultado = comando.executeQuery()) {
                return resultado.next();
            }
        }
    }

    // Atualiza os dados de um robo
    public void atualizar(Robo robo) throws SQLException {

        String sql = "UPDATE robo SET nome = ?, ataque = ?, defesa = ?, "
                + "energia = ?, vitorias = ?, derrotas = ?, empates = ?, "
                + "pontos = ?, tipo = ? WHERE codigo = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            preencherAtualizacao(comando, robo);
            comando.executeUpdate();
        }
    }

    // Atualiza dois robos na mesma transacao
    public void atualizarCombate(Robo robo1, Robo robo2)
            throws SQLException {

        String sql = "UPDATE robo SET nome = ?, ataque = ?, defesa = ?, "
                + "energia = ?, vitorias = ?, derrotas = ?, empates = ?, "
                + "pontos = ?, tipo = ? WHERE codigo = ?";

        try (Connection conexao = Conexao.conectar()) {

            conexao.setAutoCommit(false);

            try (PreparedStatement comando = conexao.prepareStatement(sql)) {

                preencherAtualizacao(comando, robo1);
                comando.executeUpdate();

                preencherAtualizacao(comando, robo2);
                comando.executeUpdate();

                conexao.commit();

            } catch (SQLException erro) {

                conexao.rollback();
                throw erro;
            }
        }
    }

    // Adiciona um ponto ao robo que recebeu folga
    public void adicionarPonto(int codigo) throws SQLException {

        String sql = "UPDATE robo SET pontos = pontos + 1 WHERE codigo = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, codigo);
            comando.executeUpdate();
        }
    }

    // Preenche os dados para atualizar um robo
    private void preencherAtualizacao(PreparedStatement comando, Robo robo)
            throws SQLException {

        comando.setString(1, robo.getNome());
        comando.setInt(2, robo.getAtaque());
        comando.setInt(3, robo.getDefesa());
        comando.setInt(4, robo.getEnergia());
        comando.setInt(5, robo.getVitorias());
        comando.setInt(6, robo.getDerrotas());
        comando.setInt(7, robo.getEmpates());
        comando.setInt(8, robo.getPontos());
        comando.setString(9, robo.getTipo());
        comando.setInt(10, robo.getCodigo());
    }
}
