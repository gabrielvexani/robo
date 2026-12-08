
 // Herança: RoboOfensivo herda da classe Robo.
public class RoboOfensivo extends Robo {

    // Construtor para cadastrar um novo robô.
    public RoboOfensivo(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa);
    }

    // Construtor para recuperar os dados do banco.
    public RoboOfensivo(int codigo, String nome, int ataque, int defesa,
                        int energia, int vitorias, int derrotas,
                        int empates, int pontos) {

        super(codigo, nome, ataque, defesa, energia,
              vitorias, derrotas, empates, pontos);
    }

    // Polimorfismo: identifica o tipo do robô.
    @Override
    public String getTipo() {
        return "Ofensivo";
    }

    // Aumenta o ataque em 5 pontos durante o cálculo do dano.
    @Override
    protected int modificarAtaque() {
        return getAtaque() + 5;
    }
}
