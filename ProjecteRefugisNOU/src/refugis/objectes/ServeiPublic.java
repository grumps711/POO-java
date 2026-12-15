package refugis.objectes;

public class ServeiPublic extends RefugiClimatic{
    

    private String fontDades;

    public ServeiPublic(String nom, String indicador_refugi, String municipi, String codi_municipi, double latitud,
            double longitud, String aigua, String adreca, String tipologia, String fontDades) {
        super(nom, indicador_refugi, municipi, codi_municipi, latitud, longitud, aigua, adreca, tipologia);
        this.fontDades = fontDades;
    }

    public String getFontDades() {
        return fontDades;
    }

    public void setFontDades(String fontDades) {
        this.fontDades = fontDades;
    }

    

}
