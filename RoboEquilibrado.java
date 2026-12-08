
 // Herança: RoboEquilibrado herda da classe Robo.
public class RoboEquilibrado extends Robo {

    // Construtor para cadastrar um novo robô.
    public RoboEquilibrado(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa);
    }

    // Construtor para recuperar os dados do banco.
    public RoboEquilibrado(int codigo, String nome, int ataque, int defesa,
                           int energia, int vitorias, int derrotas,
                           int empates, int pontos) {

        super(codigo, nome, ataque, defesa, energia,
              vitorias, derrotas, empates, pontos);
    }

    // Polimorfismo: identifica o tipo do robô.
    @Override
    public String getTipo() {
        return "Equilibrado";
    }
}
