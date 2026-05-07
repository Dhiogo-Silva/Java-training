package Master;

import java.util.ArrayList;
import java.util.Scanner;

public class Dia13 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ArrayList<Cliente> lista = new ArrayList<>();
		
		
		System.out.println("Quantos cliente deseja cadastrar: ");
		int n = sc.nextInt();
		sc.nextLine();
		
		for (int i = 0; i < n; i++) {
			System.out.println("Digite o nome:");
			String nome = sc.nextLine();
			
			System.out.println("Digite o email:");
			String email = sc.nextLine();
			
			Cliente novoCliente = new Cliente(nome, email);
			
			lista.add(novoCliente);
			
		}
		
		String remover = null;
		
		ArrayList<String> nomeClientes = new ArrayList<>();
		
		
		for(Cliente clientes: lista) {
			nomeClientes.add(clientes.getNome());
		}
		System.out.println("Clientes cadastrados: \n" + nomeClientes);
		
		System.out.println("Qual cliente deseja remover: ");
		String nome = sc.nextLine();
		
		for (String buscarNome: nomeClientes) {
			if(buscarNome.equals(nome)) {
				remover = buscarNome;
				nomeClientes.remove(remover);
				System.out.println("Cliente removido com sucesso");
				break;
			}else {
				System.out.println("Cliente não encontrado");
			}
		}
		
		System.out.println("Clientes cadastrados: \n" + nomeClientes);
		sc.close();
				


	}

}
