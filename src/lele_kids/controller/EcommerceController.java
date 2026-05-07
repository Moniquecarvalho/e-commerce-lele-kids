package lele_kids.controller;

import java.util.ArrayList;

import lele_kids.model.Produto;
import lele_kids.repository.EcommerceRepository;

public class EcommerceController implements EcommerceRepository {

	private ArrayList<Produto> listaProdutos = new ArrayList<>();

	@Override
	public void procurarPorId(int id) {

		for (Produto produto : listaProdutos) {

			if (produto.getId() == id) {
				produto.visualizar();
				return;
			}

		}

		System.out.println("Produto não encontrado!");

	}

	@Override
	public void listarTodos() {

		for (Produto produto : listaProdutos) {
			produto.visualizar();
		}
	}

	@Override
	public void cadastrar(Produto produto) {

		listaProdutos.add(produto);

		System.out.println("Produto cadastrado com sucesso!");
	}

	@Override
	public void atualizar(Produto produto) {

		try {

			int index = listaProdutos.indexOf(produto);

			if (index != -1) {
				listaProdutos.set(index, produto);
				System.out.println("Produto atualizado com sucesso!");

			} else {
				System.out.println("Produto não encontrado!");
			}

		} catch (Exception e) {

			System.out.println("Erro ao atualizar produto!");

		}
	}

	@Override
	public void deletar(int id) {

		Produto produto = null;

		for (Produto p : listaProdutos) {

			if (p.getId() == id) {
				produto = p;
				break;
			}

		}

		if (produto != null) {

			listaProdutos.remove(produto);
			System.out.println("Produto deletado com sucesso!");

		} else {

			System.out.println("Produto não encontrado!");

		}
	}

}
