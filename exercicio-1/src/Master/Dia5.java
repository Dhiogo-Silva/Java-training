package Master;

public class Dia5 {

	public static void main(String[] args) {
		
		int numero = 3;
		
		String resultado = imparPar(numero);
		
		System.out.println(resultado);
		

	}
	
	public static String imparPar(int numero) {
		if (numero % 2 == 0) {
			return "Par";
		} else {
			return "Impar";
		}
	}

}
