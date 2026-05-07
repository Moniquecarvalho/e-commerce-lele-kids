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
			System.out.println("            2 - Listar todas os Produtos             ");
			System.out.println("            3 - Atualizar o Produtos                 ");
			System.out.println("            4 - Excluir Produto                      ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Digite a opção desejada:                             ");
			System.out.println("                                                     ");

			opcao = leia.nextInt();

			if (opcao == 0) {
				System.out.println("\nEcommerce Lelê Kids - Loja virtual de roupas e acessórios infantis.");
				leia.close();
				System.exit(0);
			}

			switch (opcao) {
			case 1:
				System.out.println("Cadastrar Produtos\n\n");
				produtos.cadastrar(roupa1);
				produtos.cadastrar(roupa2);

				break;
			case 2:
				System.out.println("Listar todas os Produtos\n\n");
				produtos.listarTodos();

				break;
			case 3:
				System.out.println("Atualizar Produto\n\n");
				produtos.procurarPorId(1);

				break;
			case 4:
				System.out.println("Excluir Produto\n\n");
				produtos.procurarPorId(10);

				break;
			default:
				System.out.println("\nOpção inválida! Por favor, escolha uma opção válida do menu\n");
				break;
			}
		}
	}
}
