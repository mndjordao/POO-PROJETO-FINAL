import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Carro> carros = new ArrayList<>();
    private static List<Moto> motos = new ArrayList<>();
    private static List<Caminhao> caminhoes = new ArrayList<>();
    private static List<Pessoa> clientes = new ArrayList<>();
    private static List<Venda> vendas = new ArrayList<>();

    public static void main(String[] args) {
        Carro carro = new Carro("Chevrolet", "Onix", 2015, "Prata", 45000, 5, "Flex", 200);
        Moto moto = new Moto("Kawasaky", "Ninja 900", 2019, "Verde", 55000, 900, true, "Esportiva"); // Corrigido Categoria
        Caminhao caminhao = new Caminhao("Volvo", "Volvo FH", 2025, "Prata", 899000, "Carreta", "Bitruck", "Leito", 0, 55); // Carga inicial 0
        Pessoa pessoa = new Pessoa("Leonardo", 52, "Rua 1 n123", "1138325599", "leo@email.com", 192, 98.4);

        carros.add(carro);
        motos.add(moto);
        caminhoes.add(caminhao);
        clientes.add(pessoa);

        Scanner scanner = new Scanner(System.in);
        int escolha = -1; 
        do {
            try {
                System.out.println(" ### Menu Concessionaria ###");
                System.out.println("1 - Mostrar Veiculos");
                System.out.println("2 - Comprar Veiculo (Cadastrar no estoque)");
                System.out.println("3 - Vender Veiculo");
                System.out.println("4 - Cadastrar um cliente");
                System.out.println("5 - Gerar relatorio de vendas");
                System.out.println("6 - Mostrar Clientes");
                System.out.println("7 - Sugerir Veículo por Biotipo");
                System.out.println("8 - Carregar Caminhão");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");
                escolha = scanner.nextInt();
                scanner.nextLine();
                System.out.println();

                switch (escolha) {
                    case 1: mostrarVeiculos(); 
                        break;
                    case 2: comprarVeiculo(scanner); 
                        break;
                    case 3: venderVeiculo(scanner); 
                        break;
                    case 4: cadastrarCliente(scanner); 
                        break;
                    case 5: gerarRelatorio(); 
                        break;
                    case 6: mostrarClientes(); 
                        break;
                    case 7: sugerirVeiculoPorBiotipo(scanner); 
                        break;
                    case 8: carregarCaminhao(scanner);
                        break;
                    case 0: System.out.println("Fechando o programa.");
                        break;
                    default: System.out.println("Opção invalida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada invalida. Por favor, digite um número.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            }
        } while (escolha != 0);

        scanner.close();
    }

    private static void mostrarVeiculos() {
        mostrarCarros();
        System.out.println("----------------------------------");
        mostrarMotos();
        System.out.println("----------------------------------");
        mostrarCaminhoes();
        System.out.println("----------------------------------");
    }

    private static <T extends Veiculo> void exibirListaEspecifica(List<T> lista, String tipoVeiculo) {
        String titulo = "### Lista de " + tipoVeiculo + (tipoVeiculo.endsWith("o") ? "s" : "es") + " ###";
        if (tipoVeiculo.equals("Caminhao")) titulo = "### Lista de Caminhões ###";

        if (!lista.isEmpty()) {
            System.out.println(titulo);
            for (int i = 0; i < lista.size(); i++) {
                T veiculo = lista.get(i);
                System.out.println((i + 1) + " - " + veiculo.getModelo() + " - " + veiculo.getAno());
            }
        } else {
            System.out.println("Nenhum " + tipoVeiculo.toLowerCase() + " foi encontrado!");
        }
    }

    private static void mostrarCarros() { exibirListaEspecifica(carros, "Carro"); }
    private static void mostrarMotos() { exibirListaEspecifica(motos, "Moto"); }
    private static void mostrarCaminhoes() { exibirListaEspecifica(caminhoes, "Caminhao"); }
    private static void mostrarClientes() {
        if (!clientes.isEmpty()) {
            System.out.println("### Lista de Clientes ###");
            for (int i = 0; i < clientes.size(); i++) {
                Pessoa cliente = clientes.get(i);
                System.out.println((i + 1) + " - " + cliente.getNome() + " - " + cliente.getTelefone());
            }
        } else {
            System.out.println("Nenhum cliente foi encontrado!");
        }
    }

    private static void comprarVeiculo(Scanner scanner) {
        try {
            System.out.println("### Compra de Veiculo (Novo Cadastro) ###");
            int escolha;

            System.out.println("Qual novo veiculo deseja cadastrar?");
            System.out.println("1 -          Carro");
            System.out.println("2 -           Moto");
            System.out.println("3 -       Caminhão");
            System.out.println("0 - Voltar ao menu");
            escolha = scanner.nextInt();
            scanner.nextLine();

            if (escolha == 0) return;

            System.out.print("Digite a marca do veículo: "); String marca = scanner.nextLine();
            System.out.print("Digite o modelo do veículo: "); String modelo = scanner.nextLine();
            System.out.print("Digite o ano do veículo: "); int ano = scanner.nextInt(); scanner.nextLine();
            System.out.print("Digite a cor do veículo: "); String cor = scanner.nextLine();
            System.out.print("Digite o preço (custo) do veículo: R$"); double preco = scanner.nextDouble(); scanner.nextLine();

            switch (escolha) {
                case 1:
                    System.out.print("Digite o numero de portas veículo: "); int nPortar = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Digite o tipo de combustivel: "); String tipoCombustivel = scanner.nextLine();
                    System.out.print("Digite a capacidade do porta malas (L): "); int capacidadePortaMalas = scanner.nextInt(); scanner.nextLine();
                    Carro carro = new Carro(marca, modelo, ano, cor, preco, nPortar, tipoCombustivel, capacidadePortaMalas);
                    carros.add(carro);
                    System.out.println("Carro modelo: " + modelo + ", cadastrado com sucesso!");
                    break;
                case 2:
                    System.out.print("Digite as cilindradas do veiculo: "); int cilindradas = scanner.nextInt(); scanner.nextLine();
                    System.out.print("O veiculo possui partida eletrica? (S/N): "); String partida = scanner.nextLine();
                    boolean partidaEletrica = partida.equalsIgnoreCase("S"); 
                    System.out.print("Digite a categoria do veiculo (Ex: Urbana, Esportiva): "); String categoria = scanner.nextLine();
                    Moto moto = new Moto(marca, modelo, ano, cor, preco, cilindradas, partidaEletrica, categoria);
                    motos.add(moto);
                    System.out.println("Moto modelo: " + modelo + ", cadastrada com sucesso!");
                    break;
                case 3:
                    System.out.print("Digite o tipo de carroceria (ex: bau, caçamba): "); String tipoCarroceria = scanner.nextLine();
                    System.out.print("Digite o tipo de caminhão (ex: toco, truck): "); String tipoCaminhao = scanner.nextLine();
                    System.out.print("Digite o tipo de cabine (ex: simples, leito): "); String tipoCabine = scanner.nextLine();
                    System.out.print("Digite a capacidade de carga (toneladas): "); int capacidadeCarga = scanner.nextInt(); scanner.nextLine();
                    Caminhao caminhao = new Caminhao(marca, modelo, ano, cor, preco, tipoCarroceria, tipoCaminhao, tipoCabine, 0, capacidadeCarga);
                    caminhoes.add(caminhao);
                    System.out.println("Caminhão modelo: " + modelo + ", cadastrado com sucesso!");
                    break;
                default:
                    System.out.println("Opção invalida."); 
            }

        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada invalida. Certifique-se de inserir os dados corretamente!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Erro inesperado ao comprar veículo: " + e.getMessage());
        }
    }

    private static void venderVeiculo(Scanner scanner) {
        try {
            if (clientes.isEmpty()) {
                System.out.println("Não há clientes cadastrados! Cadastre um cliente primeiro.");
                return; 
            }
            if (carros.isEmpty() && motos.isEmpty() && caminhoes.isEmpty()) {
                System.out.println("Não há veículos no estoque para vender! Cadastre um veículo primeiro.");
                return; 
            }

            mostrarClientes();
            System.out.print("Selecione o cliente (pelo número): ");
            int clienteIndex = scanner.nextInt() - 1; scanner.nextLine();
            if (clienteIndex < 0 || clienteIndex >= clientes.size()) {
                System.out.println("Erro: Índice de cliente inválido."); return;
            }
            Pessoa comprador = clientes.get(clienteIndex);


            System.out.print("Informe o valor da venda: R$");
            double valor = scanner.nextDouble(); scanner.nextLine();
            if (valor <= 0) {
                 System.out.println("Erro: O valor da venda deve ser positivo."); return;
            }

            System.out.println("Qual veiculo deseja vender?");
            if (!carros.isEmpty()) System.out.println("1 - Carro");
            if (!motos.isEmpty()) System.out.println("2 - Moto");
            if (!caminhoes.isEmpty()) System.out.println("3 - Caminhão");
            System.out.print("Escolha o tipo: ");
            int escolha = scanner.nextInt(); scanner.nextLine();

            Veiculo veiculoParaVenda = null;
            int veiculoIndex = -1;

            switch (escolha) {
                case 1:
                    if (carros.isEmpty()) { System.out.println("Não há carros no estoque."); return; }
                    mostrarCarros();
                    System.out.print("Selecione o carro (pelo número): ");
                    veiculoIndex = scanner.nextInt() - 1; scanner.nextLine();
                    if (veiculoIndex < 0 || veiculoIndex >= carros.size()) { System.out.println("Erro: Índice inválido."); return; }
                    veiculoParaVenda = carros.get(veiculoIndex);
                    carros.remove(veiculoIndex); 
                    break;
                case 2:
                    if (motos.isEmpty()) { System.out.println("Não há motos no estoque."); return; }
                    mostrarMotos();
                    System.out.print("Selecione a moto (pelo número): ");
                    veiculoIndex = scanner.nextInt() - 1; scanner.nextLine();
                    if (veiculoIndex < 0 || veiculoIndex >= motos.size()) { System.out.println("Erro: Índice inválido."); return; }
                    veiculoParaVenda = motos.get(veiculoIndex);
                    motos.remove(veiculoIndex);
                    break;
                case 3:
                    if (caminhoes.isEmpty()) { System.out.println("Não há caminhões no estoque."); return; }
                    mostrarCaminhoes();
                    System.out.print("Selecione o caminhão (pelo número): ");
                    veiculoIndex = scanner.nextInt() - 1; scanner.nextLine();
                    if (veiculoIndex < 0 || veiculoIndex >= caminhoes.size()) { System.out.println("Erro: Índice inválido."); return; }
                    veiculoParaVenda = caminhoes.get(veiculoIndex);
                    caminhoes.remove(veiculoIndex);
                    break;
                default:
                    System.out.println("Tipo de veículo inválido.");
                    return;
            }

            if (veiculoParaVenda != null) {
                Venda novaVenda = new Venda(veiculoParaVenda, comprador, valor, LocalDateTime.now());
                vendas.add(novaVenda);
                System.out.println("Venda do " + veiculoParaVenda.getModelo() + " para " + comprador.getNome() + " executada com sucesso!");
            }

        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada invalida. Certifique-se de inserir os dados corretamente!");
            scanner.nextLine();
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erro: Indice invalido. Certifique-se de escolher uma opção correta!");
        } catch (Exception e) {
            System.out.println("Erro inesperado ao vender veículo: " + e.getMessage());
        }
    }

    private static void cadastrarCliente(Scanner scanner) {
        try {
            System.out.println("### Cadastro de Cliente ###");
            System.out.print("Digite o nome do cliente: "); String nome = scanner.nextLine();
            System.out.print("Digite a idade do cliente: "); int idade = scanner.nextInt(); scanner.nextLine();
            if (idade < 18) throw new ClienteMenorDeIdadeException("Cliente deve ter 18 anos ou mais.");
            System.out.print("Digite o endereço do cliente: "); String endereco = scanner.nextLine();
            System.out.print("Digite um telefone para contato do cliente: "); String telefone = scanner.nextLine();
            System.out.print("Digite o email do cliente: "); String email = scanner.nextLine();
            System.out.print("Digite a altura do cliente (em CM, ex: 180): "); double altura = scanner.nextDouble(); scanner.nextLine();
            System.out.print("Digite o peso do cliente (ex: 75.5): "); double peso = scanner.nextDouble(); scanner.nextLine();
            Pessoa novoCliente = new Pessoa(nome, idade, endereco, telefone, email, altura, peso);
            clientes.add(novoCliente);
            System.out.println("O cliente: " + nome + ", foi cadastrado com sucesso!");
        } catch (ClienteMenorDeIdadeException e) {
            System.out.println("Erro no cadastro: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada invalida. Certifique-se de inserir os dados corretamente!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Erro inesperado ao cadastrar cliente: " + e.getMessage());
        }
    }

    private static void gerarRelatorio() {
        if (vendas.isEmpty()) {
            System.out.println("Não existem vendas cadastradas!");
        } else {
            System.out.println("### Relatorio de vendas ###");
            double lucroTotal = 0.0;
            for (Venda venda : vendas) {
                double custoVeiculo = venda.getVeiculo().getPreco();
                double valorVenda = venda.getValor();
                double lucro = valorVenda - custoVeiculo;
                lucroTotal += lucro;
                System.out.println("Data:                  " + venda.getDataVenda()); // Melhor formato de data seria bom
                System.out.println("Veiculo:               " + venda.getVeiculo().getModelo() + " - " + venda.getVeiculo().getAno());
                System.out.println("Comprador:             " + venda.getComprador().getNome() + " - " + venda.getComprador().getTelefone());
                System.out.println("Custo do Veículo:   R$ " + String.format("%.2f", custoVeiculo));
                System.out.println("Valor da Venda:     R$ " + String.format("%.2f", valorVenda));
                System.out.println(lucro >= 0 ? "Lucro da Transação: R$ " + String.format("%.2f", lucro)
                                              : "Prejuízo na Transação: R$ " + String.format("%.2f", Math.abs(lucro)));
                System.out.println("----------------------------------------------------------------");
            }
            System.out.println("================================================================");
            System.out.println("Desempenho Financeiro Total: R$ " + String.format("%.2f", lucroTotal));
            System.out.println("================================================================");
        }
    }

    private static void sugerirVeiculoPorBiotipo(Scanner scanner) {
        if (clientes.isEmpty()) { System.out.println("É necessário cadastrar um cliente primeiro."); return; }
        if (carros.isEmpty() && motos.isEmpty() && caminhoes.isEmpty()) { System.out.println("Não há veículos no estoque para sugerir."); return; }
        try {
            System.out.println("### Sugestão por Biotipo ###");
            mostrarClientes();
            System.out.print("Selecione o cliente para análise (pelo número): ");
            int indiceCliente = scanner.nextInt() - 1; scanner.nextLine();
             if (indiceCliente < 0 || indiceCliente >= clientes.size()) { System.out.println("Erro: Índice inválido."); return; }
            Pessoa cliente = clientes.get(indiceCliente);
            double alturaCm = cliente.getAltura(); double peso = cliente.getPeso();
            if (alturaCm <= 0) { System.out.println("Altura do cliente (" + alturaCm + ") inválida."); return; }
            double alturaM = alturaCm / 100.0; double imc = peso / (alturaM * alturaM);
            System.out.println(" Análise do Cliente: " + cliente.getNome() + " (IMC: " + String.format("%.2f", imc) + ") ");
            if (imc > 29 || alturaCm > 190) {
                System.out.println(" Sugestão: Veículos espaçosos e confortáveis.");
                if (!caminhoes.isEmpty()) System.out.println("   - Caminhões (cabine leito).");
                if (!carros.isEmpty()) System.out.println("   - Carros (SUVs/Sedans Grandes).");
                if (!motos.isEmpty()) System.out.println("   - Motos (modelos maiores/Custom).");
            } else if (imc >= 18.5 && imc <= 25) {
                System.out.println(" Sugestão: Veículos ágeis e esportivos.");
                if (!motos.isEmpty()) System.out.println("   - Motos (esportivas/urbanas).");
                if (!carros.isEmpty()) System.out.println("   - Carros (compactos/esportivos).");
            } else {
                System.out.println(" Sugestão: Biotipo versátil. Todos os tipos são adequados.");
            }
        } catch (InputMismatchException e) { System.out.println("Erro: Entrada invalida. Digite um NÚMERO."); scanner.nextLine();
        } catch (IndexOutOfBoundsException e) { System.out.println("Erro: Cliente não encontrado.");
        } catch (Exception e) { System.out.println("Erro inesperado na sugestão: " + e.getMessage()); }
    }

    private static void carregarCaminhao(Scanner scanner) {
        if (caminhoes.isEmpty()) { System.out.println("Não há caminhões cadastrados para carregar."); return; }
        try {
            System.out.println("### Carregar Caminhão ###");
            mostrarCaminhoes();
            System.out.print("Selecione o caminhão para carregar (pelo número): ");
            int indice = scanner.nextInt() - 1; scanner.nextLine();
            if (indice < 0 || indice >= caminhoes.size()) { System.out.println("Erro: Índice inválido."); return; }
            Caminhao caminhao = caminhoes.get(indice);
            System.out.println("Caminhão selecionado: " + caminhao.getModelo() + " (Capacidade: " + caminhao.getCapacidadeCarga() + "t | Carga Atual: " + caminhao.getCargaAtual() + "t)");
            System.out.print("Digite o peso (toneladas) para adicionar: ");
            int pesoParaCarregar = scanner.nextInt(); scanner.nextLine();
            caminhao.carregar(pesoParaCarregar); 
            System.out.println("Carga adicionada com sucesso! Nova carga atual: " + caminhao.getCargaAtual() + "t");
        } catch (SobreCargaException e) { System.out.println("ERRO AO CARREGAR: " + e.getMessage());
        } catch (InputMismatchException e) { System.out.println("Erro: Entrada invalida. Digite um número."); scanner.nextLine();
        } catch (IndexOutOfBoundsException e) { System.out.println("Erro: Caminhão não encontrado.");
        } catch (Exception e) { System.out.println("Erro inesperado ao carregar: " + e.getMessage()); }
    }
}