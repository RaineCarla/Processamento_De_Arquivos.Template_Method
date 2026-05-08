public class ProcessadorClientes  extends ProcessadorArquivo {

    @Override
    public void validarEstrutura() {
        System.out.println("Validando estrutura do arquivo de clientes...");
    }

    @Override
    public void lerDados() {
        System.out.println("Lendo dados de clientes: nome, CPF, email e telefone...");
    }

    @Override
    public void processarDados() {
        System.out.println("Processando dados dos clientes...");
    }
}