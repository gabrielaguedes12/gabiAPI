package br.edu.infnet.gabiapi.model.domain;

public class Vendedor {
	public String nome;
	public double salario;
	public int qtVendas;
	
	public double calcularComissao() {				
		return qtVendas * 50;
	}	
	
	private double calcularSalario() {
		double comissao = calcularComissao();		
		return salario + comissao;
	}
	
	public void imprimir() {		

		double salarioLiquido = calcularSalario();		
		
		System.out.println("Valor Total = "  + salarioLiquido );		
	
	    System.out.println("O/A vendedor(a) " + nome + " foi cadastrado com sucesso!!!");
}
}
	//	int calcular() {
	//	return 0;
	//}
	
	//boolean outroCalcular() {
	//	return false;
	//}
	
	
	//String maisUmCalcular() {
	//	return null;
	//}
	
	//void é vazio//
	//void maisUmaVez() {
		
	//}//

