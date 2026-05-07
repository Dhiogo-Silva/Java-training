package Master;

import java.util.ArrayList;
import java.util.Scanner;

public class Dia12 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ArrayList<Cliente> lista = new ArrayList<>();
		
		
		System.out.println("Quantos clientes deseja cadastraR: ");
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i = 0; i < n; i++) {
			System.out.println("Digite o nome:");
			String nome = sc.nextLine();
			
			System.out.println("Digite o email:");
			String email = sc.nextLine();
			
			Cliente novoCadastro = new Cliente(nome, email);
			
			lista.add(novoCadastro);
			
		}
		
		System.out.println("Qual o nome do cliente que deseja consultar: ");
		String buscarCliente = sc.nextLine();
		
		for(Cliente novoCliente: lista) {
			if(novoCliente.getNome().equals(buscarCliente)) {
				System.out.println("Cadastro Encontrado!");
				System.out.println(novoCliente.getNome());
				System.out.println(novoCliente.getEmail());
				break;
			} else {
				System.out.println("Cliente nao encontrado");
			}
		}
		
		
		
		sc.close();
				
				
	}

}
