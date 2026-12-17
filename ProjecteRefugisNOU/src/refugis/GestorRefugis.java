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
import java.util.Date;

public class GestorRefugis implements ModelRefugis{
    
    private Map<String, RefugiClimatic> refugisMap;
    private Map<LocalDate, Map<String, Map<String, Reserva>>> reservesMap;



    public GestorRefugis() {
        refugisMap = new HashMap<>();
        reservesMap = new HashMap<>();
    }




//*************Llegir el JSON (amb Gson) ***************/
    public void llegir() throws IOException {

        String url = "https://analisi.transparenciacatalunya.cat/resource/9gu7-iwci.json?$limit=5000";

        //instrucció per obrir el JSON per poder llegirlo
        InputStreamReader lector = new InputStreamReader(URI.create(url).toURL().openStream());

        //creem el Gson, objecte que convertirà el JSON en objectes Java - lector diu on esta el JSON - convertir a array objectes
        Gson gson = new Gson();
        RefugiClimatic[] dades = gson.fromJson(lector, RefugiClimatic[].class);

        lector.close();

        for (int i = 0; i < dades.length; i++) {
            altaRefugiClimatic(dades[i]);
        }
    }

//******ALTA*********Donar d'alta Refugi (part de la vista)*************/
    @Override
    public boolean altaRefugiClimatic(RefugiClimatic refugi) {
       
        String id = refugi.getIndicador_refugi(); //indicador_refugi es el id
    
        if (!refugisMap.containsKey(id)){
            refugisMap.put(id, refugi); //si no existeix el refugi amb aquest id el posa dins

            return true;
        }

        return false;
    }
    
//****RESERVA***********Donar d'alta Reserva *************/
    @Override
    public void ferReserva(Reserva reserva) {

        //obtenim la data de la reserva per mirar dins del primer map (clau 1)

        LocalDate data = reserva.getData();

        //si no existeix la data, afegeix la data i li associa un Map de refugis buit.
        if (!reservesMap.containsKey(data)) {reservesMap.put(data, new HashMap<>());}

        //i si existeix la data guardem la clau del map
        Map<String, Map<String, Reserva>> refugisDelDiaMap = reservesMap.get(data);



        //obtenim el id del refugi demanat per mirar dins del segon map (clau 2)

        String idRefugi = reserva.getRefugi().getIndicador_refugi();

        //si no existeix el refugi dins dels refugis del dia, afegeix el refugi i un map buit pels DNIs
        if (!refugisDelDiaMap.containsKey(idRefugi)) {refugisDelDiaMap.put(idRefugi, new HashMap<>()); }

        //i si existeix el refugi guardem la clau del map
        Map<String, Reserva> reservesDelRefugiMap = refugisDelDiaMap.get(idRefugi);
        


        //obtenim dni de la persona (clau 3)

        String dni = reserva.getDNI(); 

        //si el dni ja existeix no fa la reserva
        if (reservesDelRefugiMap.containsKey(dni)) {System.out.println("Aquest DNI ja te una reserva.");return;}

        // comprobació que no passi del limit de 100 persones
        if (reservesDelRefugiMap.size() >= 100) {System.out.println("El refugi esta ple.");return;}

        //si el dni no existeix el fica dins del tercer map
        reservesDelRefugiMap.put(dni, reserva); //aqui fa la reserva definitiva

        System.out.println("Reserva feta correctament");
        System.out.println("");
        mostrarReserves();

    }


    private void mostrarReserves(){

        System.out.println("Reserves acumulades");
        
        //** recorre de la seguent manera: recorre cada una d'aquesta cosa que esta dins de : aquest conjunt de V valors (no claus) */
        for (Map<String, Map<String, Reserva>> refugisDelDiaMap : reservesMap.values()) {
            for (Map<String,Reserva> reservesDelRefugiMap : refugisDelDiaMap.values()) {
                for (Reserva r : reservesDelRefugiMap.values()) {
                    System.out.println(r.getDNI() + " - " + r.getData() + " - " + r.getRefugi() + " - " + r.getPreu());
                }
            }
        }
    }



//*****CERCA*****************Calcul de distancies ***************************/
    @Override
    public ArrayList<RefugiClimaticDistancia> buscarMesPropers(double latUsuari, double lonUsuari, int quantitat) {

        //* fem servir arraylist per poder fer el .sort */
        ArrayList<RefugiClimaticDistancia> candidats = new ArrayList<>(); //llista on guardarem un array de refugi+distancia 


        for (RefugiClimatic refugi : refugisMap.values()) {  //for-each: recorre tots els RefugiClimatic guardats dins el Map "refugisMap" (V) 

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
        return refugisMap.get(identificador);
    }


    public int getNombreRefugis(){
        return refugisMap.size();
    }



    @Override
    public Reserva buscarNovaEntrada(String dniEntrada, String idRefugiEntrada){


        Reserva reservaTrobada;
        LocalDate primeraClau = LocalDate.now();

        if (reservesMap.containsKey(primeraClau)){
            if (reservesMap.get(primeraClau).containsKey(idRefugiEntrada)){
                return reservesMap.get(primeraClau).get(idRefugiEntrada).get(dniEntrada);

            }
        }
        return null;

        //*lo del system out println s'haura de fer al controlador

  
        //* es mostrarà un icono verd, un icono groc o un icono vermell segons si es fa la reserva o no */
        

                    

                
            
        
    }
}
