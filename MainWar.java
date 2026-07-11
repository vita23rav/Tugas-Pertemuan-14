public class MainWar {

    public static void main(String[] args) {

        SistemTiket sistemTiket = new SistemTiket();

        BotCalo bot = new BotCalo(sistemTiket);

        Thread botA = new Thread(bot, "Bot A");
        Thread botB = new Thread(bot, "Bot B");
        Thread botC = new Thread(bot, "Bot C");

        botA.start();
        botB.start();
        botC.start();

    }

}