public class ProcessadorProdutos extends ProcessadorArquivo {

    @Override
    public void validarEstrutura() {
        System.out.println("Validando estrutura do arquivo de produtos...");
    }

    @Override
    public void lerDados() {
        System.out.println("Lendo dados de produtos: código, descrição, preço e estoque...");
    }

    @Override
    public void processarDados() {
        System.out.println("Processando dados dos produtos...");
    }
}