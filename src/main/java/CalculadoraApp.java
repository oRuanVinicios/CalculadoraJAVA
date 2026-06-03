import java.util.Scanner;

public class CalculadoraApp {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Double valorum;
        Double valordois;
        String operacao;

        System.out.println("Digite o primeiro valor: ");
        valorum = scanner.nextDouble();

        System.out.println("Digite o operador (+, -, /, *): ");
        operacao = scanner.next();

        System.out.println("Digite o segundo valor: ");
        valordois = scanner.nextDouble();

    }
}
