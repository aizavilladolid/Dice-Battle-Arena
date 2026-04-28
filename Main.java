public class Main {
    public static void main(String[] args) {
        // Create fighters
        Fighter knight = new Fighter("Knight", 30, 5);
        Fighter goblin = new Fighter("Goblin", 20, 3);

        // Print starting stats
        BattleUtils.printBattleLog(knight.getName() + " enters the arena with " + knight.getHp() + " HP.");
        BattleUtils.printBattleLog(goblin.getName() + " enters the arena with " + goblin.getHp() + " HP.");
    
    // Winner announcement
        if (knight.isAlive()) {
            BattleUtils.printBattleLog(knight.getName() + " is the winner!");
        } else if (goblin.isAlive()) {
            BattleUtils.printBattleLog(goblin.getName() + " is the winner!");
        } else {
            BattleUtils.printBattleLog("Both fighters have fallen. It's a draw!");
        }
    }
}
