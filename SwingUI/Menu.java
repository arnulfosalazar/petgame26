package SwingUI;

import Interfaces.RoomButton;
import SwingUI.Buttons.Bathroom;
import SwingUI.Buttons.Bedroom;
import SwingUI.Buttons.LivingRoom;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;

import java.util.HashMap;
import java.util.Map;

public class Menu {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // makes a window and names it 
            JFrame frame = new JFrame("Feed a gary");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // make sure java stops running when frame is closed
            frame.setLayout(new BorderLayout());

            // this is to save states between uis
            // instead of recreating we just switch between layouts
            CardLayout cardLayout = new CardLayout();
            JPanel cardContainer = new JPanel(cardLayout);

            JPanel navBar = new JPanel();

            // store buttons in a hashmap and create its button based on that
            Map<String, RoomButton> rooms = new HashMap<>();
            rooms.put("Bathroom", new Bathroom());
            rooms.put("Bedroom", new Bedroom());
            rooms.put("Living Room", new LivingRoom());

            for (Map.Entry<String, RoomButton> entry : rooms.entrySet()) {
                String roomName = entry.getKey();
                RoomButton room = entry.getValue();

                // create the background using its path
                JPanel mainPanel = new createBackground(room.getBackgroundPath(), new BorderLayout(10, 10));

                JLabel title = new JLabel(roomName, JLabel.CENTER);
                title.setForeground(Color.WHITE);
                mainPanel.add(title, BorderLayout.NORTH);

                // create the rooms and their required buttons
                JPanel centerPanel = new JPanel();
                centerPanel.setOpaque(false);
                room.buildRoomContents(centerPanel);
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

            frame.add(cardContainer);
            frame.setSize(450, 300);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
