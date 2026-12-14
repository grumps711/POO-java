
package refugis;

import java.awt.event.ActionListener;

public interface VistaRefugis {

    void setVisible(boolean visible);
    String getNom();
    String getMunicipi();
    String getTipologia();
    String getAdreca();
    String getAiguaPotable();
    void resetearFormulario();
    void addOyenteAlta(ActionListener listener);
    void addOyenteResetear(ActionListener listener);
    String getLatitudCerca();
    String getLongitudCerca();
    String getCodiMunicipiCerca();
    String getQuantitatCerca();
    void addOyenteCerca(ActionListener listener);
    String getCodiMunicipiAlta();
    String getLatitudAlta();
    String getLongitudAlta();
    String getPreuPerDia();
    String getFontDades();
    String getDataInici();
    String getDataFi();
    boolean esServeiPrivat();
}
