package refugis.objectes;

import java.time.LocalDate;

public class Reserva {
    
    private String DNI;
    private LocalDate data;
    private RefugiClimatic refugi;
    private double preu; //??
    
    
    public Reserva(String DNI, LocalDate data, RefugiClimatic refugi, double preu) {
        this.DNI = DNI;
        this.data = data;
        this.refugi = refugi;
        this.preu = preu;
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




}
