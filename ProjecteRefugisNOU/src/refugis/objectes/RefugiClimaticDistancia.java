package refugis.objectes;

public class RefugiClimaticDistancia implements Comparable<RefugiClimaticDistancia> {
    

    private RefugiClimatic refugi;
    private double distancia;

   
    public RefugiClimaticDistancia(RefugiClimatic refugi, double distancia) {
        this.refugi = refugi;
        this.distancia = distancia;
    }



    public RefugiClimatic getRefugi() {
        return refugi;
    }

    public void setRefugi(RefugiClimatic refugi) {
        this.refugi = refugi;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }


    //metode de interfaz Comparable necessari per dirli què estem comparant i perque faci el .sort
    //si una major retorna negatiu si laltre major positiu si iguals torna 0
    @Override
    public int compareTo(RefugiClimaticDistancia altre) {
        return Double.compare(this.distancia, altre.distancia);
    }


    public String toString(){
        return refugi.getIndicador_refugi() + "-" + refugi.getMunicipi() + " Distancia: " + getDistancia() + " Preu: " + refugi.getPreuPerDia() + "€";
    }

}
