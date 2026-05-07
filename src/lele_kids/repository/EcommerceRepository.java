package lele_kids.repository;

import lele_kids.model.Produto;

public interface EcommerceRepository {

	public void procurarPorId(int id);
	public void listarTodos();
	public void cadastrar(Produto produto);
	public void atualizar(Produto produto);
	public void deletar(int id);

}
