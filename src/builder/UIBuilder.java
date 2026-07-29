package src.builder;
import javax.swing.*;

/**
 * 
 * Order Management System
 *
 * Course Project:
 * Software Architecture and Design Patterns
 * 
 * Defines the Builder interface used to construct
 * the dynamic user interface for each order type.
 *
 * Concrete builders implement this interface to
 * create their corresponding input panels.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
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
