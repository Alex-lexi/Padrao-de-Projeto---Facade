package src;

class ProdutoService {
    public boolean verificarEstoque(int id, int qtd) {
        System.out.println("Verificando estoque do produto " + id);
        return true;
    }
    public void atualizarEstoque(int id, int qtd) {
        System.out.println("Atualizando estoque do produto " + id + " em -" + qtd);
    }
}
