package Interfaces;

import javax.swing.JPanel;

public interface RoomButton {
    String path = "Assets/Backgrounds"; // give it to every class that implements this interface to help with the path finding
    // I had a file say "assets/baCkgrounds" and another "Assets/backgrounds", 
    // so this will help control the path FROM ONE central point

    String getBackgroundPath();
    void buildRoomContents(JPanel centerPanel);
}
