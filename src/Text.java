import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Text {
    private static final Logger logger = LogManager.getLogger(Text.class);

    public static void main(String[] args) {
        System.out.println("Тест пошти...");

        // Це повідомлення НЕ прийде на пошту (рівень INFO)
        logger.info("Це просто інформація");

        // Це повідомлення МАЄ прийти на пошту (рівень ERROR)
        logger.error("Це тестова помилка для перевірки SMTP");
    }
}