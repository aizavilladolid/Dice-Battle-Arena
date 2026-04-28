import java.util.Random;

public class BattleUtils {
    private static Random rand = new Random();

    /**
     * Rolls a dice for attack damage.
     * @return random number between 1 and 6
     */
    public static int rollAttack() {
        return rand.nextInt(6) + 1; // gives 1 to 6
    }

     /**
     * Rolls a dice for attack damage with a bonus.
     * @param bonus extra points added to the roll
     * @return random number between 1 and 6 plus bonus
     */
    public static int rollAttack(int bonus) {
        return rand.nextInt(6) + 1 + bonus;
    }

    /**
 * Rolls a dice with custom range.
 * @param min lowest possible value
 * @param max highest possible value
 * @return random number between min and max
 */
public static int rollAttack(int min, int max) {
    return rand.nextInt((max - min) + 1) + min;
}

/**
     * Prints a simple battle log message.
     * @param message the text to display
     */
    public static void printBattleLog(String message) {
        System.out.println(message);
    }

}
