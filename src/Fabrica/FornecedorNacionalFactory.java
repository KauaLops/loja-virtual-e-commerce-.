package Fabrica;

import Produtos.nacional.FreteNacional;
import Produtos.nacional.NotaFiscalNacional;
import Produtos.nacional.PagamentoNacional;

public class FornecedorNacionalFactory implements FornecedorFactory {
    @Override
    public Pagamento criarPagamento() {
        return new PagamentoNacional();
    }

    @Override
    public Frete criarFrete() {
        return new FreteNacional();
    }

    @Override
    public NotaFiscal criarNotaFiscal() {
        return new NotaFiscalNacional();
    }
}