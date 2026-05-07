package lele_kids;

import java.util.Scanner;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);

	public static void main(String[] args) {

		int opcao;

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

				break;
			case 2:
				System.out.println("Listar todas os Produtos\n\n");

				break;
			case 3:
				System.out.println("Atualizar o Produtos\n\n");

				break;
			case 4:
				System.out.println("Excluir Produto\n\n");

				break;
			default:
				System.out.println("\nOpção inválida! Por favor, escolha uma opção válida do menu\n");
				break;
			}
		}
	}
}
