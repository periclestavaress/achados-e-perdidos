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

            opcao = lerInteiro(scanner, "Escolha uma opção: ");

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

            opcao = lerInteiro(scanner, "Escolha uma opção: ");

            switch (opcao) {
                case 1:

                    String nome = lerTextoValido(scanner, "Nome: ");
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

                    if (responsaveis.isEmpty()) {
                        System.out.println("Nenhum responsável cadastrado.");
                    }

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

                    List<Responsavel> listaAtualizacao = dao.listar();

                    if (listaAtualizacao.isEmpty()) {
                        System.out.println("Nenhum responsável cadastrado para atualizar!");
                        break;
                    }

                    System.out.println("\n===== RESPONSÁVEIS CADASTRADOS =====");

                    for (Responsavel r : listaAtualizacao) {
                        System.out.println(
                                "ID: " + r.getId()
                                        + " | Nome: " + r.getNome()
                        );
                    }

                    int idAtualizar;
                    Responsavel encontrado;

                    // REPETIR ATÉ INFORMAR UM ID EXISTENTE
                    do {
                        idAtualizar = lerInteiro(scanner,
                                "Digite o ID do responsável que deseja atualizar: ");

                        encontrado = null;

                        for (Responsavel r : listaAtualizacao) {
                            if (r.getId() == idAtualizar) {
                                encontrado = r;
                                break;
                            }
                        }

                        if (encontrado == null) {
                            System.out.println("Responsável não encontrado! Digite um ID válido.");
                        }

                    } while (encontrado == null);

                    System.out.println("\n===== NOVOS DADOS =====");

                    String novoNome = lerTextoValido(scanner, "Novo nome: ");
                    String novoTelefone = lerTelefone(scanner);
                    String novoEmail = lerEmail(scanner);

                    Responsavel atualizado = new Responsavel(
                            idAtualizar, novoNome, novoTelefone, novoEmail
                    );

                    dao.atualizar(atualizado);
                    break;

                case 4:

                    List<Responsavel> listaExclusao = dao.listar();

                    if (listaExclusao.isEmpty()) {
                        System.out.println("Nenhum responsável cadastrado para excluir!");
                        break;
                    }

                    System.out.println("\n===== RESPONSÁVEIS CADASTRADOS =====");

                    for (Responsavel r : listaExclusao) {
                        System.out.println(
                                "ID: " + r.getId()
                                        + " | Nome: " + r.getNome()
                        );
                    }

                    int idExcluir = lerInteiro(scanner,
                            "Digite o ID do responsável que deseja excluir: ");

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
            System.out.println("\n===== GERENCIAR OBJETOS =====");
            System.out.println("1 - Cadastrar objeto perdido");
            System.out.println("2 - Cadastrar objeto encontrado");
            System.out.println("3 - Listar objetos");
            System.out.println("4 - Excluir objeto");
            System.out.println("5 - Atualizar objeto");
            System.out.println("0 - Voltar");

            opcao = lerInteiro(scanner, "Escolha uma opção: ");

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

                    int idExcluir = lerInteiro(scanner,
                            "Digite o ID do objeto que deseja excluir: ");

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

        String nome = lerTextoValido(scanner, "Nome do objeto: ");
        String descricao = lerTextoValido(scanner, "Descrição: ");
        String categoria = lerTextoValido(scanner, "Categoria: ");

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

        Responsavel responsavelSelecionado = selecionarResponsavel(scanner, responsaveis);

        if (responsavelSelecionado == null) {
            return;
        }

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

        int id;
        Objeto objetoEncontrado;

        // REPETIR ATÉ INFORMAR UM ID EXISTENTE
        do {
            id = lerInteiro(scanner,
                    "Digite o ID do objeto que deseja atualizar: ");

            objetoEncontrado = null;

            for (Objeto o : objetos) {
                if (o.getId() == id) {
                    objetoEncontrado = o;
                    break;
                }
            }

            if (objetoEncontrado == null) {
                System.out.println("Objeto não encontrado! Digite um ID válido.");
            }

        } while (objetoEncontrado == null);

        System.out.println("\n===== NOVAS INFORMAÇÕES =====");

        String nome = lerTextoValido(scanner, "Novo nome do objeto: ");
        String descricao = lerTextoValido(scanner, "Nova descrição do objeto: ");
        String categoria = lerTextoValido(scanner, "Nova categoria do objeto: ");
        String local = lerTextoValido(scanner, "Novo local onde foi perdido/encontrado: ");

        System.out.println("\nTipo do objeto:");
        System.out.println("1 - Perdido");
        System.out.println("2 - Encontrado");

        int opcaoTipo;

        // ACEITAR SOMENTE 1 OU 2
        while (true) {

            System.out.print("Escolha: ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("1")) {
                opcaoTipo = 1;
                break;
            }

            if (entrada.equals("2")) {
                opcaoTipo = 2;
                break;
            }

            System.out.println("Opção inválida! Digite 1 ou 2.");
        }

        String tipo = (opcaoTipo == 1) ? "PERDIDO" : "ENCONTRADO";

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

        Responsavel responsavelSelecionado = selecionarResponsavel(scanner, responsaveis);

        if (responsavelSelecionado == null) {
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
    }

    // SELECIONAR RESPONSÁVEL
    public static Responsavel selecionarResponsavel(
            Scanner scanner,
            List<Responsavel> responsaveis) {

        while (true) {

            int idResponsavel = lerInteiro(scanner,
                    "Digite o ID do responsável: ");

            for (Responsavel r : responsaveis) {
                if (r.getId() == idResponsavel) {
                    return r;
                }
            }

            System.out.println("Responsável não encontrado! Digite um ID válido.");
        }
    }

    // LER TEXTO OBRIGATÓRIO E NÃO NUMÉRICO
    public static String lerTextoValido(Scanner scanner, String mensagem) {

        String texto;

        while (true) {

            System.out.print(mensagem);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Esse campo não pode ficar vazio! Tente novamente.");
            } else if (texto.matches("[0-9]+")) {
                System.out.println("Digite um texto válido, não apenas números.");
            } else {
                return texto;
            }
        }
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
            email = scanner.nextLine().trim();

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
            String entrada = scanner.nextLine().trim();

            try {
                return Integer.parseInt(entrada);

            } catch (NumberFormatException erro) {
                System.out.println("Valor inválido! Digite apenas números.");
            }
        }
    }
}