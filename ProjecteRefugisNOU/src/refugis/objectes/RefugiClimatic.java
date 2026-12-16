package refugis.objectes;

public class RefugiClimatic {

    private String nom;
    private String indicador_refugi;  //el id del refugi
    private String municipi;
    private String codi_municipi; //ho deixo en String perque sino es menja el 0 de davant
    private double latitud;
    private double longitud;
    private String aigua;
    private String adreca;
    private String tipologia;
    
    
    public RefugiClimatic(String nom, String indicador_refugi, String municipi, String codiMunicipi, double latitud,
            double longitud, String aigua, String adreca, String tipologia) {
        this.nom = nom;
        this.indicador_refugi = indicador_refugi;
        this.municipi = municipi;
        this.codi_municipi = codiMunicipi;
        this.latitud = latitud;
        this.longitud = longitud;
        this.aigua = aigua;
        this.adreca = adreca;
        this.tipologia = tipologia;
    }


    public String getNom() {
        return nom;
    }


    public void setNom(String nom) {
        this.nom = nom;
    }


    public String getIndicador_refugi() {
        return indicador_refugi;
    }


    public void setIndicador_refugi(String indicador_refugi) {
        this.indicador_refugi = indicador_refugi;
    }


    public String getMunicipi() {
        return municipi;
    }


    public void setMunicipi(String municipi) {
        this.municipi = municipi;
    }


    public String getCodi_municipi() {
        return codi_municipi;
    }


    public void setCodi_municipi(String codi_municipi) {
        this.codi_municipi = codi_municipi;
    }


    public double getLatitud() {
        return latitud;
    }


    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }


    public double getLongitud() {
        return longitud;
    }


    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }


    public String getAigua() {
        return aigua;
    }


    public void setAigua(String aigua) {
        this.aigua = aigua;
    }


    public String getAdreca() {
        return adreca;
    }


    public void setAdreca(String adreca) {
        this.adreca = adreca;
    }


    public String getTipologia() {
        return tipologia;
    }


    public void setTipologia(String tipologia) {
        this.tipologia = tipologia;
    }
        
    
    public double getPreuPerDia(){
        return 0;
    }


}
