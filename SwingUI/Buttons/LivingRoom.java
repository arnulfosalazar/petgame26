package SwingUI.Buttons;

import Interfaces.RoomButton;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.util.function.Consumer;

public class LivingRoom implements RoomButton {
    @Override
    public String getRoomName() {
        return "LivingRoom";
    }

    @Override
    public JPanel createRoomPanel(Consumer<String> navigateTo) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("You are in the LivingRoom.", JLabel.CENTER), BorderLayout.CENTER);

        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> navigateTo.accept("Menu"));
        panel.add(backButton, BorderLayout.SOUTH);

        return panel;
    }
}
