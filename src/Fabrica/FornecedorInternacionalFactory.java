package Fabrica;

import Produtos.internacional.FreteInternacional;
import Produtos.internacional.NotaFiscalInternacional;
import Produtos.internacional.PagamentoInternacional;

public class FornecedorInternacionalFactory implements FornecedorFactory {
    @Override
    public Pagamento criarPagamento() {
        return new PagamentoInternacional();
    }

    @Override
    public Frete criarFrete() {
        return new FreteInternacional();
    }

    @Override
    public NotaFiscal criarNotaFiscal() {
        return new NotaFiscalInternacional();
    }
}