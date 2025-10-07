/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico5;

/**
 *
 * @author Pedro
 */
public class Ej4TarjetaDeCredito {
     private String numero;
    private String fechaVencimiento;
    private Ej4Cliente cliente; // Asociación bidireccional
    private Ej4Banco banco; // Agregación
    
    public Ej4TarjetaDeCredito(String numero, String fechaVencimiento) {
        this.numero = numero;
        this.fechaVencimiento = fechaVencimiento;
    }
    
    public void setBanco(Ej4Banco banco) {
        this.banco = banco;
    }
    
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    
    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { 
        this.fechaVencimiento = fechaVencimiento; 
    }
    
    public Ej4Cliente getCliente() { return cliente; }
    public void setCliente(Ej4Cliente cliente) {
        this.cliente = cliente;
        if (cliente != null && cliente.getTarjeta() != this) {
            cliente.setTarjeta(this);
        }
    }
    
    public Ej4Banco getBanco() { return banco; }
}
