package refugis;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import refugis.objectes.RefugiClimatic;
import refugis.objectes.RefugiClimaticDistancia;

public interface VistaRefugis {
    
    void setVisible(boolean visible);
    String getNom();
    String getMunicipi();
    String getCodiMunicipi();
    double getLatitud();
    double getLongitud();
    String getAigua();
    String getAdreca();
    String getTipologia();
    double getLatitudCerca();
    double getLongitudCerca();
    String getDNI();
    String getDniEntrada();
    String getIdRefugiEntrada();
    int getQuantitatCerca();
    boolean esServeiPrivat();
    double getPreuPerDia();
    void netejarFormulari();
    LocalDate getDataReserva();
    RefugiClimatic getRefugiSeleccionat();
    void addOyenteNetejar(ActionListener listener);
    void addOyenteAlta(ActionListener listener);
    void addOyenteCerca(ActionListener listener);
    void addOyenteReservar(ActionListener listener);
    void addOyenteEntrada(ActionListener listener);
    void mostrarResultats(ArrayList<RefugiClimaticDistancia> resultats);
    void mostrarEntradaCorrecta();
    void mostrarEntradaRepetida();
    void mostrarEntradaDenegada(String string);

}
