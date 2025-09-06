package projeto1;
import java.util.Scanner; // importa conteúdo para o código
import java.util.concurrent.ThreadLocalRandom;

public class Soma {
	public static void main(String[] args) {
		/*
		 * Scanner input = new Scanner(System.in);
		 * System.out.println("Digite o primeiro número:"); int numero1 =
		 * input.nextInt(); System.out.println("Digite o segundo número:"); int numero2
		 * = input.nextInt(); int soma = numero1 + numero2;
		 * System.out.println("A soma é: " + soma);
		 * 
		 * double d1 = 3.1415; int i1 = (int) d1;
		 */
		
		int idade = 15;
		boolean amigoDoDono = true;
		if(idade < 18 && !amigoDoDono) {
			System.out.println("Pode entrar na festa!");
		}else {
			System.out.println("Sai fora!");
		}
	}
}
