package entities;

public class Produtos {

	public String nomeProduto;
	public double preçoProduto;
	public int quantidadeProduto;
	
	public double ValorTotal_noEstoque() {
		
		return (preçoProduto * quantidadeProduto);
	}
	
	public double valorEstoque () {
		
		return preçoProduto*quantidadeProduto;
	}
	
	public void AdicionandoProduto_noEstoque(int quantidadeProduto) {
		
		this.quantidadeProduto += quantidadeProduto;
	}
	
	public void RemovendoProduto_doEstoque(int quantidadeProduto) {
		
		this.quantidadeProduto -= quantidadeProduto;
	}
}
