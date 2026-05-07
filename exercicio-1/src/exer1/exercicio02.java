package exer1;

import java.util.Scanner;

public class exercicio02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("Diigte um numero: ");
		int numero = sc.nextInt();
		
		if (numero % 2 == 0) {
			System.out.println("Par!");
		} else	{
			System.out.println("Impar!");
		}
		
		sc.close();

	}

}
