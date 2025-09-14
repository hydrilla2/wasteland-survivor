package game;

import edu.monash.fit2099.engine.displays.Display;

/**
 * Entry point of the game application.
 *
 * Responsible for initializing the game world, display fancy message,
 * and begins the main game loop.
 *
 * @author Adrian Kristanto
 * @modified Tan Ying Bin for writing javadoc
 * @version 1.0
 * @since 2025-09-14
 */
public class Application {
    /**
     * Main method to start the game.
     *
     * @param args command line arguments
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
