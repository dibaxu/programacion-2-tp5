/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico5;

/**
 *
 * @author Pedro
 */
public class Ej3Libro {
    private String titulo;
    private String isbn;
    private Ej3Autor autor; // Asociación unidireccional
    private Ej3Editorial editorial; // Agregación
    
    public Ej3Libro(String titulo, String isbn, Ej3Autor autor) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor; // Asociación
    }
    
    public void setEditorial(Ej3Editorial editorial) {
        this.editorial = editorial;
    }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public Ej3Autor getAutor() { return autor; }
    public void setAutor(Ej3Autor autor) { this.autor = autor; }
    
    public Ej3Editorial getEditorial() { return editorial; }
}
