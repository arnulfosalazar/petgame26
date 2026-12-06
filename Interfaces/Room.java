package Interfaces;

import javax.swing.JPanel;
import model.Pet;
import model.Player;

public interface Room {
    String path = "Assets/Backgrounds";

    String getBackgroundPath();
    void buildRoomContents(JPanel centerPanel, Pet pet, Player player, Runnable refresh);
}