package src.builder;
import javax.swing.*;

/**
 * Abstract Builder responsible for defining
 * the structure used to create the user interface
 * for different order types.
 */

public abstract class UIBuilder {
    protected JPanel orderPanel;

    /**
     * Creates the panel containing the controls
     * required for a specific order type.
     */
    public abstract void createUIOrderPanel();

    
    //Returns the panel created by the Builder.
 
    public JPanel getOrderPanel() {
        return orderPanel;
    }

    //Concrete Builders override some of these methods

    public String getOrderAmount() {
        return "0.0";
    };

    public String getTax() {
        return "0.0";
    }

    public String getSH() {
        return "0.0";
    }
}
