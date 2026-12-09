package Interfaces;

import javax.swing.JPanel;
import SwingUI.sprite;

import model.Pet;
import model.Player;

public interface Room {
    String path = "Assets/Backgrounds";

    String getBackgroundPath();
    void buildRoomContents(JPanel centerPanel, Pet pet, Player player, sprite petSprite, Runnable refresh);
}