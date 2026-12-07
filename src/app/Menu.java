package app;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import excecao.AdocaoException;
import modelo.Animal;
import modelo.Cachorro;
import modelo.Gato;
import servico.AbrigoAnimais;
import servico.SistemaAdocao;

public class Menu {

    private static final String ARQUIVO = "animais.txt";

    private final Scanner teclado = new Scanner(System.in);
    private final SistemaAdocao sistema = new AbrigoAnimais(ARQUIVO);

    public static void main(String[] args) {
        new Menu().executar();
    }

    private void executar() {
        try {
            sistema.carregar();
            System.out.println("Dados carregados de " + ARQUIVO
                    + " (" + sistema.listarTodos().size() + " animal(is)).");
        } catch (IOException e) {
            System.out.println("Não foi possível ler o arquivo: " + e.getMessage());
        }

        int opcao;
        do {
            exibirMenu();
            opcao = -1;
            try {
                opcao = lerInteiro("Escolha uma opção: ");
                switch (opcao) {
                    case 1: cadastrar(); break;
                    case 2: pesquisarPorCodigo(); break;
                    case 3: pesquisarPorNome(); break;
                    case 4: imprimirLista(sistema.listarTodos()); break;
                    case 5: imprimirLista(sistema.listarDisponiveis()); break;
                    case 6: registrarAdocao(); break;
                    case 7: remover(); break;
                    case 8:
                        sistema.salvar();
                        System.out.println("Dados salvos em " + ARQUIVO + ".");
                        break;
                    case 0:
                        sistema.salvar();
                        System.out.println("Dados salvos. Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (AdocaoException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Erro ao acessar o arquivo: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Dado inválido: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println();
        System.out.println("===== ABRIGO DE ANIMAIS - ADOÇÃO =====");
        System.out.println("1 - Cadastrar animal");
        System.out.println("2 - Pesquisar por código");
        System.out.println("3 - Pesquisar por nome");
        System.out.println("4 - Listar todos os animais");
        System.out.println("5 - Listar animais disponíveis para adoção");
        System.out.println("6 - Registrar adoção");
        System.out.println("7 - Remover animal");
        System.out.println("8 - Salvar dados");
        System.out.println("0 - Sair");
    }

    private void cadastrar() throws AdocaoException {
        System.out.println("Tipo do animal: 1 - Cachorro | 2 - Gato");
        int tipo = lerInteiro("Tipo: ");
        if (tipo != 1 && tipo != 2) {
            throw new IllegalArgumentException("Tipo inválido (use 1 ou 2).");
        }
        String codigo = lerTexto("Código (ex.: C001): ");
        String nome = lerTexto("Nome: ");
        int idade = lerInteiro("Idade (anos): ");

        Animal animal;
        if (tipo == 1) {
            animal = new Cachorro(codigo, nome, idade, lerTexto("Porte (Pequeno/Médio/Grande): "));
        } else {
            animal = new Gato(codigo, nome, idade, lerTexto("Pelagem (cor): "));
        }
        sistema.cadastrar(animal);
        System.out.println("Animal cadastrado com sucesso!");
    }

    private void pesquisarPorCodigo() throws AdocaoException {
        Animal animal = sistema.pesquisarPorCodigo(lerTexto("Código: "));
        System.out.println(animal);
    }

    private void pesquisarPorNome() {
        imprimirLista(sistema.pesquisarPorNome(lerTexto("Nome (ou parte dele): ")));
    }

    private void registrarAdocao() throws AdocaoException {
        String codigo = lerTexto("Código do animal: ");
        String adotante = lerTexto("Nome do adotante: ");
        sistema.registrarAdocao(codigo, adotante);
        System.out.println("Adoção registrada. Parabéns ao novo tutor!");
    }

    private void remover() throws AdocaoException {
        sistema.remover(lerTexto("Código do animal a remover: "));
        System.out.println("Animal removido.");
    }

    private void imprimirLista(List<Animal> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum animal encontrado.");
            return;
        }
        for (Animal a : lista) {
            System.out.println(a);
        }
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return teclado.nextLine().trim();
    }

    private int lerInteiro(String mensagem) {
        String texto = lerTexto(mensagem);
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + texto + "' não é um número inteiro.");
        }
    }
}
