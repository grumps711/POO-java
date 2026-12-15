
package refugis;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import refugis.objectes.RefugiClimatic;
import refugis.objectes.RefugiClimaticDistancia;
import refugis.objectes.Reserva;
import refugis.objectes.ServeiPublic;
import refugis.objectes.ServeiPrivat;

public class ProvaGestor {

    public static void main(String[] args) throws IOException {

        GestorRefugis gestor = new GestorRefugis();

        gestor.llegir();

        System.out.println("Refugis carregats: " + gestor.getNombreRefugis());

        System.out.println("JSON llegit correctament!");

        // Creem dos refugis de prova
        RefugiClimatic biblioteca = new ServeiPublic(
            "Biblioteca", "REF001", "Terrassa", "082798",
            41.56, 2.01, "Si", "Carrer Major", "Interior", "Ajuntament"
        );

        RefugiClimatic piscina = new ServeiPrivat(
            "Piscina", "REF002", "Terrassa", "082798",
            41.57, 2.02, "Si", "Avinguda 1", "Exterior", 8.0
        );

        // Afegim els refugis al Map
        gestor.altaRefugiClimatic(biblioteca);
        gestor.altaRefugiClimatic(piscina);

        // Busquem els dos refugis mes propers
        ArrayList<RefugiClimaticDistancia> resultats =
            gestor.buscarMesPropers(41.56, 2.01, 2);

        System.out.println("Mes proper: " + resultats.get(0).getRefugi().getNom());

        // Fem una reserva
        Reserva reserva = new Reserva(
            "12345678A",
            LocalDate.of(2026, 12, 20),
            piscina,
            piscina.getPreuPerDia()
        );

        gestor.ferReserva(reserva);

        // Provem de repetir la mateixa reserva
        gestor.ferReserva(reserva);


        System.out.println("Preu biblioteca: " + biblioteca.getPreuPerDia());
        System.out.println("Preu piscina: " + piscina.getPreuPerDia());
    }
}
