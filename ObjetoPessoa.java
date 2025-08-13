package Aula3;

import java.util.Scanner;


public class ObjetoPessoa {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();
		
		
		System.out.println("Adicione o seu nome:..");
		pessoa1.setNome(ler.next());
		System.out.println("Adicione a sua idade:..");
		pessoa1.setIdade(ler.nextInt());
		System.out.println("Adicione o seu endereço:..");
		pessoa1.setEndereco(ler.next());
		System.out.println("Adicone a sua profissão:..");
		pessoa1.setProfissao(ler.next());
		System.out.println("Adicione o seu CPF:..");
		pessoa1.setCpf(ler.next());
		System.out.println("Adicione o seu RG:..");
		pessoa1.setRg(ler.next());
		
		
		System.out.println("Adicione um nome:..");
		pessoa2.setNome(ler.next());
		System.out.println("Adicione uma idade:..");
		pessoa2.setIdade(ler.nextInt());
		System.out.println("Adicione um endereço:..");
		pessoa2.setEndereco(ler.next());
		System.out.println("Adicone uma profissão:..");
		pessoa2.setProfissao(ler.next());
		System.out.println("Adicione um CPF:..");
		pessoa2.setCpf(ler.next());
		System.out.println("Adicione o seu RG:..");
		pessoa2.setRg(ler.next());
		
		
		ler.close();
		
		System.out.println();
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissao());
		System.out.println(pessoa1.getCpf());
		System.out.println(pessoa1.getRg());
		System.out.println();
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissao());
		System.out.println(pessoa2.getCpf());
		System.out.println(pessoa2.getRg());
		
		
	}
	
}
