package br.edu.infnet.gabiapi;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import br.edu.infnet.gabiapi.model.domain.Vendedor;

@SpringBootApplication
public class GabiapiApplication {

	public static void main(String[] args) {
		SpringApplication.run(GabiapiApplication.class, args);
		
		Scanner in = new Scanner(System.in);		
		
		System.out.println("Iniciando...");
		
		Vendedor vendedorGabi = new Vendedor();
		
		System.out.print("Informe o nome do vendedor: ");		
		vendedorGabi.nome = in.nextLine(); //"Gabriela";
		
		System.out.print("Informe o salario do vendedor: ");
		vendedorGabi.salario = in.nextDouble();
		
		System.out.print("Informe o quantidade de vendas do vendedor(a) "+ vendedorGabi.nome +": ");
		vendedorGabi.qtVendas = in.nextInt();
		
		vendedorGabi.imprimir();		
		
		System.out.println("Finalizando...");
		
		in.close();
	} 

}