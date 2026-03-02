import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.*;
import javax.swing.border.TitledBorder;


public class PizzaGUIFrame extends JFrame {
    private JRadioButton thinBtn, regBtn, deepBtn;
    private JComboBox<String> sizeBox;
    private JCheckBox[] toppings;
    private JTextArea receiptArea;
    private final String[] SIZES = {"Small", "Medium", "Large", "Super"};
    private final Double[] PRICES = {8.00, 12.00, 16.00, 20.00};
    private final String[] TOPPING_NAMES = {"Pineapple", "Peppers", "Ghost Peppers", "Ham", "Apples", "Leafs"};

    public PizzaGUIFrame() {
        setTitle("Monster Pizza Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(400, 400);

        JPanel crustPanel = new JPanel(); 
        crustPanel.setBorder(new TitledBorder("Crust Type"));
        thinBtn = new JRadioButton("Thin");
        regBtn = new JRadioButton("Regular", true);
        deepBtn = new JRadioButton("Deep-dish");

        ButtonGroup crustGroup = new ButtonGroup();
        crustGroup.add(thinBtn); crustGroup.add(regBtn); crustGroup.add(deepBtn);
        crustPanel.add(thinBtn); crustPanel.add(regBtn); crustPanel.add(deepBtn);

        JPanel sizePanel = new JPanel();
        sizePanel.setBorder(new TitledBorder("Pizza Size"));
        sizeBox = new JComboBox<>(SIZES);
        sizePanel.add(sizeBox);

        JPanel toppingPanel = new JPanel(new GridLayout(3, 2));
        toppingPanel.setBorder(new TitledBorder("Toppings"));
        toppings = new JCheckBox[TOPPING_NAMES.length];
        for (int i = 0; i < TOPPING_NAMES.length; i++) {
            toppings[i] = new JCheckBox(TOPPING_NAMES[i]);
            toppingPanel.add(toppings[i]);
        }


        JPanel receiptPanel = new JPanel(new BorderLayout());
        receiptPanel.setBorder(new TitledBorder("Order Rececipt"));
        receiptArea = new JTextArea(10, 30);
        receiptArea.setEditable(false);
        receiptPanel.add(new JScrollPane(receiptArea));

        JPanel btnPanel = new JPanel();
        JButton orderBtn = new JButton("Order");
        JButton clearBtn = new JButton("Clear");
        JButton quitBtn = new JButton("Quit");
        btnPanel.add(orderBtn); btnPanel.add(clearBtn); btnPanel.add(quitBtn);


        JPanel topPanel = new JPanel(new GridLayout(1, 2));
        topPanel.add(crustPanel);
        topPanel.add(sizePanel);
        

        add(topPanel, BorderLayout.NORTH);
        add(toppingPanel, BorderLayout.WEST);
        add(receiptPanel, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        orderBtn.addActionListener(e -> generateReceipt());
        clearBtn.addActionListener(e -> clearForm());
        quitBtn.addActionListener(e -> quit());

        pack();
        setLocationRelativeTo(null);
    }


    private void generateReceipt() {
        StringBuilder sb = new StringBuilder();
        sb.append("=================================\n");
        Boolean isCrust = thinBtn.isSelected() || regBtn.isSelected() || deepBtn.isSelected();

        if (!isCrust) {
            receiptArea.setText("Please select a crust");
        }


        int sizeI = sizeBox.getSelectedIndex();
        double sizeCost = PRICES[sizeI];

        double toppingCost = 0;
        for (JCheckBox cb : toppings) {
            if (cb.isSelected()) {
                toppingCost += 1.00;
            }
        }

        if (toppingCost == 0) {
            receiptArea.setText("Please select at least 1 topping");
            return;
        }

        double subTotal = toppingCost + sizeCost;
        double tax = subTotal * 0.04;
        double total = subTotal + tax;


        sb.append("Type of Crust & Size").append("     ").append(String.format("$%.2f", sizeCost)).append("\n");
        sb.append("Ingredients").append("                   ").append(String.format("$%.2f", toppingCost)).append("\n");
        sb.append("\n");
        sb.append("Sub-Total:").append("                    ").append(String.format("$%.2f", subTotal)).append("\n");
        sb.append("Tax:").append("                            ").append(String.format("$%.2f", tax)).append("\n");

        sb.append("---------------------------------------------------------------------\n");

        sb.append("Total:").append("                          ").append(String.format("$%.2f", total)).append("\n");
        sb.append("=================================\n");
        receiptArea.setText(sb.toString());

    }

    private void clearForm() {
        receiptArea.setText("");
        sizeBox.setSelectedIndex(0);
        regBtn.setSelected(true);
        for (JCheckBox cb : toppings) cb.setSelected(false);
    }

    private void quit() {
        int response = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to leave the Monster Pizza shop?", 
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (response == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}

