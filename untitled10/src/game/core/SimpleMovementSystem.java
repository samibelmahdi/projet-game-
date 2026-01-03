package game.core;

import game.map.GameMap;
import game.units.Unit;
import java.util.List;

public class SimpleMovementSystem {

    /**
     * يحرك وحدة واحدة حسب الإدخال
     */
    public static void move(Unit unit, char input,
                            GameMap map, List<Unit> units) {

        int newX = unit.getX();
        int newY = unit.getY();

        // تحديد الاتجاه
        switch (input) {
            case 'w': newY--; break; // فوق
            case 's': newY++; break; // تحت
            case 'a': newX--; break; // يسار
            case 'd': newX++; break; // يمين
            default:
                return;
        }

        // 1️⃣ تحقق من حدود الخريطة
        if (!map.isInside(newX, newY)) {
            System.out.println("🚫 خارج الخريطة");
            return;
        }

        // 2️⃣ تحقق من قابلية المشي (ماء / جبل...)
        if (!map.isWalkable(newX, newY)) {
            System.out.println("🌊 ممنوع المشي هنا");
            return;
        }

        // 3️⃣ منع وحدتين في نفس الخانة
        for (Unit u : units) {
            if (u != unit && u.getX() == newX && u.getY() == newY) {
                System.out.println("⛔️ الخانة مشغولة بوحدة أخرى");
                return;
            }
        }

        // 4️⃣ تنفيذ الحركة
        unit.setPosition(newX, newY);
    }
}