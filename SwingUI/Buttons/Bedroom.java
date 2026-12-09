package SwingUI.Buttons;

import Interfaces.Room;
import SwingUI.sprite;

import javax.swing.JButton;
import javax.swing.JPanel;
import model.GameConfig;
import model.Pet;
import model.Player;

public class Bedroom implements Room {
    private String BACKGROUND_PATH = path + "/bedroom.jpeg";

    @Override
    public String getBackgroundPath() {
        return BACKGROUND_PATH;
    }

    @Override
    public void buildRoomContents(JPanel centerPanel, Pet pet, Player player, sprite Gary, Runnable refresh) {
        JButton sleepBtn = new JButton("Sleep");
        sleepBtn.addActionListener(e -> {
            pet.changeStamina(GameConfig.SLEEP_BONUS);
            Gary.performAction("garySleep.png", GameConfig.SLEEP_X, GameConfig.SLEEP_Y, GameConfig.SLEEP_DURATION_MS, refresh);

            refresh.run();
        });
        centerPanel.add(sleepBtn);
    }
}