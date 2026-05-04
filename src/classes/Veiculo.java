package classes;

public class Veiculo {
	
	private String nome;
	private String marca;
	private String chassi;
	private int quantidadeRodas;
	
	
	
	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * @param nome the nome to set
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * @return the marca
	 */
	public String getMarca() {
		return marca;
	}

	/**
	 * @param marca the marca to set
	 */
	public void setMarca(String marca) {
		this.marca = marca;
	}

	/**
	 * @return the chassi
	 */
	public String getChassi() {
		return chassi;
	}

	/**
	 * @param chassi the chassi to set
	 */
	public void setChassi(String chassi) {
		this.chassi = chassi;
	}

	/**
	 * @return the quantidadeRodas
	 */
	public int getQuantidadeRodas() {
		return quantidadeRodas;
	}

	/**
	 * @param quantidadeRodas the quantidadeRodas to set
	 */
	public void setQuantidadeRodas(int quantidadeRodas) {
		this.quantidadeRodas = quantidadeRodas;
	}

	public void ligar() {
		System.out.println("O veiculo está ligado");
	}
	
	public void desligar() {
		System.out.println("O veiculo está desligado");
	}

}