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
 * to create and edit overseas orders.
 *
 * This class is a concrete implementation
 * of the Builder pattern.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */

public class OverseasOrderBuilder extends UIBuilder {

    private JLabel lblOrderAmount = new JLabel("Order Amount:");
    private JTextField txtOrderAmount = new JTextField(10);
    private JLabel lblAdditionalSH = new JLabel("Additional S & H(Overseas Orders Only):");
    private JTextField txtAdditionalSH = new JTextField(10);

    /**
     * Builds the panel used to enter
     * overseas order information.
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
        gridbag.setConstraints(lblAdditionalSH, gbc);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 1;
        gbc.gridy = 2;
        gridbag.setConstraints(txtAdditionalSH, gbc);

        txtOrderAmount.setText("0.0");
        txtAdditionalSH.setText("0.0");

        orderPanel.add(lblOrderAmount);
        orderPanel.add(txtOrderAmount);
        orderPanel.add(lblAdditionalSH);
        orderPanel.add(txtAdditionalSH);
    }

    @Override
    public String getOrderAmount() {
        return txtOrderAmount.getText();
    }

    /**
     * Returns the additional shipping and
     * handling cost entered by the user.
     */
    @Override
    public String getSH(){
        return txtAdditionalSH.getText();
    }

    public void setOrderAmount(String orderAmount) {
        txtOrderAmount.setText(orderAmount);
    }

    public void setSH(String additionalSH) {
        txtAdditionalSH.setText(additionalSH);
    }
}
