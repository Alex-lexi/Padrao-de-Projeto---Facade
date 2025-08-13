package src;

public class EstoqueFacade {
    private ProdutoService produtoService;
    private PedidoService pedidoService;
    private RelatorioService relatorioService;

    public EstoqueFacade() {
        produtoService = new ProdutoService();
        pedidoService = new PedidoService();
        relatorioService = new RelatorioService();
    }

    public void registrarVenda(int produtoId, int quantidade) {
        if (produtoService.verificarEstoque(produtoId, quantidade)) {
            
            produtoService.atualizarEstoque(produtoId, quantidade);

            pedidoService.registrarPedido(produtoId, quantidade);

            relatorioService.atualizarRelatorio(produtoId, quantidade);
            
            System.out.println("Venda registrada com sucesso!");
        } else {
            System.out.println("Estoque insuficiente.");
        }
    }
}
