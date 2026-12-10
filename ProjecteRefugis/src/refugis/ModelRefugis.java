package refugis;

import java.io.IOException;
import java.util.List;

public interface ModelRefugis {

    void altaRefugiClimatic(RefugiClimatic refugi);

    RefugiClimatic cercarRefugiClimatic(String identificador);

    List<RefugiClimatic> cercarMesPropers(
        double latUsuari,
        double lonUsuari,
        String codiMunicipi,
        int quantitat
    );

    void guardar() throws IOException;
}