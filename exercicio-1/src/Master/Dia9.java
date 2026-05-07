package Master;

public class Dia9 {

	public static void main(String[] args) {
		
		Cliente cliente1 = new Cliente("chat", "chat@teste");
		
		System.out.println(cliente1.getNome() +"\n" + cliente1.getEmail());
	}

}
