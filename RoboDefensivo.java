
 // Herança: RoboDefensivo herda da classe Robo.
public class RoboDefensivo extends Robo {

    // Construtor para cadastrar um novo robô.
    public RoboDefensivo(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa);
    }

    // Construtor para recuperar os dados do banco.
    public RoboDefensivo(int codigo, String nome, int ataque, int defesa,
                         int energia, int vitorias, int derrotas,
                         int empates, int pontos) {

        super(codigo, nome, ataque, defesa, energia,
              vitorias, derrotas, empates, pontos);
    }

    // Polimorfismo: identifica o tipo do robô.
    @Override
    public String getTipo() {
        return "Defensivo";
    }

    // Reduz o dano recebido em 3 pontos.
    @Override
    protected int reduzirDanoRecebido(int dano) {

        dano -= 3;

        if (dano < 2) {
            dano = 2;
        }

        return dano;
    }
}
