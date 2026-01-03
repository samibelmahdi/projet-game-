package game.combat;

import game.units.Unit;

public class CombatSystem {

    public static void attack(Unit attacker, Unit defender) {

        // حساب المسافة (Manhattan distance)
        int distance = Math.abs(attacker.getX() - defender.getX())
                + Math.abs(attacker.getY() - defender.getY());

        // تحقق من المدى
        if (distance > attacker.getRange()) {
            return; // الهدف بعيد
        }

        // حساب الضرر
        int damage = attacker.getDamage() + attacker.getAttack()
                - defender.getDefense();

        if (damage < 1) damage = 1;

        defender.takeDamage(damage);

        System.out.println(attacker.getClass().getSimpleName()
                + " ضرب "
                + defender.getClass().getSimpleName()
                + " (-" + damage + " HP)");

        // تحقق من الموت
        if (!defender.isAlive()) {
            System.out.println("☠️ "
                    + defender.getClass().getSimpleName()
                    + " مات!");
        }
    }
}
