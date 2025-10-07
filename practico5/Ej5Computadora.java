/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico5;

/**
 *
 * @author Pedro
 */
public class Ej5Computadora {
    private String marca;
    private String numeroSerie;
    private Ej5PlacaMadre placaMadre; // Composición
    private Ej5Propietario propietario; // Asociación bidireccional
    
    public Ej5Computadora(String marca, String numeroSerie, String modeloPlaca, String chipset) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.placaMadre = new Ej5PlacaMadre(modeloPlaca, chipset); // Composición
    }
    
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    
    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }
    
    public Ej5PlacaMadre getPlacaMadre() { return placaMadre; }
    
    public Ej5Propietario getPropietario() { return propietario; }
    public void setPropietario(Ej5Propietario propietario) {
        this.propietario = propietario;
        if (propietario != null && propietario.getComputadora() != this) {
            propietario.setComputadora(this);
        }
    }
}
