import java.util.ArrayList;
import java.util.Scanner;

public class CadastroJogos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // nomes: guarda só o nome (usado para procurar o jogo)
        // jogos: guarda o texto completo (usado para mostrar na tela)
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<String> jogos = new ArrayList<>();

        int opcao;

        do {
            System.out.println();
            System.out.println("===== CADASTRO DE JOGOS =====");
            System.out.println("1 - Cadastrar jogo");
            System.out.println("2 - Listar jogos");
            System.out.println("3 - Alterar jogo");
            System.out.println("4 - Excluir jogo");
            System.out.println("5 - Quantos jogos tem");
            System.out.println("6 - Apagar todos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Plataforma: ");
                    String plataforma = sc.nextLine();
                    System.out.print("Gênero: ");
                    String genero = sc.nextLine();

                    nomes.add(nome);
                    jogos.add(nome + " | " + plataforma + " | " + genero);
                    System.out.println("Jogo cadastrado!");
                    break;

                case 2:
                    if (jogos.isEmpty()) {
                        System.out.println("Nenhum jogo cadastrado.");
                    } else {
                        for (String jogo : jogos) {
                            System.out.println(jogo);
                        }
                    }
                    break;

                case 3:
                    if (jogos.isEmpty()) {
                        System.out.println("Nenhum jogo cadastrado.");
                    } else {
                        for (String jogo : jogos) {
                            System.out.println(jogo);
                        }
                        System.out.print("Digite o nome do jogo que quer alterar: ");
                        String busca = sc.nextLine();
                        int posicao = nomes.indexOf(busca); // acha o jogo pelo nome (-1 se não achar)

                        if (posicao != -1) {
                            System.out.print("Novo nome: ");
                            String novoNome = sc.nextLine();
                            System.out.print("Nova plataforma: ");
                            String novaPlataforma = sc.nextLine();
                            System.out.print("Novo gênero: ");
                            String novoGenero = sc.nextLine();

                            nomes.set(posicao, novoNome);
                            jogos.set(posicao, novoNome + " | " + novaPlataforma + " | " + novoGenero);
                            System.out.println("Jogo alterado!");
                        } else {
                            System.out.println("Jogo não encontrado.");
                        }
                    }
                    break;

                case 4:
                    if (jogos.isEmpty()) {
                        System.out.println("Nenhum jogo cadastrado.");
                    } else {
                        for (String jogo : jogos) {
                            System.out.println(jogo);
                        }
                        System.out.print("Digite o nome do jogo que quer excluir: ");
                        String busca = sc.nextLine();
                        int posicao = nomes.indexOf(busca);

                        if (posicao != -1) {
                            nomes.remove(posicao);
                            jogos.remove(posicao);
                            System.out.println("Jogo excluído!");
                        } else {
                            System.out.println("Jogo não encontrado.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Jogos cadastrados: " + jogos.size());
                    break;

                case 6:
                    nomes.clear();
                    jogos.clear();
                    System.out.println("Todos os jogos foram apagados.");
                    break;

                case 0:
                    System.out.println("Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }
}