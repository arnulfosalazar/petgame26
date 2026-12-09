package SwingUI;

import javax.imageio.ImageIO;
import javax.swing.Timer;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;

public class sprite {
    private static final String SPRITE_PATH = "Assets/GaryPics/"; // path to garys images

    // gary Sprite Settings
    public static final String IDLE_IMAGE = "GaryIdle.jpg";
    public static final double DEFAULT_X = 0.43;
    public static final double DEFAULT_Y = 0.51;

    private Image image;
    private double relX;
    private double relY;
    private double relWidth;
    private double relHeight;
    private Timer resetTimer;

    public sprite(String fileName, double startRelX, double startRelY, double relWidth, double relHeight) {
        this.relX = startRelX;
        this.relY = startRelY;
        this.relWidth = relWidth;
        this.relHeight = relHeight;
        setImage(fileName);
    }

    public void setImage(String fileName) {
        String fullPath = SPRITE_PATH + fileName;
        try {
            this.image = ImageIO.read(new File(fullPath));
        } catch (IOException e) {
            System.err.println("Could not load sprite: " + fullPath);
            e.printStackTrace();
        }
    }

    public void setPosition(double newRelX, double newRelY) {
        this.relX = newRelX;
        this.relY = newRelY;
    }

    // immediately teleports Gary back to his default spot and idle image
    public void resetToIdle() {
        if (resetTimer != null && resetTimer.isRunning()) {
            resetTimer.stop();
        }
        setImage(IDLE_IMAGE);
        setPosition(DEFAULT_X, DEFAULT_Y);
    }

    // moves Gary, changes his image, and returns to idle after durationMs
    public void performAction(String actionImage, double targetRelX, double targetRelY, int durationMs, Runnable refresh) {

        // stop timer if its running
        if (resetTimer != null && resetTimer.isRunning()) {
            resetTimer.stop();
        }

        // start doing the action (sleep, eat, etc)
        setImage(actionImage);
        setPosition(targetRelX, targetRelY);
        refresh.run();

        // return to the default when action is done
        resetTimer = new Timer(durationMs, e -> {
            resetToIdle();
            refresh.run();
        });

        resetTimer.setRepeats(false);
        resetTimer.start();
    }

    // scale gary dynamically based on the screen size
    //we don't want gary dissapearing off screen when we resize and ruin the animations too
    public void draw(Graphics g, int panelWidth, int panelHeight) {
        if (image != null) {
            int drawX = (int) (relX * panelWidth);
            int drawY = (int) (relY * panelHeight);
            int drawW = (int) (relWidth * panelWidth);
            int drawH = (int) (relHeight * panelHeight);
            g.drawImage(image, drawX, drawY, drawW, drawH, null);
        }
    }
}
