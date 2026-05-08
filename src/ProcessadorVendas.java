public class ProcessadorVendas extends ProcessadorArquivo {

    @Override
    public void validarEstrutura() {
        System.out.println("Validando estrutura do arquivo de vendas...");
    }

    @Override
    public void lerDados() {
        System.out.println("Lendo dados das vendas: data, produto, quantidade e valor total...");
    }

    @Override
    public void processarDados() {
        System.out.println("Processando dados das vendas...");
    }
}