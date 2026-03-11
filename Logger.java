public class Logger {
    // 1. Atributo estático que armazenará a única instância da classe
    private static Logger instance;
    private String logFile;

    // 2. Construtor PRIVADO: impede que outras classes usem 'new Logger()'
    private Logger() {
        this.logFile = "app.log";
    }

    // 3. Método estático global para obter a instância
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    // Método de negócio (o que o logger realmente faz)
    public void log(String message) {
        System.out.println("[LOG]: " + message + " -> Gravado em: " + logFile);
    }
}