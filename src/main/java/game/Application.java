package game;

import edu.monash.fit2099.engine.displays.Display;

/**
 * <h1>Application</h1>
 * The Application program implements a Winter Survival Game
 * that can be simulated as its sole purpose.
 * <p>
 *      Giving proper comments in your program makes it more user-friendly,
 *      and it is assumed as a high quality code.
 * </p>
 *
 * @author Tan Ying Bin
 */
public class Application {
    /**
     * The main entry point for the application,
     * it simulates an Explorer surviving in the winter,
     * it will end once the explorer lose consciousness
     * @param args command line arguments passed in this program(not used in this application)
     */
    public static void main(String[] args) {
        Display terminalDisplay = new Display();
        Earth earth = new Earth(terminalDisplay);
        try{
            for (String line : FancyMessage.GAME_TITLE.split("\n")) {
                new Display().println(line);
                try {
                    Thread.sleep(200);
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
            }

            earth.constructWorld();
            earth.run();
        }
        catch (Exception e) {
            // General exception, to help debugging.
            e.printStackTrace();
        }
    }
}
