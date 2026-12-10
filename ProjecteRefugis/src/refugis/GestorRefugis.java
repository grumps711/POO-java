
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
        List<RefugiClimatic> llista = new ArrayList<>(refugis.values());

        // Recorrem tots els refugis
        for (int i = 0; i < llista.size(); i++) {

            RefugiClimatic refugi = llista.get(i);

            // Filtrem pel municipi, si s'ha indicat
            if (!codiMunicipi.isEmpty()) {
                if (!codiMunicipi.equals(refugi.getCodiMunicipi())) {
                    continue;
                }
            }

            try {
                double lat = convertirCoordenada(refugi.getLatitud(), true);
                double lon = convertirCoordenada(refugi.getLongitud(), false);

                // Comprovem que les coordenades siguin valides
                if (lat >= 40 && lat <= 43 && lon >= 0 && lon <= 4) {
                    resultats.add(refugi);
                }

            } catch (NumberFormatException | NullPointerException e) {
                // Ignorem els refugis sense coordenades valides
            }
        }

        // Ordenem els refugis per distancia
        resultats.sort((a, b) -> Double.compare(
            calcularDistanciaKm(latUsuari, lonUsuari, a),
            calcularDistanciaKm(latUsuari, lonUsuari, b)
        ));

        // Retornem nomes la quantitat demanada
        int limit = Math.min(quantitat, resultats.size());

        return new ArrayList<>(resultats.subList(0, limit));
    }


    // Convertim les coordenades del JSON a numeros
    private double convertirCoordenada(String text, boolean esLatitud) {

        double valor = Double.parseDouble(text);

        if (!text.contains(".")) {

            if (esLatitud) {
                while (valor > 90) {
                    valor = valor / 10;
                }
            } else {
                while (valor > 4) {
                    valor = valor / 10;
                }
            }
        }

        return valor;
    }


    // Calculem la distancia en quilometres
    private double calcularDistanciaKm(
            double latUsuari, double lonUsuari, RefugiClimatic refugi) {

        double lat = convertirCoordenada(refugi.getLatitud(), true);
        double lon = convertirCoordenada(refugi.getLongitud(), false);

        double diferenciaLat = Math.toRadians(lat - latUsuari);
        double diferenciaLon = Math.toRadians(lon - lonUsuari);

        double a = Math.pow(Math.sin(diferenciaLat / 2), 2)
                + Math.cos(Math.toRadians(latUsuari))
                * Math.cos(Math.toRadians(lat))
                * Math.pow(Math.sin(diferenciaLon / 2), 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return 6371 * c;
    }



    @Override
    public String toString() {
        return refugis.values().toString();
    }


    // Guardem els refugis al fitxer serialitzat
    @Override
    public void guardar() throws IOException {

        Path fitxer = Path.of(FITXER_SER);

        try (ObjectOutputStream sortida = new ObjectOutputStream(
                Files.newOutputStream(fitxer))) {

            sortida.writeObject(this);
        }
    }
}
