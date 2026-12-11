import java.util.ArrayList;
import java.util.Scanner;

public class CadastroJogos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>(); // só os nomes (para procurar)
        ArrayList<String> jogos = new ArrayList<>(); // texto completo (para mostrar)
        String nome, plataforma, genero, busca;
        int opcao, i;

        do {
            System.out.println("\n1-Cadastrar  2-Listar  3-Alterar  4-Excluir  5-Quantidade  6-Apagar todos  0-Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    nome = sc.nextLine();

                    System.out.print("Plataforma: ");
                    plataforma = sc.nextLine();

                    System.out.print("Gênero: ");
                    genero = sc.nextLine();
                    nomes.add(nome);
                    jogos.add(nome + " | " + plataforma + " | " + genero);
                    System.out.println("jogo cadastrado");
                    break;
                case 2:
                    if (jogos.isEmpty()) {
                        System.out.println("Nenhum cadastro");
                    } else {
                        for (i = 0; i < jogos.size(); i++) {
                            System.out.println(jogos.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nome do jogo que quer alterar: ");
                    busca = sc.nextLine();
                    for (i = 0; i < nomes.size(); i++) {
                        if (nomes.get(i).equals(busca)) {
                            break;
                        }
                    }
                    if (i < nomes.size()) {
                        System.out.print("Novo nome: ");
                        nome = sc.nextLine();

                        System.out.print("Nova plataforma: ");
                        plataforma = sc.nextLine();

                        System.out.print("Novo gênero: ");
                        genero = sc.nextLine();

                        nomes.set(i, nome);
                        jogos.set(i, nome + " | " + plataforma + " | " + genero);
                        System.out.println("jogo alterado");
                    } else {
                        System.out.println("jogo não encontrado");
                    }
                    break;
                case 4:
                    System.out.print("Nome do jogo que vocÊ quer excluir: ");
                    busca = sc.nextLine();
                    for (i = 0; i < nomes.size(); i++) {
                        if (nomes.get(i).equals(busca)) {
                            break;
                        }
                    }
                    if (i < nomes.size()) {
                        nomes.remove(i);
                        jogos.remove(i);
                        System.out.println("jogo excluido");
                    } else {
                        System.out.println("jogo não encontrado");
                    }
                    break;
                case 5:
                    System.out.println("jogos cadastrados: " + jogos.size());
                    break;
                case 6:
                    nomes.clear();
                    jogos.clear();
                    System.out.println("todos os jogos foram apagados");
                    break;
                case 0:
                    System.out.println("encerrando");
                    break;
                default:
                    System.out.println("Opção invalida");
            }
        } while (opcao != 0);
    }
}