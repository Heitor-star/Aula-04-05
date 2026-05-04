package main;

import classes.Veiculo;

public class Main {

	public static void main(String[] args) {
		Veiculo corsa = new Veiculo();
		corsa.setMarca("GM");
		corsa.setNome("Corsa");
		corsa.ligar();
		System.out.println(corsa.getNome());
		System.out.println(corsa.getMarca());
		Veiculo etios = new Veiculo();
		etios.setMarca("Toyota");
		etios.setNome("Etios");
		etios.ligar();
		System.out.println(etios.getMarca());
		System.out.println(etios.getNome());
		// Adicione mais um veículo

	}

}