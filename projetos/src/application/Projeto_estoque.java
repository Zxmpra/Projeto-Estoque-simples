package application;

import java.util.Scanner;
import entities.Produtos;

public class Projeto_estoque {

	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)){
			
			Produtos produto = new Produtos();
			
			System.out.print("\n====== GERENCIADOR DE ESTOQUE ======\n");
			
			System.out.print("\n-> Digite o nome do produto: ");
			produto.nomeProduto = sc.nextLine();
			
			System.out.print("\n-> Digite o preço do produto (ex: 900,00): R$ ");
			produto.preçoProduto = sc.nextDouble();
			
			System.out.print("\n-> Digite a quantidade do produto: ");
			produto.quantidadeProduto = sc.nextInt();
			
			System.out.printf("\n|Produto %s|\n-> Valor: R$ %.2f\n-> Quantidade: %d\n-> Valor total: R$ %.2f\n", produto.nomeProduto, produto.preçoProduto, produto.quantidadeProduto, produto.valorEstoque());
			
			System.out.print("\n-> Deseja adicionar ou remover produtos?\n");
			System.out.print("[1]- Adicionar produto\n[2]- Remover produto\n[3]- Sair\n");
			System.out.print("\n-> Escolha: ");
			int decisao = sc.nextInt();
			
			if (decisao == 1) {
				
				System.out.printf("\n-> Digite a quantidade de %s que deseja adicionar: ", produto.nomeProduto);
				int quantidadeProduto = sc.nextInt();
				produto.AdicionandoProduto_noEstoque(quantidadeProduto);
				
				System.out.print("\nDados atualizados!\n");
				System.out.printf("\n|Produto %s|\n-> Valor: R$ %.2f\n-> Quantidade: %d\n-> Valor total: R$ %.2f\n", produto.nomeProduto, produto.preçoProduto, produto.quantidadeProduto, produto.valorEstoque());
			}
			else if (decisao == 2) {
			
				System.out.printf("\n-> Digite a quantidade de %s que deseja remover: ", produto.nomeProduto);
				int quantidadeProduto = sc.nextInt();
				produto.RemovendoProduto_doEstoque(quantidadeProduto);
				
				System.out.print("Dados atualizados!");
				System.out.printf("\n|Produto %s|\n-> Valor: R$ %.2f\n-> Quantidade: %d\n-> Valor total: R$ %.2f\n", produto.nomeProduto, produto.preçoProduto, produto.quantidadeProduto, produto.valorEstoque());
			}
			else if (decisao == 3) {
				
				System.out.print("\\n====== FECHANDO GERENCIADOR DE ESTOQUE ======\\n");
			}
			
			sc.close();
		}
	}
}
