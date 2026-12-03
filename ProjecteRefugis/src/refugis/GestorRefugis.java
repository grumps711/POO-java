package refugis;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class GestorRefugis implements Serializable, Model{
    
    private static final long serialVersionUID = 1L;
    private static final String FITXER_SER = "refugis.ser";



    private Map<String, RefugiClimatic> refugis;


    public GestorRefugis(Map<String, String> llista) {
        this.refugis = new HashMap<>();
    }


    public RefugiClimatic cercarRefugiClimatic(String identificador) {
        return refugis.get(identificador);
    }



}
