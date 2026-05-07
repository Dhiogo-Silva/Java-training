package exer1;

import java.util.Locale;
import java.util.Scanner;

public class exercicio03 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double saldo = 1000.0;
		
		int opcao;
		
		System.out.println("Opcoes: \n1 - Ver saldo \n2 - Depositar \n3 - Sacar \n4 - Sair");
		opcao = sc.nextInt();
		
		while(opcao != 4) {
			if	(opcao == 1) {
				System.out.println("Saldo atual: " + saldo);
			} else if (opcao == 2) {
				System.out.println("Digite o valor a ser depositado: ");
				double deposito = sc.nextDouble();
				saldo = saldo + deposito;
			} else if (opcao == 3) {
				System.out.println("Digite o valor que deseja sacar: ");
				double saque = sc.nextDouble();
				if (saque > saldo) {
					System.out.println("Saldo insuficiente");
				}else {
					saldo = saldo - saque;
					System.out.println("Valor sacado: " + saque);
				}
			}
			
			System.out.println("Opcoes: \n1 - Ver saldo \n2 - Depositar \n3 - Sacar \n4 - Sair");
			opcao = sc.nextInt();
			
		}
		
		sc.close();

	}

}
