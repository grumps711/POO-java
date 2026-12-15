package refugis.objectes;

public class ServeiPrivat extends RefugiClimatic{

    private double preuPerDia;

    public ServeiPrivat(String nom, String indicador_refugi, String municipi, String codi_municipi, double latitud,
            double longitud, String aigua, String adreca, String tipologia, double preuPerDia) {
        super(nom, indicador_refugi, municipi, codi_municipi, latitud, longitud, aigua, adreca, tipologia);
        this.preuPerDia = preuPerDia;
    }

    @Override
    public double getPreuPerDia() {
        return preuPerDia;
    }

    public void setPreuPerDia(double preuPerDia) {
        this.preuPerDia = preuPerDia;
    }

}
