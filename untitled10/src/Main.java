import java.util.Scanner;
import game.core.GameEngine;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("=== Main Menu ===");
            System.out.println("1. New Game");
            System.out.println("2. Load Game");
            System.out.println("3. Exit");
            System.out.print("اختر خيارك: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    GameEngine game = new GameEngine();
                    game.start(); // يبدأ لعبة جديدة
                    break;
                case "2":
                    System.out.println("تحميل اللعبة... (هنا تضيف منطق التحميل لاحقاً)");
                    // TODO: أضف كود تحميل اللعبة من ملف أو قاعدة بيانات
                    break;
                case "3":
                    System.out.println("إلى اللقاء!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("خيار غير صحيح، حاول مرة أخرى.");
            }
        }
    }
}
