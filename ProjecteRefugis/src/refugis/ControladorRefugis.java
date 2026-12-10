
package refugis;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

public class ControladorRefugis {

    private VistaRefugis vista;
    private GestorRefugis modelo;

    public ControladorRefugis(VistaRefugis vista, GestorRefugis modelo) {

        this.vista = vista;
        this.modelo = modelo;

        this.vista.addOyenteAlta(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                altaRefugi();
            }
        });

        this.vista.addOyenteResetear(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vista.resetearFormulario();
            }
        });

        // Escoltem el boto de cerca
        this.vista.addOyenteCerca(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cercarRefugis();
            }
});
    }

    private void altaRefugi() {

        String nom = vista.getNom().trim();
        String municipi = vista.getMunicipi().trim();
        String tipologia = vista.getTipologia().trim();
        String adreca = vista.getAdreca().trim();
        String aigua = vista.getAiguaPotable().trim();

        if (nom.isEmpty() || municipi.isEmpty()) {
            System.out.println("Cal indicar el nom i el municipi.");
            return;
        }

        // -------------Generem un identificador unic per al nou refugi
        String identificador = "MANUAL-" + UUID.randomUUID();

        RefugiClimatic nouRefugi = new RefugiClimatic(
            identificador,
            nom,
            municipi,
            tipologia,
            adreca,
            aigua
        );

        modelo.altaRefugiClimatic(nouRefugi);

        try {
            modelo.guardar();
        } catch (IOException e) {
            System.out.println("Error guardant el refugi.");
        }

        System.out.println("Refugi donat d'alta:");
        System.out.println("Identificador: " + nouRefugi.getIdentificador());
        System.out.println(nouRefugi);

        vista.resetearFormulario();

    }


    private void cercarRefugis() {

        try {
            // Agafem les dades de la finestra
            double lat = Double.parseDouble(vista.getLatitudCerca().trim());
            double lon = Double.parseDouble(vista.getLongitudCerca().trim());

            String codi = vista.getCodiMunicipiCerca().trim();

            int quantitat = Integer.parseInt(vista.getQuantitatCerca().trim());

            if (quantitat <= 0 || lat < -90 || lat > 90
                    || lon < -180 || lon > 180) {
                System.out.println("Dades de cerca incorrectes.");
                return;
            }

            // Demanem els refugis al gestor
            List<RefugiClimatic> resultats =
                modelo.cercarMesPropers(lat, lon, codi, quantitat);

            // Mostrem els resultats per consola
            System.out.println("Refugis mes propers:");

            for (int i = 0; i < resultats.size(); i++) {

                RefugiClimatic refugi = resultats.get(i);

                System.out.println((i + 1) + ". "
                    + refugi.getTitol() + " - "
                    + refugi.getMunicipi());
            }

        } catch (NumberFormatException e) {
            System.out.println("Introdueix numeros valids.");
        }
    }

}
