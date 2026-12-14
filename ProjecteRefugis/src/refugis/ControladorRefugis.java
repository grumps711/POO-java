
package refugis;

import java.io.IOException;
import java.time.LocalDate;
import java.util.UUID;

public class ControladorRefugis {

    private VistaRefugis vista;
    private ModelRefugis modelo;

    public ControladorRefugis(VistaRefugis vista, ModelRefugis modelo) {
        this.vista = vista;
        this.modelo = modelo;
        vista.addOyenteAlta(e -> altaRefugi());
        vista.addOyenteResetear(e -> vista.resetearFormulario());
        vista.addOyenteCerca(e -> cercarRefugis());
    }

    private void altaRefugi() {

        String nom = vista.getNom().trim();
        String municipi = vista.getMunicipi().trim();
        String tipologia = vista.getTipologia().trim();
        String adreca = vista.getAdreca().trim();
        String aigua = vista.getAiguaPotable().trim();
        String codi = vista.getCodiMunicipiAlta().trim();
        String latitud = vista.getLatitudAlta().trim();
        String longitud = vista.getLongitudAlta().trim();
        

        if (nom.isEmpty() || municipi.isEmpty() || codi.isEmpty() || latitud.isEmpty() || longitud.isEmpty()) {
            System.out.println("Falten dades obligatories.");
            return;
        }

        try {

            double lat = Double.parseDouble(latitud);
            double lon = Double.parseDouble(longitud);


            String id = codi + "|MANUAL-" + UUID.randomUUID();

            RefugiClimatic refugi;

            if (vista.esServeiPrivat()) {

                double preu = Double.parseDouble(vista.getPreuPerDia().trim());
                LocalDate inici = LocalDate.parse(vista.getDataInici().trim());
                LocalDate fi = LocalDate.parse(vista.getDataFi().trim());

                if (preu < 0 || fi.isBefore(inici)) {
                    System.out.println("Preu o dates incorrectes.");
                    return;
                }

                refugi = new ServeiPrivat(id, nom, municipi, tipologia, adreca, aigua,preu, inici, fi);

            } else {
                String font = vista.getFontDades().trim();
                refugi = new ServeiPublic(id, nom, municipi, tipologia, adreca, aigua, font);
            }

            refugi.setCodiMunicipi(codi);

            refugi.setLatitud(String.valueOf(lat));
            refugi.setLongitud(String.valueOf(lon));

            System.out.println("ID del refugi: " + refugi.getIdentificador());
            System.out.println("Classe: " + refugi.getClass().getSimpleName());

            modelo.altaRefugiClimatic(refugi);

            System.out.println("Esta al Map? " + (modelo.cercarRefugiClimatic(refugi.getIdentificador()) != null));

            modelo.guardar();

            System.out.println("Refugi donat d'alta:");
            System.out.println(refugi);
            System.out.println("Identificador: " + id);

            vista.resetearFormulario();

        } catch (NumberFormatException e) {
            System.out.println("Les coordenades han de ser numeros.");

        } catch (IOException e) {
            System.out.println("Error guardant el refugi.");
        }
    }

    private void cercarRefugis() {

        try {
            double lat = Double.parseDouble(
                vista.getLatitudCerca().trim()
            );

            double lon = Double.parseDouble(
                vista.getLongitudCerca().trim()
            );

            String codi = vista.getCodiMunicipiCerca().trim();

            int quantitat = Integer.parseInt(
                vista.getQuantitatCerca().trim()
            );

            if (quantitat <= 0) {
                System.out.println("La quantitat ha de ser positiva.");
                return;
            }

            RefugiClimatic[] resultats = modelo.cercarMesPropers(lat, lon, codi, quantitat);

            System.out.println("Refugis mes propers:");

            for (int i = 0; i < resultats.length; i++) {

                RefugiClimatic refugi = resultats[i];

                System.out.println((i + 1) + ". "
                    + refugi.getTitol() + " - "
                    + refugi.getMunicipi());
            }

        } catch (NumberFormatException e) {
            System.out.println("Introdueix numeros valids.");
        }
    }
}
