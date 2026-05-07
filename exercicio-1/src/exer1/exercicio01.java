package exer1;

import java.util.Scanner;

public class exercicio01 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Digite seu nome: ");
		String name = sc.nextLine();
		
		System.out.println("Digite sua idade: ");
		int idade = sc.nextInt();
		
		System.out.println("Ola " + name + ", voce tem " + idade + " anos");
		
		sc.close();

	}

}
