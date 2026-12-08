
import java.util.ArrayList;
import java.util.Scanner;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        Scanner e = new Scanner(System.in);

        ArrayList<Robo> robos = new ArrayList<>();
        RoboDAO dao = new RoboDAO();

        // Carrega os robos salvos no banco
        try {
            robos = dao.listar();
            System.out.println("Robos carregados do banco: " + robos.size());

        } catch (SQLException erro) {
            System.out.println("Erro ao carregar robos: " + erro.getMessage());
        }

        int opcao = 0;

        while (opcao != 8) {

            System.out.println("\n---- CAMPEONATO DE ROBOS ----");
            System.out.println("1 - Cadastrar robo");
            System.out.println("2 - Listar robos");
            System.out.println("3 - Realizar combate");
            System.out.println("4 - Recuperar energia");
            System.out.println("5 - Realizar rodada geral");
            System.out.println("6 - Mostrar classificacao");
            System.out.println("7 - Mostrar estatisticas");
            System.out.println("8 - Sair");
            System.out.println("Escolha uma opcao: ");

            opcao = e.nextInt();
            e.nextLine();

            if (opcao == 1) {

                int codigo;
                String nome;
                int ataque;
                int defesa;
                int tipo;

                System.out.println("Digite o codigo do robo: ");
                codigo = e.nextInt();
                e.nextLine();

                boolean codigoExiste = false;

                try {
                    codigoExiste = dao.existeCodigo(codigo);
                } catch (SQLException erro) {
                    System.out.println("Erro ao verificar codigo: " + erro.getMessage());
                }

                while (codigo <= 0 || codigoExiste) {

                    if (codigo <= 0) {
                        System.out.println("Codigo invalido! Digite um codigo positivo: ");
                    } else {
                        System.out.println("Codigo ja cadastrado! Digite outro: ");
                    }

                    codigo = e.nextInt();
                    e.nextLine();

                    try {
                        codigoExiste = dao.existeCodigo(codigo);
                    } catch (SQLException erro) {
                        System.out.println("Erro ao verificar codigo: " + erro.getMessage());
                        codigoExiste = true;
                    }
                }

                System.out.println("Digite o nome do robo: ");
                nome = e.nextLine();

                while (nome.trim().isEmpty()) {
                    System.out.println("Nome nao pode ficar vazio!");
                    System.out.println("Digite o nome do robo: ");
                    nome = e.nextLine();
                }

                System.out.println("Digite o ataque (10 a 30): ");
                ataque = e.nextInt();

                while (ataque < 10 || ataque > 30) {
                    System.out.println("Ataque invalido! Digite entre 10 e 30: ");
                    ataque = e.nextInt();
                }

                System.out.println("Digite a defesa (0 a 20): ");
                defesa = e.nextInt();

                while (defesa < 0 || defesa > 20) {
                    System.out.println("Defesa invalida! Digite entre 0 e 20: ");
                    defesa = e.nextInt();
                }

                System.out.println("\nEscolha o tipo de robo:");
                System.out.println("1 - Ofensivo");
                System.out.println("2 - Defensivo");
                System.out.println("3 - Equilibrado");

                tipo = e.nextInt();

                while (tipo < 1 || tipo > 3) {
                    System.out.println("Tipo invalido! Escolha entre 1 e 3: ");
                    tipo = e.nextInt();
                }

                Robo novoRobo = null;

                if (tipo == 1) {
                    novoRobo = new RoboOfensivo(codigo, nome, ataque, defesa);

                } else if (tipo == 2) {
                    novoRobo = new RoboDefensivo(codigo, nome, ataque, defesa);

                } else {
                    novoRobo = new RoboEquilibrado(codigo, nome, ataque, defesa);
                }

                try {
                    dao.inserir(novoRobo);
                    robos.add(novoRobo);

                    System.out.println("Robo cadastrado com sucesso!");

                } catch (SQLException erro) {
                    System.out.println("Erro ao cadastrar robo: " + erro.getMessage());
                }

            } else if (opcao == 2) {

                try {
                    robos = dao.listar();

                } catch (SQLException erro) {
                    System.out.println("Erro ao buscar robos: " + erro.getMessage());
                }

                if (robos.isEmpty()) {

                    System.out.println("Nenhum robo cadastrado!");

                } else {

                    System.out.println("\n===== ROBOS CADASTRADOS =====");

                    for (int i = 0; i < robos.size(); i++) {

                        Robo robo = robos.get(i);

                        System.out.println("Codigo: " + robo.getCodigo());
                        System.out.println("Nome: " + robo.getNome());
                        System.out.println("Tipo: " + robo.getTipo());
                        System.out.println("Ataque: " + robo.getAtaque());
                        System.out.println("Defesa: " + robo.getDefesa());
                        System.out.println("Energia: " + robo.getEnergia());
                        System.out.println("Vitorias: " + robo.getVitorias());
                        System.out.println("Derrotas: " + robo.getDerrotas());
                        System.out.println("Empates: " + robo.getEmpates());
                        System.out.println("Pontos: " + robo.getPontos());

                        if (robo.getEnergia() >= 30) {
                            System.out.println("Situacao: Disponivel");
                        } else {
                            System.out.println("Situacao: Em recuperacao");
                        }

                        System.out.println("-----------------------------");
                    }
                }

            } else if (opcao == 3) {

                try {
                    robos = dao.listar();
                } catch (SQLException erro) {
                    System.out.println("Erro ao carregar robos: " + erro.getMessage());
                }

                if (robos.size() < 2) {

                    System.out.println("E necessario ter pelo menos dois robos cadastrados!");

                } else {

                    System.out.println("Digite o codigo do primeiro robo: ");
                    int codigo1 = e.nextInt();

                    System.out.println("Digite o codigo do segundo robo: ");
                    int codigo2 = e.nextInt();

                    Robo robo1 = buscarRobo(robos, codigo1);
                    Robo robo2 = buscarRobo(robos, codigo2);

                    if (robo1 == null || robo2 == null) {

                        System.out.println("Um ou os dois robos nao foram encontrados!");

                    } else if (codigo1 == codigo2) {

                        System.out.println("Os robos precisam ser diferentes!");

                    } else if (robo1.getEnergia() < 30 || robo2.getEnergia() < 30) {

                        System.out.println("Os dois robos precisam ter pelo menos 30 de energia!");

                    } else {

                        // O combate acontece em copias dos robos
                        Robo copia1 = copiarRobo(robo1);
                        Robo copia2 = copiarRobo(robo2);

                        realizarCombate(copia1, copia2);

                        try {
                            dao.atualizarCombate(copia1, copia2);
                            robos = dao.listar();

                            System.out.println("Resultado do combate salvo no banco!");

                        } catch (SQLException erro) {
                            System.out.println("Erro ao salvar combate: " + erro.getMessage());

                            try {
                                robos = dao.listar();
                            } catch (SQLException erroBanco) {
                                System.out.println("Erro ao recarregar robos: " + erroBanco.getMessage());
                            }
                        }
                    }
                }

            } else if (opcao == 4) {

                try {
                    robos = dao.listar();
                } catch (SQLException erro) {
                    System.out.println("Erro ao carregar robos: " + erro.getMessage());
                }

                System.out.println("Digite o codigo do robo: ");
                int codigo = e.nextInt();

                Robo robo = buscarRobo(robos, codigo);

                if (robo == null) {

                    System.out.println("Robo nao encontrado!");

                } else if (robo.getEnergia() == 100) {

                    System.out.println("O robo ja esta com energia maxima!");

                } else {

                    System.out.println("Energia atual: " + robo.getEnergia());
                    System.out.println("Quanto de energia deseja recuperar?");

                    int quantidade = e.nextInt();

                    if (quantidade <= 0) {

                        System.out.println("Quantidade invalida!");

                    } else {

                        Robo copia = copiarRobo(robo);
                        copia.recuperarEnergia(quantidade);

                        try {
                            dao.atualizar(copia);
                            robos = dao.listar();

                            System.out.println("Energia recuperada com sucesso!");
                            System.out.println("Nova energia: " + copia.getEnergia());

                        } catch (SQLException erro) {
                            System.out.println("Erro ao salvar recuperacao: " + erro.getMessage());

                            try {
                                robos = dao.listar();
                            } catch (SQLException erroBanco) {
                                System.out.println("Erro ao recarregar robos: " + erroBanco.getMessage());
                            }
                        }
                    }
                }

            } else if (opcao == 5) {

                try {
                    robos = dao.listar();
                } catch (SQLException erro) {
                    System.out.println("Erro ao carregar robos: " + erro.getMessage());
                }

                ArrayList<Robo> participantes = new ArrayList<>();

                for (int i = 0; i < robos.size(); i++) {
                    if (robos.get(i).getEnergia() >= 30) {
                        participantes.add(robos.get(i));
                    }
                }

                if (participantes.size() == 0) {

                    System.out.println("Nenhum robo possui energia suficiente para participar!");

                } else {

                    System.out.println("\n===== RODADA GERAL =====");

                    boolean rodadaConcluida = true;

                    for (int i = 0; i + 1 < participantes.size(); i += 2) {

                        Robo robo1 = copiarRobo(participantes.get(i));
                        Robo robo2 = copiarRobo(participantes.get(i + 1));

                        System.out.println("\nCombate: " + robo1.getNome()
                                + " contra " + robo2.getNome());

                        realizarCombate(robo1, robo2);

                        try {
                            dao.atualizarCombate(robo1, robo2);
                            robos = dao.listar();

                            System.out.println("Combate salvo no banco!");

                        } catch (SQLException erro) {

                            System.out.println("Falha ao salvar combate: " + erro.getMessage());
                            System.out.println("A rodada geral foi interrompida.");

                            rodadaConcluida = false;

                            try {
                                robos = dao.listar();
                            } catch (SQLException erroBanco) {
                                System.out.println("Erro ao recarregar robos: " + erroBanco.getMessage());
                            }

                            break;
                        }
                    }

                    // O ultimo robo recebe um ponto se ficar sem adversario
                    if (rodadaConcluida && participantes.size() % 2 != 0) {

                        Robo ultimo = participantes.get(participantes.size() - 1);

                        try {
                            dao.adicionarPonto(ultimo.getCodigo());
                            robos = dao.listar();

                            System.out.println(ultimo.getNome()
                                    + " recebeu 1 ponto por ficar sem adversario.");

                        } catch (SQLException erro) {
                            System.out.println("Erro ao registrar ponto de folga: "
                                    + erro.getMessage());

                            try {
                                robos = dao.listar();
                            } catch (SQLException erroBanco) {
                                System.out.println("Erro ao recarregar robos: " + erroBanco.getMessage());
                            }
                        }
                    }

                    if (rodadaConcluida) {
                        System.out.println("\nRodada geral finalizada!");
                    }
                }

            } else if (opcao == 6) {

                try {
                    robos = dao.listar();

                    if (robos.isEmpty()) {

                        System.out.println("Nenhum robo cadastrado!");

                    } else {

                        // Organiza os robos por pontos e depois por vitorias
                        for (int i = 0; i < robos.size() - 1; i++) {

                            for (int j = 0; j < robos.size() - 1 - i; j++) {

                                Robo robo1 = robos.get(j);
                                Robo robo2 = robos.get(j + 1);

                                boolean trocar = false;

                                if (robo1.getPontos() < robo2.getPontos()) {
                                    trocar = true;

                                } else if (robo1.getPontos() == robo2.getPontos()
                                        && robo1.getVitorias() < robo2.getVitorias()) {
                                    trocar = true;

                                } else if (robo1.getPontos() == robo2.getPontos()
                                        && robo1.getVitorias() == robo2.getVitorias()
                                        && robo1.getCodigo() > robo2.getCodigo()) {
                                    trocar = true;
                                }

                                if (trocar) {
                                    robos.set(j, robo2);
                                    robos.set(j + 1, robo1);
                                }
                            }
                        }

                        System.out.println("\n===== CLASSIFICACAO GERAL =====");

                        for (int i = 0; i < robos.size(); i++) {

                            Robo robo = robos.get(i);

                            System.out.println((i + 1) + " - " + robo.getNome()
                                    + " | Pontos: " + robo.getPontos()
                                    + " | Vitorias: " + robo.getVitorias()
                                    + " | Derrotas: " + robo.getDerrotas()
                                    + " | Empates: " + robo.getEmpates());
                        }
                    }

                } catch (SQLException erro) {
                    System.out.println("Erro ao gerar classificacao: " + erro.getMessage());
                }

            } else if (opcao == 7) {

                try {
                    robos = dao.listar();

                    int totalVitorias = 0;
                    int totalDerrotas = 0;
                    int totalEmpates = 0;
                    int totalPontos = 0;
                    int energiaTotal = 0;

                    int ofensivos = 0;
                    int defensivos = 0;
                    int equilibrados = 0;

                    for (int i = 0; i < robos.size(); i++) {

                        Robo robo = robos.get(i);

                        totalVitorias += robo.getVitorias();
                        totalDerrotas += robo.getDerrotas();
                        totalEmpates += robo.getEmpates();
                        totalPontos += robo.getPontos();
                        energiaTotal += robo.getEnergia();

                        if (robo.getTipo().equals("Ofensivo")) {
                            ofensivos++;

                        } else if (robo.getTipo().equals("Defensivo")) {
                            defensivos++;

                        } else {
                            equilibrados++;
                        }
                    }

                    System.out.println("\n===== ESTATISTICAS DO CAMPEONATO =====");
                    System.out.println("Total de robos: " + robos.size());
                    System.out.println("Robos ofensivos: " + ofensivos);
                    System.out.println("Robos defensivos: " + defensivos);
                    System.out.println("Robos equilibrados: " + equilibrados);
                    System.out.println("Total de vitorias: " + totalVitorias);
                    System.out.println("Total de derrotas: " + totalDerrotas);
                    System.out.println("Total de empates: " + totalEmpates);
                    System.out.println("Total de pontos: " + totalPontos);

                    if (robos.size() > 0) {
                        double mediaEnergia = (double) energiaTotal / robos.size();
                        System.out.println("Media de energia: " + mediaEnergia);
                    }

                } catch (SQLException erro) {
                    System.out.println("Erro ao consultar estatisticas: " + erro.getMessage());
                }

            } else if (opcao == 8) {

                System.out.println("Programa encerrado!");

            } else {

                System.out.println("Opcao invalida!");
            }
        }

        e.close();
    }

    // Procura um robo pelo codigo
    public static Robo buscarRobo(ArrayList<Robo> robos, int codigo) {

        for (int i = 0; i < robos.size(); i++) {
            if (robos.get(i).getCodigo() == codigo) {
                return robos.get(i);
            }
        }

        return null;
    }

    // Cria uma copia do robo mantendo todos os seus dados
    public static Robo copiarRobo(Robo robo) {

        if (robo.getTipo().equals("Ofensivo")) {

            return new RoboOfensivo(
                    robo.getCodigo(), robo.getNome(), robo.getAtaque(),
                    robo.getDefesa(), robo.getEnergia(), robo.getVitorias(),
                    robo.getDerrotas(), robo.getEmpates(), robo.getPontos());

        } else if (robo.getTipo().equals("Defensivo")) {

            return new RoboDefensivo(
                    robo.getCodigo(), robo.getNome(), robo.getAtaque(),
                    robo.getDefesa(), robo.getEnergia(), robo.getVitorias(),
                    robo.getDerrotas(), robo.getEmpates(), robo.getPontos());

        } else {

            return new RoboEquilibrado(
                    robo.getCodigo(), robo.getNome(), robo.getAtaque(),
                    robo.getDefesa(), robo.getEnergia(), robo.getVitorias(),
                    robo.getDerrotas(), robo.getEmpates(), robo.getPontos());
        }
    }

    public static void realizarCombate(Robo robo1, Robo robo2) {

        // O robo com menos pontos comeca
        if (robo1.getPontos() > robo2.getPontos()) {

            Robo auxiliar = robo1;
            robo1 = robo2;
            robo2 = auxiliar;

        } else if (robo1.getPontos() == robo2.getPontos()
                && robo1.getCodigo() > robo2.getCodigo()) {

            Robo auxiliar = robo1;
            robo1 = robo2;
            robo2 = auxiliar;
        }

        System.out.println("\n===== COMBATE =====");
        System.out.println(robo1.getNome() + " comeca atacando!");

        boolean combateTerminou = false;

        for (int rodada = 1; rodada <= 5 && !combateTerminou; rodada++) {

            System.out.println("\n--- Rodada " + rodada + " ---");

            int dano = robo1.calcularDano(robo2, rodada);
            robo2.receberDano(dano);

            System.out.println(robo1.getNome() + " atacou " + robo2.getNome());
            System.out.println("Dano causado: " + dano);
            System.out.println("Energia de " + robo2.getNome() + ": " + robo2.getEnergia());

            if (robo2.getEnergia() == 0) {

                System.out.println(robo2.getNome() + " chegou a 0 de energia!");
                combateTerminou = true;

            } else {

                int danoSegundo = robo2.calcularDano(robo1, rodada);
                robo1.receberDano(danoSegundo);

                System.out.println(robo2.getNome() + " atacou " + robo1.getNome());
                System.out.println("Dano causado: " + danoSegundo);
                System.out.println("Energia de " + robo1.getNome() + ": " + robo1.getEnergia());

                if (robo1.getEnergia() == 0) {
                    System.out.println(robo1.getNome() + " chegou a 0 de energia!");
                    combateTerminou = true;
                }
            }
        }

        if (robo1.getEnergia() > robo2.getEnergia()) {

            robo1.registrarVitoria();
            robo2.registrarDerrota();

            System.out.println("\nVencedor: " + robo1.getNome());

        } else if (robo2.getEnergia() > robo1.getEnergia()) {

            robo2.registrarVitoria();
            robo1.registrarDerrota();

            System.out.println("\nVencedor: " + robo2.getNome());

        } else {

            robo1.registrarEmpate();
            robo2.registrarEmpate();

            System.out.println("\nResultado: EMPATE!");
        }
    }
}
