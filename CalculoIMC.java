import java.util.Scanner;

public class CalculoIMC {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu peso(kg): ");
        double peso = scanner.nextDouble();

        System.out.println("Digite sua altura(metros): ");
        double altura = scanner.nextDouble();

        double resultado = (peso / (altura * altura));
        System.out.println(String.format("Seu IMC é: %.2f", resultado));

        if (resultado < 18.5) {
            System.out.println("Você está abaixo do peso");
        }
        else if (resultado >= 18.5 && resultado <= 24.9) {
            System.out.println("Você está no peso ideal");
        }
        if (resultado >= 25) {
            System.out.println("Você está com sobrepeso / obesidade");
        }
         scanner.close();
    }
}
