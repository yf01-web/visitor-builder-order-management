package src.builder;
import javax.swing.*;
import java.awt.*;


/**
 * 
 * Order Management System
 *
 * Course Project:
 * Software Architecture and Design Patterns
 * 
 * Builds the graphical user interface required
 * to create and edit non-California orders.
 *
 * This class is a concrete implementation
 * of the Builder pattern.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */

public class NonCalOrderBuilder extends UIBuilder {

    private JTextField txtOrderAmount = new JTextField(10);
    private JLabel lblOrderAmount = new JLabel("Order Amount:");

    /**
     * Builds the panel used to enter
     * non-California order information.
     */
    @Override
    public void createUIOrderPanel() {
        orderPanel = new JPanel();

        GridBagLayout gridbag = new GridBagLayout();
        orderPanel.setLayout(gridbag);
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gridbag.setConstraints(lblOrderAmount, gbc);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 1;
        gbc.gridy = 0;
        gridbag.setConstraints(txtOrderAmount, gbc);

        txtOrderAmount.setText("0.0");

        orderPanel.add(lblOrderAmount);
        orderPanel.add(txtOrderAmount);
    }

    /**
     * Returns the order amount entered
     * by the user.
     */
    @Override
    public String getOrderAmount() {
        return txtOrderAmount.getText();
    }

    public void setOrderAmount(String orderAmount) {
        txtOrderAmount.setText(orderAmount);
    }
}
