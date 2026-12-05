package SwingUI.Buttons;

import Interfaces.RoomButton;
import javax.swing.JButton;
import javax.swing.JPanel;

public class LivingRoom implements RoomButton {
    private String BACKGROUND_PATH = path + "/Livingroom.jpg"; // path comes from RoomButton interface

    @Override
    public String getBackgroundPath() {
        return BACKGROUND_PATH;
    }

    
    // build things for this specific room and add it to the centerPanel panel
    // they won't show up until we go to this room
    // (the living room by default shows up first, so in this case it will show up)
    @Override
    public void buildRoomContents(JPanel centerPanel) {
        JButton lampBtn = new JButton("Turn On Lamp");
        lampBtn.addActionListener(e -> System.out.println("The living room lamp is on."));
        centerPanel.add(lampBtn);
    }
}
