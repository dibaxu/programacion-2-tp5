/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico5;

/**
 *
 * @author Pedro
 */
public class Ej1Foto {
    private String imagen;
    private String formato;
    
    public Ej1Foto(String imagen, String formato) {
        this.imagen = imagen;
        this.formato = formato;
    }    
    
    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
    
    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }
}
