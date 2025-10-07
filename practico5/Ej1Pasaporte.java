/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico5;

/**
 *
 * @author Pedro
 */
public class Ej1Pasaporte {
    private String numero;
    private String fechaEmision;
    private Ej1Foto foto; // Composición
    private Ej1Titular titular; // Asociación bidireccional
    
    public Ej1Pasaporte(String numero, String fechaEmision, String imagenFoto, String formatoFoto) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = new Ej1Foto(imagenFoto, formatoFoto); // Composición, se crea dentro
    }
    
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    
    public String getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(String fechaEmision) { this.fechaEmision = fechaEmision; }
    
    public Ej1Foto getFoto() { return foto; }
    
    public Ej1Titular getTitular() { return titular; }
    public void setTitular(Ej1Titular titular) {
        this.titular = titular;
        if (titular != null && titular.getPasaporte() != this) {
            titular.setPasaporte(this);
        }
    }
}
