package SwingUI;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.LayoutManager;
import java.io.File;
import java.io.IOException;

public class createRoomImage extends JPanel {
    private Image backgroundImage;
    private sprite garySprite; // gary as a file 

    public createRoomImage(String imagePath, LayoutManager layout) {
        super(layout); // call the JPanel constructor with the specific layout you pass
        try {
            backgroundImage = ImageIO.read(new File(imagePath)); // loads in the image into memory
        } catch (IOException e) {
            System.err.println("Could not load background image: " + imagePath);
            e.printStackTrace();
        }
    }

    public void setCharacter(sprite garySprite) {
        this.garySprite = garySprite;
    }

    // swing calls this method every time it needs to be resized or drawn again
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // call this to reset the graphics on the screen
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this); // this refers to the createBackground obj
        }

        if (garySprite != null) {
            garySprite.draw(g, getWidth(), getHeight());
        }
    }
}
