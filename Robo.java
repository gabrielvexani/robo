
// Classe abstrata que representa os robôs.
// Encapsulamento: os atributos são privados e acessados por métodos.
public abstract class Robo {

    private int codigo;
    private String nome;
    private int ataque;
    private int defesa;
    private int energia;
    private int vitorias;
    private int derrotas;
    private int empates;
    private int pontos;

    // Construtor utilizado no cadastro de um novo robô.
    public Robo(int codigo, String nome, int ataque, int defesa) {

        this(codigo, nome, ataque, defesa, 100, 0, 0, 0, 0);
    }

    // Construtor utilizado para recuperar um robô do banco de dados.
    // Mantém os valores que já estavam salvos.
    public Robo(int codigo, String nome, int ataque, int defesa,
                int energia, int vitorias, int derrotas,
                int empates, int pontos) {

        this.codigo = codigo;
        this.nome = nome;
        this.ataque = ataque;
        this.defesa = defesa;
        this.energia = energia;
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.empates = empates;
        this.pontos = pontos;
    }

    // Métodos getters: permitem consultar os atributos privados.
    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefesa() {
        return defesa;
    }

    public int getEnergia() {
        return energia;
    }

    public int getVitorias() {
        return vitorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public int getEmpates() {
        return empates;
    }

    public int getPontos() {
        return pontos;
    }

    // Cada subclasse informa seu próprio tipo de robô.
    public abstract String getTipo();

    // Métodos protegidos que podem ser modificados pelas subclasses.
    protected int modificarAtaque() {
        return ataque;
    }

    protected int reduzirDanoRecebido(int dano) {
        return dano;
    }

    // Polimorfismo: utiliza o comportamento da subclasse no combate.
    public int calcularDano(Robo alvo, int rodada) {

        int dano = modificarAtaque() - alvo.getDefesa();

        if (dano < 5) {
            dano = 5;
        }

        if (rodada % 2 == 0) {
            dano += 5;
        }

        dano = alvo.reduzirDanoRecebido(dano);

        return dano;
    }

    // Diminui a energia do robô quando ele recebe um ataque.
    public void receberDano(int dano) {

        energia -= dano;

        if (energia < 0) {
            energia = 0;
        }
    }

    // Recupera energia sem ultrapassar o limite de 100.
    public void recuperarEnergia(int quantidade) {

        if (quantidade > 0 && energia < 100) {

            energia += quantidade;

            if (energia > 100) {
                energia = 100;
            }
        }
    }

    public void registrarVitoria() {
        vitorias++;
        pontos += 3;
    }

    public void registrarDerrota() {
        derrotas++;
    }

    public void registrarEmpate() {
        empates++;
        pontos++;
    }
}

