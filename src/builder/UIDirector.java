package src.builder;

/**
 * 
 * Order Management System
 *
 * Course Project:
 * Software Architecture and Design Patterns
 * 
 * Directs the construction process of the user interface
 * by invoking the appropriate Builder methods.
 *
 * This class represents the Director component
 * of the Builder pattern.
 *
 * @author Yeison Alexander Farfan Peralta
 * @author Sebastian Felipe Rojas French
 */

public class UIDirector {
    private UIBuilder builder;

    /**
     * Receives the Builder responsible
     * for creating the user interface.
     */
    public UIDirector(UIBuilder bldr) {
        builder = bldr;
    }

    /**
     * Coordinates the construction of the user interface.
     */
    public void build() {
        builder.createUIOrderPanel();
    }
}
