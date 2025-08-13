package Aula3;

public class ObjetoAviao {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();
		
		aviao1.setAgencia("Azul");
		aviao1.setAno("2017");
		aviao1.setNumeroRegistro("1223");
		aviao1.setTipo("cargueiro");
		
		aviao2.setAgencia("Gol");
		aviao2.setAno("2020");
		aviao2.setNumeroRegistro("9099");
		aviao2.setTipo("passageiros");
		
		aviao3.setAgencia("Delta");
		aviao3.setAno("2015");
		aviao3.setNumeroRegistro("1515");
		aviao3.setTipo("passageiros");
		
		aviao4.setAgencia("Emirates");
		aviao4.setAno("2024");
		aviao4.setNumeroRegistro("1109");
		aviao4.setTipo("cargueiro");
		
		System.out.println();
		System.out.println(aviao1.getAgencia());
		System.out.println(aviao1.getAno());
		System.out.println(aviao1.getNumeroRegistro());
		System.out.println(aviao1.getTipo());
		System.out.println();
		System.out.println(aviao2.getAgencia());
		System.out.println(aviao2.getAno());
		System.out.println(aviao2.getNumeroRegistro());
		System.out.println(aviao2.getTipo());
		System.out.println();
		System.out.println(aviao3.getAgencia());
		System.out.println(aviao3.getAno());
		System.out.println(aviao3.getNumeroRegistro());
		System.out.println(aviao3.getTipo());
		System.out.println();
		System.out.println(aviao4.getAgencia());
		System.out.println(aviao4.getAno());
		System.out.println(aviao4.getNumeroRegistro());
		System.out.println(aviao4.getTipo());
	}

}
