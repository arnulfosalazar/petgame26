package SwingUI.Buttons;

import Interfaces.Room;
import SwingUI.sprite;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import model.Food;
import model.GameConfig;
import model.KelpTreat;
import model.Pet;
import model.Player;
import model.SnailFood;

public class LivingRoom implements Room {
    private String BACKGROUND_PATH = path + "/Livingroom.jpg"; // path comes from the Room interface

    @Override
    public String getBackgroundPath() {
        return BACKGROUND_PATH;
    }

    //Build things for this specific room and add it to the centerPanel panel
    //They won't show up until we go to this room
    //(The living room by default shows up first, so in this case it will show up)
    @Override
    public void buildRoomContents(JPanel centerPanel, Pet pet, Player player, sprite Gary, Runnable refresh) {
        //One button per food, made in a loop (polymorphism: all are Food)
        Food[] menu = { new SnailFood(), new KelpTreat() };
        for (Food food : menu) {
            JButton btn = new JButton(food.getName() + " ($" + food.getPrice() + ")");
            btn.addActionListener(e -> {
                if (!player.feed(pet, food)) {
                    JOptionPane.showMessageDialog(centerPanel, "Not enough coins!");
                }
                else {
                    Gary.performAction("garyEat.png", GameConfig.EAT_X, GameConfig.EAT_Y, GameConfig.EAT_DURATION_MS, refresh);
                }
                refresh.run(); //Update the numbers on screen
            });
            centerPanel.add(btn);
        }

        JButton playBtn = new JButton("Pet Gary");
        playBtn.addActionListener(e -> {
            pet.changeHappiness(GameConfig.PLAY_BONUS);
            refresh.run();
            JOptionPane.showMessageDialog(centerPanel, pet.speak());
        });
        centerPanel.add(playBtn);
    }
}