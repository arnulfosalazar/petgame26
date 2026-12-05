package SwingUI;

import Interfaces.RoomButton;
import SwingUI.Buttons.Bathroom;
import SwingUI.Buttons.Bedroom;
import SwingUI.Buttons.LivingRoom;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.CardLayout;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class Menu {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // makes a window and names it 
            JFrame frame = new JFrame("Room Explorer");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // center it

            // this is to save states between uis
            // instead of recreating we just switch between layouts
            CardLayout cardLayout = new CardLayout();
            JPanel cardContainer = new JPanel(cardLayout);

            // Java doesn't let you pass methods in args 
            // so a Consumer lets you do that seamlessly which is useful for listeners (as show here)
            // we use it here to use the back button 
            // (to keep it owned by the Menu class and not have to instantiate it in the button classes)
            Consumer<String> navigateTo = screenName -> cardLayout.show(cardContainer, screenName); 

            // menu layout
            JPanel menuPanel = new JPanel();
            cardContainer.add(menuPanel, "Menu");

            // store buttons in a hashmap and create its button based on that
            Map<String, RoomButton> rooms = new HashMap<>();
            rooms.put("Bathroom", new Bathroom());
            rooms.put("Bedroom", new Bedroom());
            rooms.put("Living Room", new LivingRoom());

            for (Map.Entry<String, RoomButton> entry : rooms.entrySet()) {
                String roomName = entry.getKey(); 
                RoomButton room = entry.getValue(); // the actual type (Bathroom, Bedroom) etc, polymorphic var

                cardContainer.add(room.createRoomPanel(navigateTo), roomName);

                JButton button = new JButton(roomName);
                button.addActionListener(e -> navigateTo.accept(roomName));
                menuPanel.add(button);
            }

            frame.add(cardContainer);
            frame.setSize(450, 300);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
