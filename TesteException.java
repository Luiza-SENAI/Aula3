package Aula3;

import java.util.Scanner;

public class TesteException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a = 10, b, c;

		Scanner ler = new Scanner(System.in);

		System.out.println("Digite um número: ");
		b = ler.nextInt();

		try {
			c = a / b;
			System.out.println("o valor de C é: " + c);
		} catch (ArithmeticException erro) {
			System.out.println("não é possivel dividir por zero");
		}
		ler.close();
	}

}