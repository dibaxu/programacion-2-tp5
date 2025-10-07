/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico5;

/**
 *
 * @author Pedro
 */
public class Ej12Impuesto {
    private double monto;
    private Ej12Contribuyente contribuyente; // Asociación unidireccional
    
    public Ej12Impuesto(double monto, Ej12Contribuyente contribuyente) {
        this.monto = monto;
        this.contribuyente = contribuyente;
    }
    
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    
    public Ej12Contribuyente getContribuyente() { return contribuyente; }
    public void setContribuyente(Ej12Contribuyente contribuyente) { 
        this.contribuyente = contribuyente; 
    }
}
