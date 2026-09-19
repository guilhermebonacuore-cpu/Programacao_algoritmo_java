import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner InUser = new Scanner(System.in);
        double valorPagar = 0;
        System.out.println("""
                Escolha Seu Meio de Transporte:

                1 - onibus urbano: R$4,40
                2 - metrô: R$5,50
                3 - trem intermunicipal: R$6,50
                4 - onibus rodoviário: R$12,00
                     """);

        int Bilhete = InUser.nextInt();
        System.out.println("Escolha a quantidade de Bilhetes:\n");
        int qtd = InUser.nextInt();

        switch (Bilhete) {
            case 1 -> {
                valorPagar = qtd * 4.4;

                System.out.printf("""
                            Você Escolheu o Ônibus Urbano com d% Bilhetes,
                            O Valor Total a Pagar é R$%.2f.\n
                        """, qtd, valorPagar);
            }

            case 2 -> {
                valorPagar = qtd * 5.5;

                System.out.printf("""
                            Você Escolheu o Metrô com d% Bilhetes,
                            O Valor Total a Pagar é R$%.2f.\n
                        """, qtd, valorPagar);
            }

            case 3 -> {
                valorPagar = qtd * 6.5;

                System.out.printf("""
                            Você Escolheu o Trem Intermunicipal com d% Bilhetes,
                            O Valor Total a Pagar é R$%.2f.\n
                        """, qtd, valorPagar);
            }

            case 4 -> {
                valorPagar = qtd * 12;

                System.out.printf("""
                            Você Escolheu o Ônibus Rodoviário com d% Bilhetes,
                            O Valor Total a Pagar é R$%.2f.\n
                        """, qtd, valorPagar);
            }

            default -> System.out.println("Erro, valor desconhecido, insira um valor válido.");
        }
        InUser.close();
    }
}
