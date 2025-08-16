import java.util.Random;

public class HW4 {

    public static int bossHealth = 700;
        public static int bossDamage = 50;
        public static String bossDefence;
        public static int[] heroesHealth = {280, 270, 250, 200};
        public static int[] heroesDamage = {20, 15, 10, 0};
        public static String[] heroesAttackType = {"Physical", "Magical", "Kinetic", "Medic"};
        public static int theMedicTreats = 40;
        public static int roundNumber;

        public static void main(String[] args) {
            printStatistics();
            while (!isGameOver()) {
                playRound();
            }
        }

        public static boolean isGameOver() {
            if (bossHealth <= 0) {
                System.out.println("Heroes won!!!");
                return true;
            }
            boolean allHeroesDead = true;
            for (int i = 0; i < heroesHealth.length; i++) {
                if (heroesHealth[i] > 0) {
                    allHeroesDead = false;
                    break;
                }
            }
            if (allHeroesDead) {
                System.out.println("Boss won!!!");
                return true;
            }
            return false;
        }

        public static void playRound() {
            roundNumber++;
            chooseBossDefence();
            bossAttack();
            heroesAttack();
            theMedicTreats();
            printStatistics();
        }

        public static void chooseBossDefence() {
            Random random = new Random();
            int randomIndex = random.nextInt(heroesAttackType.length - 1);
            bossDefence = heroesAttackType[randomIndex];
        }

        public static void heroesAttack() {
            for (int i = 0; i < heroesDamage.length; i++) {
                if (heroesHealth[i] > 0 && bossHealth > 0) {
                    int damage = heroesDamage[i];
                    if (i != 3) {
                        if (bossDefence.equals(heroesAttackType[i])) {
                            Random random = new Random();
                            int coef = random.nextInt(9) + 2;
                            damage *= coef;
                            System.out.println("Critical damage: " + damage);
                        }
                        bossHealth -= damage;
                        if (bossHealth < 0) {
                            bossHealth = 0;
                        }
                    }
                }
            }
        }

        public static void theMedicTreats() {
            if (heroesHealth[3] <= 0) {
                return;
            }
            for (int i = 0; i < heroesHealth.length; i++) {
                if (i != 3)
                if (heroesHealth[i] > 0 && heroesHealth[i] < 100) {
                    heroesHealth[i] += theMedicTreats;
                    if (heroesHealth[i] > 100) {
                        heroesHealth[i] = 100;
                    }
                    System.out.println("Medic healed " + heroesAttackType[i] + " for " + theMedicTreats);
                    break;
                }
            }
        }

        public static void bossAttack() {
            for (int i = 0; i < heroesHealth.length; i++) {
                if (heroesHealth[i] > 0) {
                    heroesHealth[i] -= bossDamage;
                    if (heroesHealth[i] < 0) {
                        heroesHealth[i] = 0;
                    }
                }
            }
        }

    public static void printStatistics() {
        System.out.println("ROUND " + roundNumber + " -------------");
        /*String defence;
        if (bossDefence == null) {
            defence = "No defence";
        } else {
            defence = bossDefence;
        }*/
        System.out.println("Boss health: " + bossHealth + " damage: " + bossDamage
                + " defence: " + (bossDefence == null ? "No defence" : bossDefence));
        for (int i = 0; i < heroesAttackType.length; i++) {
            System.out.println(heroesAttackType[i]
                    + " health: " + heroesHealth[i]
                    + " damage: " + heroesDamage[i]);
        }
    }
}

