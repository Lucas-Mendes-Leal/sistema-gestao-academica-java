package utils;

public class LimparConsole {
    public static void limparConsole() {
        try {
            String os = System.getProperty("os.name");

            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            System.err.println("Erro ao tentar limpar o console: " + e.getMessage());
        }
    }

    public static void limparConsoleDelay(int milisegundos) {
        try {
            String os = System.getProperty("os.name");

            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }

            Thread.sleep(milisegundos);
        } catch (Exception e) {
            System.err.println("Erro ao tentar limpar o console: " + e.getMessage());
        }
    }
}
