package src.builder;

/**
 * Director of the Builder pattern.
 *
 * Coordinates the construction of
 * the user interface using a UIBuilder.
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
