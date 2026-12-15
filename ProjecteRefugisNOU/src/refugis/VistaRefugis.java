package refugis;
import java.awt.event.ActionListener;

public interface VistaRefugis {
    
    void setVisible(boolean visible);
    String getNom();
    void addOyenteAlta(ActionListener listener);
}
