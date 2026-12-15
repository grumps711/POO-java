package refugis;
import java.util.Map;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import refugis.objectes.RefugiClimatic;
import refugis.objectes.RefugiClimaticDistancia;
import refugis.objectes.Reserva;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import com.google.gson.Gson;

public class GestorRefugis implements ModelRefugis{
    
    private Map<String, RefugiClimatic> refugis;
    private Map<LocalDate, Map<String, Map<String, Reserva>>> reserves;

    public GestorRefugis() {
        refugis = new HashMap<>();
        reserves = new HashMap<>();
    }




//*************Llegir el JSON (amb Gson) ***************/
    public void llegir() throws IOException {

        String url = "https://analisi.transparenciacatalunya.cat/resource/9gu7-iwci.json?$limit=5000";

        //instrucció per obrir el JSON per poder llegirlo
        InputStreamReader lector = new InputStreamReader(URI.create(url).toURL().openStream());

        //creem el Gson, objecte que convertirà el JSON en objectes Java
        Gson gson = new Gson();

        RefugiClimatic[] dades = gson.fromJson(lector, RefugiClimatic[].class);

        lector.close();

        for (int i = 0; i < dades.length; i++) {
            altaRefugiClimatic(dades[i]);
        }
    }

//***************Donar d'alta Refugi *************/
    @Override
    public void altaRefugiClimatic(RefugiClimatic refugi) {
       
        String id = refugi.getIndicador_refugi(); //indicador_refugi es el id
    
        if (!refugis.containsKey(id)){
            refugis.put(id, refugi); //si no existeix el refugi amb aquest id el posa dins
        }
    }
    
//***************Donar d'alta Reserva *************/
    @Override
    public void ferReserva(Reserva reserva) {

        //obtenim la primera clau de data 

        LocalDate data = reserva.getData();

        if (!reserves.containsKey(data)) {
            reserves.put(data, new HashMap<>()); //si no existeix, afegeix la data i li associa un Map de refugis buit.
        }


        //si existeix la data guardem la clau del map

        Map<String, Map<String, Reserva>> refugisDelDia = reserves.get(data);

        //obtenim el refugi demanat

        String idRefugi = reserva.getRefugi().getIndicador_refugi();

        if (!refugisDelDia.containsKey(idRefugi)) {
            refugisDelDia.put(idRefugi, new HashMap<>()); //si no existeix el refugi dins dels refugis del dia, afegeix el refugi i un map buit pels DNIs
        }

        //si existeix el refugi guardem la clau del map
        Map<String, Reserva> reservesDelRefugi = refugisDelDia.get(idRefugi);
        

        String dni = reserva.getDNI(); //obtenim dni de la persona

        if (reservesDelRefugi.containsKey(dni)) {  //si el dni ja existeix no fa la reserva
            System.out.println("Aquest DNI ja te una reserva.");
            return;
        }

        // comprobació que no passi del limit de 100 persones
        if (reservesDelRefugi.size() >= 100) {
            System.out.println("El refugi esta ple.");
            return;
        }

        reservesDelRefugi.put(dni, reserva); //aqui fa la reserva definitiva

    }



//**********************Calcul de distancies ***************************/
    @Override
    public ArrayList<RefugiClimaticDistancia> buscarMesPropers(double latUsuari, double lonUsuari, int quantitat) {

        ArrayList<RefugiClimaticDistancia> candidats = new ArrayList<>(); //llista on guardarem un array de refugi+distancia


        //si la quantitat no es bona s'acaba el mètode
        if (quantitat <= 0) {
            return candidats;
        }


        for (RefugiClimatic refugi : refugis.values()) {  //for-each: recorre tots els RefugiClimatic guardats dins el Map "refugis" 

            double distancia = calcularDistancia(latUsuari, lonUsuari, refugi);
            
            RefugiClimaticDistancia candidat = new RefugiClimaticDistancia(refugi, distancia);
           
            candidats.add(candidat);
        }    

        candidats.sort(null); //fa un sort amb el metode necessari CompareTo de ReufigClimaticDistancia

        //aqui deixo nomes la quantitat de propers que ha posat l'usuari, bucle traient l'ultim.
        while (candidats.size() > quantitat) { 
            candidats.remove(candidats.size() - 1);
        }

        return candidats;
    }

    public double calcularDistancia(double latUsuari, double lonUsuari, RefugiClimatic refugi) {

        double x = latUsuari - refugi.getLatitud();
        double y = lonUsuari - refugi.getLongitud();

        return Math.sqrt(x * x + y * y);
    }


    @Override
    public RefugiClimatic bucarRefugiClimatic(String identificador) {
        return refugis.get(identificador);
    }


    public int getNombreRefugis(){
        return refugis.size();
    }

    

}
