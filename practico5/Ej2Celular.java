/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico5;

/**
 *
 * @author Pedro
 */
public class Ej2Celular {
    private String imei;
    private String marca;
    private String modelo;
    private Ej2Bateria bateria; // Agregación
    private Ej2Usuario usuario; // Asociación bidireccional
    
    public Ej2Celular(String imei, String marca, String modelo) {
        this.imei = imei;
        this.marca = marca;
        this.modelo = modelo;
    }    
    
    public void setBateria(Ej2Bateria bateria) {
        this.bateria = bateria;
    }
    
    public String getImei() { return imei; }
    public void setImei(String imei) { this.imei = imei; }
    
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    
    public Ej2Bateria getBateria() { return bateria; }
    
    public Ej2Usuario getUsuario() { return usuario; }
    public void setUsuario(Ej2Usuario usuario) {
        this.usuario = usuario;
        if (usuario != null && usuario.getCelular() != this) {
            usuario.setCelular(this);
        }
    }
}
