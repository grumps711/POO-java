
package refugis;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;

public class GestorRefugis implements Serializable, ModelRefugis {

    private static final long serialVersionUID = 1L;
    private static final String URL_REFUGIS ="https://analisi.transparenciacatalunya.cat/resource/9gu7-iwci.json?$limit=5000";
    private static final String FITXER_SER = "refugis.ser";

    private Map<String, RefugiClimatic> refugis;
    private Map<LocalDate, Map<String, Map<String, Reserva>>> reserves;

    public GestorRefugis() {
        refugis = new LinkedHashMap<>();
    }

    public void llegir() throws IOException {

        URL font = URI.create(URL_REFUGIS).toURL();

        try (BufferedReader in = new BufferedReader(new InputStreamReader(font.openStream(), StandardCharsets.UTF_8))) {
            
            Gson gson = new Gson();
            RefugiClimatic[] dades = gson.fromJson(in, RefugiClimatic[].class);
            refugis.clear();

            if (dades != null) {
                for (int i = 0; i < dades.length; i++) {

                    RefugiClimatic refugi = dades[i];

                    if (refugi != null && refugi.getIdentificador() != null) {
                        refugis.put(refugi.getIdentificador(), refugi);
                    }
                }
            }
        }
    }

    public static GestorRefugis carregar()
            throws IOException, ClassNotFoundException {

        Path fitxer = Path.of(FITXER_SER);

        if (Files.exists(fitxer)) {

            try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(fitxer))) {

                System.out.println("Llegint refugis.ser...");

                return (GestorRefugis) entrada.readObject();
            }
        }

        GestorRefugis gestor = new GestorRefugis();

        gestor.llegir();
        gestor.guardar();

        System.out.println("JSON llegit i guardat.");

        return gestor;
    }

    @Override
    public void guardar() throws IOException {

        Path fitxer = Path.of(FITXER_SER);

        try (ObjectOutputStream sortida = new ObjectOutputStream(Files.newOutputStream(fitxer))) {

            sortida.writeObject(this);
        }
    }

    @Override
    public void altaRefugiClimatic(RefugiClimatic refugi) {

        if (refugi != null && refugi.getIdentificador() != null) {

            String id = refugi.getIdentificador();

            if (!refugis.containsKey(id)) {
                refugis.put(id, refugi);
            }
        }
    }

    @Override
    public RefugiClimatic cercarRefugiClimatic(String identificador) {

        return refugis.get(identificador);
    }

    @Override
    public RefugiClimatic[] cercarMesPropers(double latUsuari, double lonUsuari,String codiMunicipi, int quantitat) {

        //RefugiClimatic[] dades =  refugis.values().toArray(new RefugiClimatic[0]);
         ArrayList<RefugiClimatic>  dades;// = new ArrayList<RefugiClimatic>();
         dades= (ArrayList<RefugiClimatic>) refugis.values();

        ArrayList<RefugiClimaticDistancia> candidats = new ArrayList<RefugiClimaticDistancia>();

        int total = 0;

        for (RefugiClimatic refugi : dades){


            if (codiMunicipi.isEmpty() || (codiMunicipi.equals(refugi.getCodiMunicipi()) ){
                  //calcul distancia i afegir a candidats
                  
                }
            }
        }
//ordenar candidats
//agafo els primers fins quantitat i els poso a resultATS


        /*for (int i = 0; i < dades.length; i++) {

            RefugiClimatic refugi = dades[i];

            if (!codiMunicipi.isEmpty()) {
                if (!codiMunicipi.equals(refugi.getCodiMunicipi())) {
                    continue;
                }
            }

            try {
                double lat = convertirCoordenada(refugi.getLatitud(), true);
                double lon = convertirCoordenada(refugi.getLongitud(), false);

                candidats[total] = refugi;
                total++;

            } catch (NumberFormatException | NullPointerException e) {
            }
        }*/

        /*int limit = Math.max(0, Math.min(quantitat, total));

        for (int i = 0; i < limit; i++) {

            int posMin = i;

            for (int j = i + 1; j < total; j++) {

                double distancia1 = calcularDistanciaKm(latUsuari, lonUsuari, candidats[j]);
                double distancia2 = calcularDistanciaKm(latUsuari, lonUsuari, candidats[posMin]);

                if (distancia1 < distancia2) {
                    posMin = j;
                }
            }

            RefugiClimatic auxiliar = candidats[i];
            candidats[i] = candidats[posMin];
            candidats[posMin] = auxiliar;
        }

        RefugiClimatic[] resultats = new RefugiClimatic[limit];

        for (int i = 0; i < limit; i++) {
            resultats[i] = candidats[i];
        }*/
        return resultats;
    }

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

    private double calcularDistanciaKm(double latUsuari, double lonUsuari,RefugiClimatic refugi) {

        double lat = convertirCoordenada(refugi.getLatitud(), true);
        double lon = convertirCoordenada(refugi.getLongitud(), false);
        double diferenciaLat = Math.toRadians(lat - latUsuari);
        double diferenciaLon = Math.toRadians(lon - lonUsuari);

        double a = Math.pow(Math.sin(diferenciaLat / 2), 2) + Math.cos(Math.toRadians(latUsuari)) * Math.cos(Math.toRadians(lat)) * Math.pow(Math.sin(diferenciaLon / 2), 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(Math.max(0, 1 - a)));

        return 6371 * c;
    }

    @Override
    public String toString() {
        return refugis.values().toString();
    }

}
