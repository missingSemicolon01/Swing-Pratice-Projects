import javax.swing.*;
import java.awt.*;

import com.formdev.flatlaf.FlatLightLaf;

void main() {
    SwingUtilities.invokeLater(() -> {

        FlatLightLaf.setGlobalExtraDefaults(java.util.Map.of(
                "@accentColor", "#C0702A",
                "@background", "#EFE6DA"));
        FlatLightLaf.setup();
        UIManager.put("Button.arc", 999);
        UIManager.put("defaultFont", new Font("Bahnschrift", Font.PLAIN, 17));

        /* Frame */
        JFrame f = new JFrame("Coffee Shop Order System");
        f.setIconImage(new ImageIcon("LOGO.png").getImage());

        /* General Labels */
        JLabel selectDrink = new JLabel("Select drink:", JLabel.CENTER);
        JLabel size = new JLabel("Size:", JLabel.CENTER);
        JLabel quantity = new JLabel("Quantity:", JLabel.CENTER);
        JLabel extras = new JLabel("Extras:", JLabel.CENTER);
        JLabel total = new JLabel("Total: 0.0€", JLabel.CENTER);


        /* -------------------- Input Components -------------------- */

        /* Drinks Options */
        String[] drinks = new String[]{"Coffee", "Tea", "Chocolate"};
        JComboBox<String> drinksChoice = new JComboBox<>(drinks);
        drinksChoice.setFocusable(false);

        /* Setting icons for every drink */
        ImageIcon[] drinkIcons = {
                new ImageIcon("coffee.png"),
                new ImageIcon("tea-cup.png"),
                new ImageIcon("hot-chocolate.png")
        };
        for (int i = 0; i < drinkIcons.length; i++) // Resizing every icon
        {
            Image small = drinkIcons[i].getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
            drinkIcons[i] = new ImageIcon(small);
        }

        /* Panel for drinks and their icons */
        JPanel drinksPanel = new JPanel(new FlowLayout());
        JLabel drinkImage = new JLabel();
        drinkImage.setIcon(drinkIcons[0]);
        drinksPanel.add(drinksChoice);
        drinksPanel.add(drinkImage);
        drinksChoice.addActionListener(_ -> drinkImage.setIcon(drinkIcons[drinksChoice.getSelectedIndex()]));

        /* Size Option Buttons */
        JRadioButton smallSize = new JRadioButton("Small", true);
        JRadioButton largeSize = new JRadioButton("Large");
        smallSize.setFocusable(false);
        largeSize.setFocusable(false);
        ButtonGroup drinksSizeGroup = new ButtonGroup();
        drinksSizeGroup.add(smallSize);
        drinksSizeGroup.add(largeSize);

        /* Panel for sizes RadioButtons */
        JPanel sizesPanel = new JPanel(new GridLayout(0, 2));
        sizesPanel.add(smallSize);
        sizesPanel.add(largeSize);

        /* Quantity of drinks option */
        JSpinner drinksQuantity = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        drinksQuantity.setPreferredSize(new Dimension(70, 30));
        JFormattedTextField quantityField = ((JSpinner.DefaultEditor) drinksQuantity.getEditor()).getTextField();
        quantityField.setEditable(false);
        quantityField.setFocusable(false);

        /* Panel For Drinks Quantity */
        JPanel quantityPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        quantityPanel.add(drinksQuantity);

        /* Extras Options */
        JCheckBox extraMilk = new JCheckBox("Extra milk(+0.50€)");
        JCheckBox extraSyrup = new JCheckBox("Extra syrup(+0.70€)");
        extraMilk.setFocusable(false);
        extraSyrup.setFocusable(false);

        /* Panel for extras */
        JPanel extrasPanel = new JPanel(new BorderLayout());
        extrasPanel.add(extraMilk, BorderLayout.NORTH);
        extrasPanel.add(extraSyrup, BorderLayout.SOUTH);

        /* Calculate Button */
        JButton calculate = new JButton("Calculate");
        calculate.setFocusable(false);

        /* Clear Button(For resetting options to default)*/
        JButton clear = new JButton("Clear");
        clear.setFocusable(false);

        /* Confirm the order button */
        JButton confirm = new JButton("Confirm");
        confirm.setFocusable(false);
        confirm.setEnabled(false);

        /* ----------------------- Main Panel -----------------------*/

        /* Drawing an image in the background */
        Image background = new ImageIcon("coffee-background.jpg").getImage();

        JPanel p = new JPanel(new GridLayout(0, 2, 10, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
                g.setColor(new Color(255, 255, 255, 190));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        p.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        /* Make sub-panels and buttons transparent so the background image shows through them */
        drinksPanel.setOpaque(false);
        sizesPanel.setOpaque(false);
        quantityPanel.setOpaque(false);
        extrasPanel.setOpaque(false);
        smallSize.setOpaque(false);
        largeSize.setOpaque(false);
        extraMilk.setOpaque(false);
        extraSyrup.setOpaque(false);

        /* Adding everything to the main panel */
        p.add(selectDrink);
        p.add(drinksPanel);
        p.add(size);
        p.add(sizesPanel);
        p.add(quantity);
        p.add(quantityPanel);
        p.add(extras);
        p.add(extrasPanel);
        p.add(calculate);
        p.add(clear);
        p.add(confirm);
        p.add(total);

        /* Checking if any change of options is made so we calculate again before confirming */
        drinksChoice.addActionListener(_ -> confirm.setEnabled(false));
        smallSize.addActionListener(_ -> confirm.setEnabled(false));
        largeSize.addActionListener(_ -> confirm.setEnabled(false));
        extraMilk.addActionListener(_ -> confirm.setEnabled(false));
        extraSyrup.addActionListener(_ -> confirm.setEnabled(false));
        drinksQuantity.addChangeListener(_ -> confirm.setEnabled(false));

        if(drinksChoice.getSelectedIndex()==1){
            extraMilk.setSelected(false);
        }
        /* Calculating Total Price */
        calculate.addActionListener(_ -> {

            double sum = calculateCost(
                    drinksChoice.getSelectedIndex(),
                    (Integer) drinksQuantity.getValue(),
                    largeSize.isSelected(),
                    extraMilk.isSelected(),
                    extraSyrup.isSelected());
            total.setText("Total: " + sum + "€");
            confirm.setEnabled(true);

        });

        /* Resetting all options to default */
        clear.addActionListener(_ -> {

            drinksQuantity.setValue(1);
            drinksChoice.setSelectedIndex(0);
            smallSize.setSelected(true);
            extraSyrup.setSelected(false);
            extraMilk.setSelected(false);
            total.setText("Total: 0.0€");
            confirm.setEnabled(false);

        });

        /* Confirming the order */
        confirm.addActionListener(_ -> {

            String extrasText = "None";
            if (extraMilk.isSelected() && extraSyrup.isSelected()) {
                extrasText = "Extra milk, Extra syrup";
            } else if (extraMilk.isSelected()) {
                extrasText = "Extra milk";
            } else if (extraSyrup.isSelected()) {
                extrasText = "Extra syrup";
            }

            /* Order placed message with all the details */
            String message = "Your order has been placed successfully!\n\n"
                    + "Drink: " + drinksChoice.getSelectedItem() + "\n"
                    + "Size: " + (largeSize.isSelected() ? "Large" : "Small") + "\n"
                    + "Quantity: " + drinksQuantity.getValue() + "\n"
                    + "Extras: " + extrasText + "\n"
                    + total.getText() + "\n\n"
                    + "Thank you!";

            JOptionPane.showMessageDialog(f, message, "Order confirmed",
                    JOptionPane.INFORMATION_MESSAGE,
                    drinkIcons[drinksChoice.getSelectedIndex()]);

            clear.doClick(); // Resetting every option for a new order

        });

        f.setContentPane(p);
        f.setResizable(false);
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);

    });
}

double calculateCost(int drinkIndex, int quantity, boolean large, boolean milk, boolean syrup) {
    double[] prices = {2.5, 2.0, 3.0};   // Coffee, Tea, Chocolate

    double cost = prices[drinkIndex] * quantity;
    if (milk)  cost += 0.50 * quantity;
    if (syrup) cost += 0.70 * quantity;
    if (large) cost += 1.00 * quantity; //Large option adds 1€ for every drink ordered

    return cost;
}

