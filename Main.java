import javax.swing.SwingUtilities;
import view.CadastroClienteView;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CadastroClienteView view = new CadastroClienteView();
            view.setVisible(true);
        });
    }
}