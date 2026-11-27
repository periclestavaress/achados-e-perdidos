package br.edu.poo.m0030.service;

import br.edu.poo.m0030.dao.ResponsavelDAO;
import br.edu.poo.m0030.dao.ObjetoDAO;
import br.edu.poo.m0030.model.Responsavel;
import br.edu.poo.m0030.model.Objeto;
import br.edu.poo.m0030.api.ViaCepService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE ACHADOS E PERDIDOS =====");
            System.out.println("1 - Gerenciar responsáveis");
            System.out.println("2 - Gerenciar objetos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    menuResponsaveis(scanner);
                    break;

                case 2:
                    menuObjetos(scanner);
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    // MENU DE RESPONSÁVEIS
    public static void menuResponsaveis(Scanner scanner) {

        ResponsavelDAO dao = new ResponsavelDAO();

        int opcao;

        do {
            System.out.println("\n===== GERENCIAR RESPONSÁVEIS =====");
            System.out.println("1 - Cadastrar responsável");
            System.out.println("2 - Listar responsáveis");
            System.out.println("3 - Atualizar responsável");
            System.out.println("4 - Excluir responsável");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    String nome = lerTextoObrigatorio(scanner, "Nome: ");

                    String telefone = lerTelefone(scanner);

                    String email = lerEmail(scanner);

                    Responsavel responsavel = new Responsavel(
                            0, nome, telefone, email
                    );

                    dao.cadastrar(responsavel);

                    break;

                case 2:
                    List<Responsavel> responsaveis = dao.listar();

                    System.out.println("\n===== RESPONSÁVEIS CADASTRADOS =====");

                    for (Responsavel r : responsaveis) {
                        System.out.println(
                                "ID: " + r.getId()
                                        + " | Nome: " + r.getNome()
                                        + " | Telefone: " + r.getTelefone()
                                        + " | E-mail: " + r.getEmail()
                        );
                    }
                    break;

                case 3:

                    List<Responsavel> listaResponsaveisAtualizacao = dao.listar();

                    if (listaResponsaveisAtualizacao.isEmpty()) {
                        System.out.println("Nenhum responsável cadastrado para atualizar!");
                        break;
                    }

                    System.out.println("\n===== RESPONSÁVEIS CADASTRADOS =====");

                    for (Responsavel r : listaResponsaveisAtualizacao) {
                        System.out.println(
                                "ID: " + r.getId()
                                        + " | Nome: " + r.getNome()
                                        + " | Telefone: " + r.getTelefone()
                        );
                    }

                    System.out.print("\nDigite o ID do responsável que deseja atualizar: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("ID inválido! Digite apenas números.");
                        scanner.nextLine();
                        break;
                    }

                    int idAtualizar = scanner.nextInt();
                    scanner.nextLine();

                    Responsavel responsavelEncontrado = null;

                    for (Responsavel r : listaResponsaveisAtualizacao) {
                        if (r.getId() == idAtualizar) {
                            responsavelEncontrado = r;
                            break;
                        }
                    }

                    if (responsavelEncontrado == null) {
                        System.out.println("Responsável não encontrado!");
                        break;
                    }

                    System.out.print("Novo nome: ");
                    String novoNome = scanner.nextLine();

                    if (novoNome.trim().isEmpty()) {
                        System.out.println("O nome não pode ficar vazio!");
                        break;
                    }

                    System.out.print("Novo telefone: ");
                    String novoTelefone = scanner.nextLine();

                    novoTelefone = novoTelefone.replaceAll("[^0-9]", "");

                    if (!novoTelefone.matches("[0-9]{11}")) {
                        System.out.println("Telefone inválido! Digite DDD e celular com 9 dígitos.");
                        break;
                    }

                    System.out.print("Novo e-mail: ");
                    String novoEmail = scanner.nextLine();

                    if (novoEmail.trim().isEmpty() ||
                            !novoEmail.matches("^[\\w.+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                        System.out.println("E-mail inválido!");
                        break;
                    }

                    Responsavel responsavelAtualizado = new Responsavel(
                            idAtualizar, novoNome, novoTelefone, novoEmail
                    );

                    dao.atualizar(responsavelAtualizado);
                    break;
                case 4:
                    System.out.print("Digite o ID do responsável que deseja excluir: ");
                    int idExcluir = scanner.nextInt();
                    scanner.nextLine();

                    dao.excluir(idExcluir);
                    break;

                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // MENU DE OBJETOS
    public static void menuObjetos(Scanner scanner) {

        ObjetoDAO objetoDAO = new ObjetoDAO();
        ResponsavelDAO responsavelDAO = new ResponsavelDAO();

        int opcao;

        do {
            System.out.println("1 - Cadastrar objeto perdido");
            System.out.println("2 - Cadastrar objeto encontrado");
            System.out.println("3 - Listar objetos");
            System.out.println("4 - Excluir objeto");
            System.out.println("5 - Atualizar objeto");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    cadastrarObjeto(scanner, objetoDAO, responsavelDAO, "PERDIDO");
                    break;

                case 2:
                    cadastrarObjeto(scanner, objetoDAO, responsavelDAO, "ENCONTRADO");
                    break;

                case 3:
                    List<Objeto> objetos = objetoDAO.listar();

                    System.out.println("\n===== OBJETOS CADASTRADOS =====");

                    if (objetos.isEmpty()) {
                        System.out.println("Nenhum objeto cadastrado.");
                    }

                    for (Objeto o : objetos) {

                        System.out.println("\n------------------------------");
                        System.out.println("ID: " + o.getId());
                        System.out.println("Nome: " + o.getNome());
                        System.out.println("Descrição: " + o.getDescricao());
                        System.out.println("Tipo: " + o.getTipo());
                        System.out.println("Categoria: " + o.getCategoria());
                        System.out.println("Local: " + o.getLocalEncontrado());

                        System.out.println("\n--- CONTATO DO RESPONSÁVEL ---");
                        System.out.println("Nome: " + o.getResponsavel().getNome());
                        System.out.println("Telefone: " + o.getResponsavel().getTelefone());
                        System.out.println("E-mail: " + o.getResponsavel().getEmail());

                        System.out.println("------------------------------");
                    }

                    break;

                case 4:
                    System.out.print("Digite o ID do objeto que deseja excluir: ");
                    int idExcluir = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Tem certeza que deseja excluir? (S/N): ");
                    String confirmacao = scanner.nextLine();

                    if (confirmacao.equalsIgnoreCase("S")) {
                        objetoDAO.excluir(idExcluir);
                    } else {
                        System.out.println("Exclusão cancelada!");
                    }

                    break;

                case 5:
                    atualizarObjeto(scanner, objetoDAO, responsavelDAO);
                    break;

                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // CADASTRAR OBJETO PERDIDO OU ENCONTRADO
    public static void cadastrarObjeto(
            Scanner scanner,
            ObjetoDAO objetoDAO,
            ResponsavelDAO responsavelDAO,
            String tipo) {

        System.out.println("\n===== CADASTRAR OBJETO " + tipo + " =====");

        System.out.print("Nome do objeto: ");
        String nome = scanner.nextLine();

        if (nome.trim().isEmpty()) {
            System.out.println("O nome do objeto não pode ficar vazio!");
            return;
        }

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        if (descricao.trim().isEmpty()) {
            System.out.println("A descrição não pode ficar vazia!");
            return;
        }

        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();

        if (categoria.trim().isEmpty()) {
            System.out.println("A categoria não pode ficar vazia!");
            return;
        }

        String local = null;

        while (local == null) {

            System.out.print("Digite o CEP do local: ");
            String cep = scanner.nextLine();

            try {

                local = ViaCepService.consultarEndereco(cep);

                if (local == null) {
                    System.out.println("CEP inválido ou não encontrado! Tente novamente.");
                } else {
                    System.out.println("\nEndereço encontrado: " + local);
                }

            } catch (Exception erro) {
                System.out.println("Não foi possível consultar o CEP. Tente novamente.");
            }
        }

        System.out.println("\n===== RESPONSÁVEIS DISPONÍVEIS =====");

        List<Responsavel> responsaveis = responsavelDAO.listar();

        if (responsaveis.isEmpty()) {
            System.out.println("Nenhum responsável cadastrado!");
            System.out.println("Cadastre um responsável antes de cadastrar objetos.");
            return;
        }

        for (Responsavel r : responsaveis) {
            System.out.println(
                    "ID: " + r.getId()
                            + " | Nome: " + r.getNome()
            );
        }

        System.out.print("Digite o ID do responsável pelo objeto: ");

        if (!scanner.hasNextInt()) {
            System.out.println("ID inválido! Digite apenas números.");
            scanner.nextLine();
            return;
        }

        int idResponsavel = scanner.nextInt();
        scanner.nextLine();

        Responsavel responsavelSelecionado = null;

        for (Responsavel r : responsaveis) {
            if (r.getId() == idResponsavel) {
                responsavelSelecionado = r;
                break;
            }
        }

        if (responsavelSelecionado != null) {

            Objeto objeto = new Objeto(
                    0,
                    nome,
                    descricao,
                    categoria,
                    local,
                    tipo,
                    responsavelSelecionado
            );

            objetoDAO.cadastrar(objeto);

        } else {
            System.out.println("Responsável não encontrado!");
        }
    }

    // ATUALIZAR OBJETO
    public static void atualizarObjeto(
            Scanner scanner,
            ObjetoDAO objetoDAO,
            ResponsavelDAO responsavelDAO) {

        List<Objeto> objetos = objetoDAO.listar();

        if (objetos.isEmpty()) {
            System.out.println("Nenhum objeto cadastrado para atualizar.");
            return;
        }

        System.out.println("\n===== OBJETOS CADASTRADOS =====");

        for (Objeto o : objetos) {
            System.out.println(
                    "ID: " + o.getId()
                            + " | Nome: " + o.getNome()
                            + " | Tipo: " + o.getTipo()
            );
        }

        System.out.print("\nDigite o ID do objeto que deseja atualizar: ");

        if (!scanner.hasNextInt()) {
            System.out.println("ID inválido! Digite apenas números.");
            scanner.nextLine();
            return;
        }

        int id = scanner.nextInt();
        scanner.nextLine();

        Objeto objetoEncontrado = null;

        for (Objeto o : objetos) {
            if (o.getId() == id) {
                objetoEncontrado = o;
                break;
            }
        }

        if (objetoEncontrado == null) {
            System.out.println("Objeto não encontrado!");
            return;
        }

        System.out.println("\n===== NOVAS INFORMAÇÕES =====");

        System.out.print("Novo nome do objeto: ");
        String nome = scanner.nextLine();

        if (nome.trim().isEmpty()) {
            System.out.println("O nome não pode ficar vazio!");
            return;
        }

        System.out.print("Nova descrição do objeto: ");
        String descricao = scanner.nextLine();

        if (descricao.trim().isEmpty()) {
            System.out.println("A descrição não pode ficar vazia!");
            return;
        }

        System.out.print("Nova categoria do objeto: ");
        String categoria = scanner.nextLine();

        if (categoria.trim().isEmpty()) {
            System.out.println("A categoria não pode ficar vazia!");
            return;
        }

        System.out.print("Novo local onde foi perdido/encontrado: ");
        String local = scanner.nextLine();

        if (local.trim().isEmpty()) {
            System.out.println("O local não pode ficar vazio!");
            return;
        }

        System.out.println("\nTipo do objeto:");
        System.out.println("1 - Perdido");
        System.out.println("2 - Encontrado");
        System.out.print("Escolha: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Opção inválida!");
            scanner.nextLine();
            return;
        }

        int opcaoTipo = scanner.nextInt();
        scanner.nextLine();

        String tipo;

        if (opcaoTipo == 1) {
            tipo = "PERDIDO";
        } else if (opcaoTipo == 2) {
            tipo = "ENCONTRADO";
        } else {
            System.out.println("Tipo inválido! Atualização cancelada.");
            return;
        }

        System.out.println("\n===== RESPONSÁVEIS DISPONÍVEIS =====");

        List<Responsavel> responsaveis = responsavelDAO.listar();

        if (responsaveis.isEmpty()) {
            System.out.println("Nenhum responsável cadastrado!");
            return;
        }

        for (Responsavel r : responsaveis) {
            System.out.println(
                    "ID: " + r.getId()
                            + " | Nome: " + r.getNome()
            );
        }

        System.out.print("Digite o ID do responsável: ");

        if (!scanner.hasNextInt()) {
            System.out.println("ID inválido! Digite apenas números.");
            scanner.nextLine();
            return;
        }

        int idResponsavel = scanner.nextInt();
        scanner.nextLine();

        Responsavel responsavelSelecionado = null;

        for (Responsavel r : responsaveis) {
            if (r.getId() == idResponsavel) {
                responsavelSelecionado = r;
                break;
            }
        }

        if (responsavelSelecionado == null) {
            System.out.println("Responsável não encontrado!");
            return;
        }

        Objeto objetoAtualizado = new Objeto(
                id,
                nome,
                descricao,
                categoria,
                local,
                tipo,
                responsavelSelecionado
        );

        objetoDAO.atualizar(objetoAtualizado);

        System.out.println("Objeto atualizado com sucesso!");
    }
    // LER TEXTO OBRIGATÓRIO
    public static String lerTextoObrigatorio(Scanner scanner, String mensagem) {

        String texto;

        do {
            System.out.print(mensagem);
            texto = scanner.nextLine();

            if (texto.trim().isEmpty()) {
                System.out.println("Esse campo não pode ficar vazio! Tente novamente.");
            }

        } while (texto.trim().isEmpty());

        return texto.trim();
    }

    // LER TELEFONE VÁLIDO
    public static String lerTelefone(Scanner scanner) {

        String telefone;

        while (true) {
            System.out.print("Telefone: ");
            telefone = scanner.nextLine();

            telefone = telefone.replaceAll("[^0-9]", "");

            if (telefone.matches("[0-9]{11}")) {
                return telefone;
            }

            System.out.println("Telefone inválido! Digite DDD e celular com 9 dígitos.");
        }
    }

    // LER E-MAIL VÁLIDO
    public static String lerEmail(Scanner scanner) {

        String email;

        while (true) {
            System.out.print("E-mail: ");
            email = scanner.nextLine();

            if (email.matches("^[\\w.+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                return email;
            }

            System.out.println("E-mail inválido! Digite novamente.");
        }
    }

    // LER NÚMERO INTEIRO
    public static int lerInteiro(Scanner scanner, String mensagem) {

        while (true) {
            System.out.print(mensagem);

            if (scanner.hasNextInt()) {
                int numero = scanner.nextInt();
                scanner.nextLine();
                return numero;
            }

            System.out.println("Valor inválido! Digite apenas números.");
            scanner.nextLine();
        }
    }
}