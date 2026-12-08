package co.pizzeria.app;
import co.pizzeria.ui.ProductoFrame;
import javax.swing.SwingUtilities;
public class Main {
    private Main() {}
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProductoFrame().setVisible(true));
    }
}
