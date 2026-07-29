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
 * to create and edit California orders.
 *
 * This class is a concrete implementation
 * of the Builder pattern.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */

public class CalOrderBuilder extends UIBuilder{

    private JLabel lblOrderAmount = new JLabel("Order Amount:");
    private JTextField txtOrderAmount = new JTextField(10);
    private JLabel lblAdditionalTax = new JLabel("Additional Tax(CA Orders Only):");
    private JTextField txtAdditionalTax = new JTextField(10);

    /**
     * Builds the panel containing the controls
     * required to enter California order data.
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

        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridx = 0;
        gbc.gridy = 2;
        gridbag.setConstraints(lblAdditionalTax, gbc);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 1;
        gbc.gridy = 2;
        gridbag.setConstraints(txtAdditionalTax, gbc);

        txtOrderAmount.setText("0.0");
        txtAdditionalTax.setText("0.0");

        orderPanel.add(lblOrderAmount);
        orderPanel.add(txtOrderAmount);
        orderPanel.add(lblAdditionalTax);
        orderPanel.add(txtAdditionalTax);
    }

    /**
     * Returns the order amount entered
     * by the user.
     */
    @Override
    public String getOrderAmount() {
        return txtOrderAmount.getText();
    }

    /**
     * Returns the additional California tax
     * entered by the user.
     */
    @Override
    public String getTax(){
        return txtAdditionalTax.getText();
    }

    public void setOrderAmount(String orderAmount) {
        txtOrderAmount.setText(orderAmount);
    }

    public void setTax(String tax) {
        txtAdditionalTax.setText(tax);
    }
}
