package refugis.objectes;

import java.time.LocalDate;

public class Reserva {
    
    private String DNI;
    private LocalDate data;
    private RefugiClimatic refugi;
    private double preu; //??
    private boolean haEntrat;
    
    
    public Reserva(String DNI, LocalDate data, RefugiClimatic refugi, double preu, boolean haEntrat) {
        this.DNI = DNI;
        this.data = data;
        this.refugi = refugi;
        this.preu = preu;
        this.haEntrat = haEntrat;
    }


    public String getDNI() {
        return DNI;
    }


    public void setDNI(String dNI) {
        DNI = dNI;
    }


    public LocalDate getData() {
        return data;
    }


    public void setData(LocalDate data) {
        this.data = data;
    }


    public RefugiClimatic getRefugi() {
        return refugi;
    }


    public void setRefugi(RefugiClimatic refugi) {
        this.refugi = refugi;
    }


    public double getPreu() {
        return preu;
    }


    public void setPreu(double preu) {
        this.preu = preu;
    }

    public boolean isHaEntrat() {
        return haEntrat;
    }

    public void setHaEntrat(boolean haEntrat) {
        this.haEntrat = haEntrat;
    }




}
