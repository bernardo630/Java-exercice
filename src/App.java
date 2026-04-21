import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define binary operations as pure functions
        Map<String, BiFunction<Double, Double, Double>> binaryOps = Map.of(
            "+", (a, b) -> a + b,
            "-", (a, b) -> a - b,
            "*", (a, b) -> a * b,
            "/", (a, b) -> a / b,
            "^", Math::pow
        );

        // Define unary operations
        Map<String, Function<Double, Double>> unaryOps = Map.of(
            "sqrt", Math::sqrt,
            "sin", Math::sin,
            "cos", Math::cos,
            "tan", Math::tan
        );

        System.out.println("Calculadora Funcional em Java");
        System.out.println("Operações binárias: +, -, *, /, ^");
        System.out.println("Operações unárias: sqrt, sin, cos, tan");
        System.out.println("Digite 'exit' para sair.");

        while (true) {
            System.out.print("Operação: ");
            String op = scanner.next().toLowerCase();

            if (op.equals("exit")) {
                break;
            }

            if (binaryOps.containsKey(op)) {
                System.out.print("Primeiro número: ");
                double a = scanner.nextDouble();
                System.out.print("Segundo número: ");
                double b = scanner.nextDouble();
                double result = binaryOps.get(op).apply(a, b);
                System.out.println("Resultado: " + result);
            } else if (unaryOps.containsKey(op)) {
                System.out.print("Número: ");
                double a = scanner.nextDouble();
                double result = unaryOps.get(op).apply(a);
                System.out.println("Resultado: " + result);
            } else {
                System.out.println("Operação inválida.");
            }
        }

        scanner.close();
    }
}
