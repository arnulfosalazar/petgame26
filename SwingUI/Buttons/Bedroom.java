package SwingUI.Buttons;

import Interfaces.Room;
import javax.swing.JButton;
import javax.swing.JPanel;

public class Bedroom implements Room {
    private String BACKGROUND_PATH = path + "/bedroom.jpeg";

    @Override
    public String getBackgroundPath() {
        return BACKGROUND_PATH;
    }

    @Override
    public void buildRoomContents(JPanel centerPanel) {
        JButton lampBtn = new JButton("Turn On Lamp");
        lampBtn.addActionListener(e -> System.out.println("The Bedroom lamp is on."));
        centerPanel.add(lampBtn);
    }
}
