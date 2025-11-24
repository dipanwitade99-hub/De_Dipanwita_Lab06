import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PizzaGUIFrame extends JFrame {
    private final JRadioButton thinCrust, regularCrust, deepDish;
    private final JComboBox<String> sizeBox;
    private final JCheckBox[] toppings;
    private final JTextArea orderArea;

    private final String[] toppingNames = {
            "Pepperoni", "Mushrooms", "Onions",
            "Sausage", "Bacon", "Olives"
    };

    private final String[] sizes = {"Small", "Medium", "Large", "Super"};
    private final double[] sizePrices = {8.0, 12.0, 16.0, 20.0};
    private final double toppingPrice = 1.0;
    private final double taxRate = 0.07;

    public PizzaGUIFrame() {
        setLayout(new BorderLayout());

        // --- Crust Panel ---
        JPanel crustPanel = new JPanel(new GridLayout(3, 1));
        crustPanel.setBorder(new TitledBorder("Crust Type"));
        thinCrust = new JRadioButton("Thin");
        regularCrust = new JRadioButton("Regular");
        deepDish = new JRadioButton("Deep-Dish");
        ButtonGroup crustGroup = new ButtonGroup();
        crustGroup.add(thinCrust);
        crustGroup.add(regularCrust);
        crustGroup.add(deepDish);
        crustPanel.add(thinCrust);
        crustPanel.add(regularCrust);
        crustPanel.add(deepDish);

        // --- Size Panel ---
        JPanel sizePanel = new JPanel();
        sizePanel.setBorder(new TitledBorder("Pizza Size"));
        sizeBox = new JComboBox<>(sizes);
        sizePanel.add(sizeBox);

        // --- Toppings Panel ---
        JPanel toppingPanel = new JPanel(new GridLayout(toppingNames.length, 1));
        toppingPanel.setBorder(new TitledBorder("Toppings ($1.00 each)"));
        toppings = new JCheckBox[toppingNames.length];
        for (int i = 0; i < toppingNames.length; i++) {
            toppings[i] = new JCheckBox(toppingNames[i]);
            toppingPanel.add(toppings[i]);
        }

        // --- Order Display Area ---
        JPanel displayPanel = new JPanel();
        displayPanel.setBorder(new TitledBorder("Order Receipt"));
        orderArea = new JTextArea(10, 30);
        orderArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(orderArea);
        displayPanel.add(scrollPane);

        // --- Button Panel ---
        JPanel buttonPanel = new JPanel();
        JButton orderButton = new JButton("Order");
        JButton clearButton = new JButton("Clear");
        JButton quitButton = new JButton("Quit");

        buttonPanel.add(orderButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(quitButton);


        JPanel topPanel = new JPanel(new GridLayout(1, 3));
        topPanel.add(crustPanel);
        topPanel.add(sizePanel);
        topPanel.add(toppingPanel);

        add(topPanel, BorderLayout.NORTH);
        add(displayPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);


        orderButton.addActionListener(this::processOrder);
        clearButton.addActionListener(e -> clearForm());
        quitButton.addActionListener(e -> confirmQuit());


        setSize(600, 500);
        setLocationRelativeTo(null); // center window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void processOrder(ActionEvent e) {
        String crust = null;
        if (thinCrust.isSelected()) crust = "Thin";
        else if (regularCrust.isSelected()) crust = "Regular";
        else if (deepDish.isSelected()) crust = "Deep-Dish";

        if (crust == null) {
            JOptionPane.showMessageDialog(this, "Please select a crust type.");
            return;
        }

        int sizeIndex = sizeBox.getSelectedIndex();
        String size = sizes[sizeIndex];
        double basePrice = sizePrices[sizeIndex];

        StringBuilder toppingList = new StringBuilder();
        int toppingCount = 0;
        for (JCheckBox topping : toppings) {
            if (topping.isSelected()) {
                toppingList.append("  + ").append(topping.getText()).append("\n");
                toppingCount++;
            }
        }

        if (toppingCount == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one topping.");
            return;
        }

        double toppingsCost = toppingCount * toppingPrice;
        double subTotal = basePrice + toppingsCost;
        double tax = subTotal * taxRate;
        double total = subTotal + tax;

        // Build receipt
        StringBuilder receipt = new StringBuilder();
        receipt.append("=========================================\n");
        receipt.append(String.format("Crust: %-15s Size: %-8s\n", crust, size));
        receipt.append(String.format("Base Price: $%.2f\n", basePrice));
        receipt.append("Toppings:\n").append(toppingList);
        receipt.append(String.format("Toppings Price: $%.2f\n", toppingsCost));
        receipt.append(String.format("Subtotal:       $%.2f\n", subTotal));
        receipt.append(String.format("Tax (7%%):       $%.2f\n", tax));
        receipt.append("-----------------------------------------\n");
        receipt.append(String.format("TOTAL:          $%.2f\n", total));
        receipt.append("=========================================\n");

        orderArea.setText(receipt.toString());
    }

    private void clearForm() {

        thinCrust.setSelected(false);
        regularCrust.setSelected(false);
        deepDish.setSelected(false);


        sizeBox.setSelectedIndex(0);


        for (JCheckBox topping : toppings) {
            topping.setSelected(false);
        }


        orderArea.setText("");
    }

    private void confirmQuit() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to quit?",
                "Confirm Exit",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
