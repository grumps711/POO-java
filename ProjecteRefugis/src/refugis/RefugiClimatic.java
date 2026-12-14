package refugis;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class RefugiClimatic implements Serializable{

    @SerializedName("nom")
    private String titol;
    private String municipi;
    @SerializedName("tipologia")
    private String tipologiaRefugi;
    private String adreca;
    @SerializedName("aigua")
    private String aiguaPotable;
    @SerializedName("indicador_refugi")
    private String identificador;
    @SerializedName("codi_municipi")
    private String codiMunicipi;
    private String latitud;
    private String longitud;
    private static final long serialVersionUID = 1L;

    public RefugiClimatic(String titol, String municipi, String tipologiaRefugi, String adreca, String aiguaPotable) {

        this.titol = titol;
        this.municipi = municipi;
        this.tipologiaRefugi = tipologiaRefugi;
        this.adreca = adreca;
        this.aiguaPotable = aiguaPotable;
    }

    public RefugiClimatic(String identificador, String titol,String municipi, String tipologiaRefugi,
        String adreca, String aiguaPotable) {

        this(titol, municipi, tipologiaRefugi, adreca, aiguaPotable);
        this.identificador = identificador;
    }

    public String getTitol() {
        return titol;
    }

    public String getMunicipi() {
        return municipi;
    }

    public String getTipologiaRefugi() {
        return tipologiaRefugi;
    }

    public String getAdreca() {
        return adreca;
    }

    public String getAiguaPotable() {
        return aiguaPotable;
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public String getCodiMunicipi() {
        return codiMunicipi;
    }

    public void setCodiMunicipi(String codiMunicipi) {
        this.codiMunicipi = codiMunicipi;
    }

    @Override
    public String toString() {
        return titol + " [" + tipologiaRefugi + "]" +
            "\n   " + municipi + " · " + adreca +
            "\n   Aigua potable: " + aiguaPotable;
    }

 

}
