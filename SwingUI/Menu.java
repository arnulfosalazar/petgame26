package SwingUI;

import Interfaces.Room;
import SwingUI.Buttons.Bathroom;
import SwingUI.Buttons.Bedroom;
import SwingUI.Buttons.LivingRoom;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import model.GameConfig;
import model.Gary;
import model.Player;

public class Menu {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // makes a window and names it
            JFrame frame = new JFrame("Feed a gary");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // make sure java stops running when frame is closed
            frame.setLayout(new BorderLayout());

            // the game objects: one Gary and one player, shared by every room
            Gary gary = new Gary();
            Player player = new Player();

            // status bar at the top showing Gary's stats and the coins
            JLabel statusLabel = new JLabel("", JLabel.CENTER);
            Runnable refresh = () -> statusLabel.setText(
                "Hunger: " + gary.getHunger()
                + "   Happy: " + gary.getHappiness()
                + "   Stamina: " + gary.getStamina()
                + "   Clean: " + gary.getClean()
                + "   Coins: " + player.getCoins());
            refresh.run(); // show the starting numbers
            frame.add(statusLabel, BorderLayout.NORTH);

            // this is to save states between uis
            // instead of recreating we just switch between panels we create
            CardLayout cardLayout = new CardLayout();
            JPanel cardContainer = new JPanel(cardLayout);

            JPanel navBar = new JPanel();

            // store room names in a map and create its buttons based on that (in the loop)
            // LinkedHashMap keeps the rooms in the order we add them
            Map<String, Room> rooms = new LinkedHashMap<>();
            rooms.put("Bathroom", new Bathroom());
            rooms.put("Bedroom", new Bedroom());
            rooms.put("Living Room", new LivingRoom());

            for (Map.Entry<String, Room> entry : rooms.entrySet()) {
                String roomName = entry.getKey();
                Room room = entry.getValue();

                // create the background using its path from the room class
                JPanel mainPanel = new createBackground(room.getBackgroundPath(), new BorderLayout(10, 10));

                // tell them where they are (living room, bedroom, etc)
                JLabel title = new JLabel(roomName, JLabel.CENTER);
                title.setForeground(Color.WHITE);
                mainPanel.add(title, BorderLayout.NORTH);

                // load all the ui components the room is supposed to have
                // the room gets Gary, the player, and the refresh callback
                JPanel centerPanel = new JPanel();
                centerPanel.setOpaque(false);
                room.buildRoomContents(centerPanel, gary, player, refresh);
                mainPanel.add(centerPanel, BorderLayout.CENTER);

                // add everything into the card container to hide until we need to show them
                cardContainer.add(mainPanel, roomName);

                // add the navigation buttons to the nav bar to switch between rooms
                JButton navButton = new JButton(roomName);
                navButton.addActionListener(e -> cardLayout.show(cardContainer, roomName));
                navBar.add(navButton);
            }

            // start in the living room
            cardLayout.show(cardContainer, "Living Room");

            // position the bars accordingly
            frame.add(cardContainer, BorderLayout.CENTER);
            frame.add(navBar, BorderLayout.SOUTH);

            // time passes: every few seconds Gary loses stats
            new Timer(GameConfig.TICK_SECONDS * 1000, e -> {
                gary.tick();
                refresh.run();
            }).start();

            frame.setSize(600, 350);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}