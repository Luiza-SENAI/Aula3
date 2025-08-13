package Aula3;

public class ObjetoCLiente {

	public static void main(String[] args) {
		
		Cliente cliente1 = new Cliente();
		Cliente cliente2 = new Cliente();
		
		cliente1.setNome("rosangela");
		cliente1.setId(2341223);
		cliente1.setTelefone("15 997653467");
		cliente1.setCpf("878.098.654-90");
		cliente1.setRg("215451653-x");
		
		cliente2.setNome("ricardo");
		cliente2.setTelefone("19 998765423");
		cliente2.setId(1233422);
		cliente2.setCpf("212.090.784-10");
		cliente2.setRg("847829109-6");
		
		System.out.println();
		System.out.println(cliente1.getNome());
		System.out.println(cliente1.getId());
		System.out.println(cliente1.getTelefone());
		System.out.println(cliente1.getCpf());
		System.out.println(cliente1.getRg());
		System.out.println();
		System.out.println(cliente2.getNome());
		System.out.println(cliente2.getId());
		System.out.println(cliente2.getTelefone());
		System.out.println(cliente2.getCpf());
		System.out.println(cliente2.getRg());
		
		
		
		
		
		
		
		
	}

}
