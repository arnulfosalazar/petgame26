package SwingUI.Buttons;

import Interfaces.Room;
import javax.swing.JButton;
import javax.swing.JPanel;

public class Bathroom implements Room {
    private String BACKGROUND_PATH = path + "/bathroom.jpg";

    @Override
    public String getBackgroundPath() {
        return BACKGROUND_PATH;
    }

    @Override
    public void buildRoomContents(JPanel centerPanel) {
        JButton lampBtn = new JButton("Turn On Lamp");
        lampBtn.addActionListener(e -> System.out.println("The Bathroom lamp is on."));
        centerPanel.add(lampBtn);
    }
}
