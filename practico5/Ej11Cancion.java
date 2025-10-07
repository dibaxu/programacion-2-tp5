/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico5;

/**
 *
 * @author Pedro
 */
public class Ej11Cancion {
    private String titulo;
    private Ej11Artista artista; // Asociación unidireccional
    
    public Ej11Cancion(String titulo, Ej11Artista artista) {
        this.titulo = titulo;
        this.artista = artista;
    }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public Ej11Artista getArtista() { return artista; }
    public void setArtista(Ej11Artista artista) { this.artista = artista; }
}
