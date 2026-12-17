package refugis;

import java.util.ArrayList;
import refugis.objectes.RefugiClimatic;
import refugis.objectes.RefugiClimaticDistancia;
import refugis.objectes.Reserva;

public interface ModelRefugis {

    boolean altaRefugiClimatic(RefugiClimatic refugi);
    void ferReserva(Reserva reserva);
    ArrayList<RefugiClimaticDistancia> buscarMesPropers(double latUsuari, double lonUsuari, int quantitat);
    RefugiClimatic bucarRefugiClimatic(String identificador);
    Reserva buscarNovaEntrada(String dniEntrada, String idRefugiEntrada);
    

}