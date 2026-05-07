package lele_kids;

import java.util.Scanner;

import lele_kids.controller.EcommerceController;
import lele_kids.model.RoupaInfantil;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);

	public static void main(String[] args) {

		int opcao;

		EcommerceController produtos = new EcommerceController();

		// Produtos de teste
		RoupaInfantil roupa1 = new RoupaInfantil(1, "Vestido Infantil", 89.90, 10, "M", "Rosa");

		RoupaInfantil roupa2 = new RoupaInfantil(2, "Conjunto Infantil", 119.90, 5, "G", "Azul");

		while (true) {

			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                Ecommerce Lelê Kids                  ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Cadastrar Produtos                   ");
			System.out.println("            2 - Listar todos os Produtos             ");
			System.out.println("            3 - Atualizar Produto                    ");
			System.out.println("            4 - Excluir Produto                      ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Digite a opção desejada:                             ");
			System.out.println("                                                     ");

			opcao = leia.nextInt();

			if (opcao == 0) {

				System.out.println("\nEcommerce Lelê Kids - Loja virtual de roupas e acessórios infantis.");
				sobre();
				leia.close();
				System.exit(0);
			}

			switch (opcao) {

			case 1:

				System.out.println("Cadastrar Produtos\n");

				produtos.cadastrar(roupa1);
				produtos.cadastrar(roupa2);

				break;

			case 2:

				System.out.println("Listar todos os Produtos\n");

				produtos.listarTodos();

				break;

			case 3:

				System.out.println("Atualizar Produto\n");

				System.out.println("Digite o ID do produto: ");
				int idBusca = leia.nextInt();

				produtos.procurarPorId(idBusca);

				break;

			case 4:

				System.out.println("Excluir Produto\n");

				produtos.listarTodos();

				break;

			default:

				System.out.println("\nOpção inválida! Por favor, escolha uma opção válida do menu.\n");

				break;

			}
		}
	}

	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: ");
		System.out.println("Generation Brasil - generation@generation.org");
		System.out.println("github.com/conteudoGeneration");
		System.out.println("*********************************************************");
	}
}