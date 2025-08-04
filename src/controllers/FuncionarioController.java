package controllers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.UUID;

import entities.Endereco;
import entities.Funcionario;

public class FuncionarioController {

	public void cadastrarFuncionario() {
		
		var scanner = new Scanner(System.in);
		
		System.out.println("cadastro de funcionario");
		
		var funcionario = new Funcionario();
		
		funcionario.setEndereco(new Endereco());
		
		funcionario.setId(UUID.randomUUID());
		funcionario.getEndereco().setId(UUID.randomUUID());
		
		System.out.println("informe o nome.........");
		funcionario.setNome(scanner.nextLine());
		
		System.out.println("CPF...........");
		funcionario.setCpf(scanner.nextLine());
		
		System.out.println("Data de admissão (dd/MM/yyyy)...........");
		var imput = scanner.nextLine();
		var dataAdmissao = LocalDate.parse(imput, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		funcionario.setDataAdmissao(dataAdmissao);
		
		System.out.println("LOGRADOURO.......");
		funcionario.getEndereco().setLogradouro(scanner.nextLine());
		
		System.out.println("número.........");
		funcionario.getEndereco().setNumero(scanner.nextLine());
		
		System.out.println("complemento.......");
		funcionario.getEndereco().setComplemento(scanner.nextLine());
		
		System.out.println("bairro.........");
		funcionario.getEndereco().setBairro(scanner.nextLine());
		
		System.out.println("cidade.........");
		funcionario.getEndereco().setCidade(scanner.nextLine());
		
		System.out.println("estado.........");
		funcionario.getEndereco().setEstado(scanner.nextLine());
		
		System.out.println("CEP.........");
		funcionario.getEndereco().setCep(scanner.nextLine());
		
		var funcionarioRepository = new repositories.FuncionarioRepository();
		funcionarioRepository.inserir(funcionario);
		
		scanner.close();
		
		
	}

	
}
