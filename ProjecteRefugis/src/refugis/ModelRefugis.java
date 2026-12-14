package refugis;

import java.io.IOException;

public interface ModelRefugis {

    void altaRefugiClimatic(RefugiClimatic refugi);
    RefugiClimatic cercarRefugiClimatic(String identificador);
    RefugiClimatic[] cercarMesPropers(double latUsuari,double lonUsuari,String codiMunicipi,int quantitat);
    void guardar() throws IOException;
}