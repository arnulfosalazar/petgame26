package Interfaces;

import javax.swing.JPanel;
import java.util.function.Consumer;

public interface RoomButton {
    String getRoomName();
    JPanel createRoomPanel(Consumer<String> navigateTo);
}
