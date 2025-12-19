import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

interface LoggerInterface {
    void logInfo(String message);
    void logWarning(String message);
    void logError(String message);
}

class OldLogger {
    private String fileName;

    public OldLogger(String fileName) {
        this.fileName = fileName;
    }

    public void write(String level, String message) {
        try {
            FileWriter fw = new FileWriter(fileName, true);
            PrintWriter pw = new PrintWriter(fw);
            String logEntry = "[" + level + "] " + message;
            pw.println(logEntry);
            pw.close();
            fw.close();
            System.out.println(logEntry + " (старый логгер)");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class OldLoggerAdapter implements LoggerInterface {
    private OldLogger oldLogger;

    public OldLoggerAdapter(OldLogger oldLogger) {
        this.oldLogger = oldLogger;
    }

    public void logInfo(String message) {
        oldLogger.write("INFO", message);
    }

    public void logWarning(String message) {
        oldLogger.write("WARNING", message);
    }

    public void logError(String message) {
        oldLogger.write("ERROR", message);
    }
}

class NewLogger implements LoggerInterface {
    public void logInfo(String message) {
        System.out.println("[INFO] " + message + " (новый логгер, облако)");
    }

    public void logWarning(String message) {
        System.out.println("[WARNING] " + message + " (новый логгер, облако)");
    }

    public void logError(String message) {
        System.out.println("[ERROR] " + message + " (новый логгер, облако)");
    }
}

class LoggerFactory {
    public static LoggerInterface getLogger() {
        String type = "old";
        if (type.equalsIgnoreCase("new")) {
            return new NewLogger();
        } else {
            return new OldLoggerAdapter(new OldLogger("app.log"));
        }
    }
}

public class Main {
    public static void main(String[] args) {
        LoggerInterface logger = LoggerFactory.getLogger();
        logger.logInfo("Приложение запущено");
        logger.logWarning("Это предупреждение");
        logger.logError("Произошла ошибка");
    }
}
