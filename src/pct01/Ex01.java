package pct01;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);
		char option;
		double preco = 0;
		int Quantidade;

		System.out.println("MENU SESI LANCHES");
		System.out.println(" a- Café (R$4)");
		System.out.println(" b- Suco (R$6)");
		System.out.println(" c- Sanduiche (R$10)");
		System.out.println("ESCOLHA A OPÇAO ");

		option = receba.next().charAt(0);
		System.out.println("Digite a Quantidade");
		Quantidade = receba.nextInt();

		switch (option) {
		case 'a':
			preco = 4 * Quantidade;
			break;
		case 'b':
			preco = 6 * Quantidade;
			break;
		case 'c':
			preco = 10 * Quantidade;
			break;
		default:
			System.out.println("opção invalida");

		}
		System.out.println("Total da compra R$" + preco);
		receba.close();

	}
}
