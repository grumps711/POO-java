
package refugis;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

// Gestor dels refugis climatics
public class GestorRefugis implements Serializable, ModelRefugis {

    private static final long serialVersionUID = 1L;

    private static final String URL_REFUGIS =
        "https://analisi.transparenciacatalunya.cat/resource/9gu7-iwci.json?$limit=5000";

    private static final String FITXER_SER = "refugis.ser";

    // Guardem els refugis segons el seu identificador
    private Map<String, RefugiClimatic> refugis;


    // Constructor
    public GestorRefugis() {
        refugis = new LinkedHashMap<>();
    }


    // Llegim els refugis del JSON
    public void llegir() throws IOException {

        URL font = URI.create(URL_REFUGIS).toURL();

        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(font.openStream(), StandardCharsets.UTF_8))) {

            Type tipus = new TypeToken<List<RefugiClimatic>>() {}.getType();

            Gson gson = new Gson();

            List<RefugiClimatic> llistaJSON = gson.fromJson(in, tipus);

            // Passem els refugis de la llista al Map
            refugis.clear();

            for (int i = 0; i < llistaJSON.size(); i++) {

                RefugiClimatic refugi = llistaJSON.get(i);

                if (refugi.getIdentificador() != null) {
                    refugis.put(refugi.getIdentificador(), refugi);
                }
            }
        }
    }


    // Carreguem els refugis del fitxer o del JSON
    public static GestorRefugis carregar()
            throws IOException, ClassNotFoundException {

        Path fitxer = Path.of(FITXER_SER);

        // Si existeix el fitxer, el llegim
        if (Files.exists(fitxer)) {

            try (ObjectInputStream entrada = new ObjectInputStream(
                    Files.newInputStream(fitxer))) {

                System.out.println("Llegint refugis.ser...");

                return (GestorRefugis) entrada.readObject();
            }
        }

        // Si no existeix, llegim el JSON
        GestorRefugis gestor = new GestorRefugis();

        gestor.llegir();

        // Guardem els refugis al fitxer
        try (ObjectOutputStream sortida = new ObjectOutputStream(
                Files.newOutputStream(fitxer))) {

            sortida.writeObject(gestor);
        }

        System.out.println("JSON llegit i objecte serialitzat.");

        return gestor;
    }


    // Afegim un refugi nou
    @Override
    public void altaRefugiClimatic(RefugiClimatic refugi) {

        if (refugi != null && refugi.getIdentificador() != null) {

            String id = refugi.getIdentificador();

            if (!refugis.containsKey(id)) {
                refugis.put(id, refugi);
            }
        }
    }


    // Cerquem un refugi pel seu identificador
    @Override
    public RefugiClimatic cercarRefugiClimatic(String identificador) {

        return refugis.get(identificador);
    }


    // Mostrem els primers refugis
    public void mostrarPrimers(int quantitat) {

        List<RefugiClimatic> llista = new ArrayList<>(refugis.values());

        System.out.println("Total refugis: " + refugis.size());

        for (int i = 0; i < quantitat && i < llista.size(); i++) {

            System.out.println(llista.get(i));
        }
    }


    // Pendent: cercar els refugis mes propers
    public List<RefugiClimatic> cercarMesPropers(
            double latUsuari, double lonUsuari,
            String codiMunicipi, int quantitat) {

        List<RefugiClimatic> resultats = new ArrayList<>();

        return resultats;
    }


    @Override
    public String toString() {
        return refugis.values().toString();
    }
}
