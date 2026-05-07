
package lele_kids.model;

public class RoupaInfantil extends Produto {

	private String tamanho;
	private String cor;

	public RoupaInfantil(int id, String nome, double preco, int estoque, String tamanho, String cor) {

		super(id, nome, preco, estoque);

		this.tamanho = tamanho;
		this.cor = cor;
	}

	public String getTamanho() {
		return tamanho;
	}

	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	@Override
	public void visualizar() {

		super.visualizar();

		System.out.println("Tamanho: " + this.tamanho);
		System.out.println("Cor: " + this.cor);
	}

}
