package Master;

import java.util.Scanner;

public class Dia7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String usuario, senha;
		
		
		usuario = sc.nextLine();
		senha = sc.nextLine();
		
		for(int i = 0; i < 3; i++) {
			String resultado = realizarLogin(usuario, senha);
			if(resultado.equals("Login realizado com sucesso")) {
				System.out.println(resultado);
				break;
			} else {
				System.out.println(resultado + " Tente novamente");
			}
			usuario = sc.nextLine();
			senha = sc.nextLine();
		}
		
		
		sc.close();
		

	}
	
	public static String realizarLogin(String usuario, String senha) {
		
		if (usuario.equals("admin") && senha.equals("1234")) {
			return "Login realizado com sucesso";
		} else {
			return "Usuário ou senha incorretos";
		}
	}

}
