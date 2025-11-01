import java.util.Scanner;

public class Exercicio6 {
    public static int converterHora(int hora24) {
        if (hora24 == 0 || hora24 == 12) {
            return 12;
        } else if (hora24 > 12) {
            return hora24 - 12;
        } else {
            return hora24;
        }
    }

    public static char periodo(int hora24) {
        return (hora24 < 12) ? 'A' : 'P';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;

        do {
            System.out.print("Digite a hora (0–23): ");
            int hora = sc.nextInt();
            System.out.print("Digite os minutos (0–59): ");
            int minutos = sc.nextInt();

            int hora12 = converterHora(hora);
            char tipo = periodo(hora);

            System.out.printf("Hora convertida: %d:%02d %s.M.\n", hora12, minutos, (tipo == 'A' ? "A" : "P"));

            System.out.print("Deseja converter outra hora? (s/n): ");
            repetir = sc.next().toLowerCase().charAt(0);
        } while (repetir == 's');

        System.out.println("Programa encerrado.");
        sc.close();
    }
}
