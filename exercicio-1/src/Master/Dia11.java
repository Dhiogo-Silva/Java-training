package Master;

import java.util.ArrayList;
import java.util.Scanner;

public class Dia11 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		ArrayList<Cliente> lista = new ArrayList<>();
		
		
		System.out.println("Digite a quantidade de clientes a serem cadastrados: ");
		
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i = 0; i < n; i++) {
			System.out.println("Digite o nome:");
			String nome = sc.nextLine();
			
			System.out.println("Digite o email:");
			String email = sc.nextLine();
			
			Cliente novoCliente = new Cliente(nome, email);
			lista.add(novoCliente);
		}
		
		for(Cliente novoCliente : lista) {
			System.out.println(novoCliente.getNome());
			System.out.println(novoCliente.getEmail());
		}
		sc.close();

	}

}
