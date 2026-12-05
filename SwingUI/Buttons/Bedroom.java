package SwingUI.Buttons;

import Interfaces.RoomButton;
import javax.swing.JButton;
import javax.swing.JPanel;

public class Bedroom implements RoomButton {
    private String BACKGROUND_PATH = path + "/Livingroom.jpg";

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
