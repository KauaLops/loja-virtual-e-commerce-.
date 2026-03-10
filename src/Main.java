import Fabrica.FornecedorFactory;
import Fabrica.FornecedorInternacionalFactory;
import Fabrica.FornecedorNacionalFactory;
import Servico.CheckoutService;


public class Main {
    public static void main(String[] args) {

        String pedidoId = "PED-10";
        double valorProdutos = 99.0;
        double pesoKg = 2.0;
        String cepDestino = "12345-678";


        System.out.println("=== TESTE COM FORNECEDOR NACIONAL ===");
        FornecedorFactory nacionalFactory = new FornecedorNacionalFactory();
        CheckoutService checkoutNacional = new CheckoutService(nacionalFactory);
        checkoutNacional.finalizarCompra(pedidoId, valorProdutos, pesoKg, cepDestino);


        System.out.println("=== TESTE COM FORNECEDOR INTERNACIONAL ===");
        FornecedorFactory internacionalFactory = new FornecedorInternacionalFactory();
        CheckoutService checkoutInternacional = new CheckoutService(internacionalFactory);
        checkoutInternacional.finalizarCompra(pedidoId, valorProdutos, pesoKg, cepDestino);
    }
}