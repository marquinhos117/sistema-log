public class Application {
    public static void main(String[] args) {
        // Obtendo a instância pela primeira vez
        Logger logger1 = Logger.getInstance();
        logger1.log("Iniciando o Módulo de Vendas");

        // Obtendo a instância em outro ponto do sistema
        Logger logger2 = Logger.getInstance();
        logger2.log("Erro na conexão com o banco de dados");

        // Verificação de identidade
        System.out.println("--- Verificação ---");
        if (logger1 == logger2) {
            System.out.println("Sucesso: logger1 e logger2 apontam para a MESMA instância.");
        } else {
            System.out.println("Erro: Existem instâncias duplicadas!");
        }

        // Exibindo o hashcode (endereço) para comprovar
        System.out.println("ID Logger 1: " + logger1.hashCode());
        System.out.println("ID Logger 2: " + logger2.hashCode());
    }
}