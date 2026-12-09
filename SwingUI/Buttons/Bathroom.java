package SwingUI.Buttons;

import Interfaces.Room;
import SwingUI.sprite;

import javax.swing.JButton;
import javax.swing.JPanel;
import model.GameConfig;
import model.Pet;
import model.Player;

public class Bathroom implements Room {
    private String BACKGROUND_PATH = path + "/bathroom.jpg";

    @Override
    public String getBackgroundPath() {
        return BACKGROUND_PATH;
    }

    @Override
    public void buildRoomContents(JPanel centerPanel, Pet pet, Player player, sprite Gary, Runnable refresh) {
        JButton bathBtn = new JButton("Give Bath");
        bathBtn.addActionListener(e -> {
            pet.changeClean(GameConfig.BATH_BONUS);
            Gary.performAction("GaryIdle.jpg", GameConfig.BATH_X, GameConfig.BATH_Y, GameConfig.BATH_DURATION_MS, refresh);
            refresh.run();
        });
        centerPanel.add(bathBtn);
    }
}