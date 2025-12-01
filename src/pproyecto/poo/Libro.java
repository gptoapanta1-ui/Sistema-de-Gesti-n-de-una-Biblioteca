/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pproyecto.poo;
/**
 *
 * @author user
 */
public class Libro extends ArchivosBiblioteca implements IPrestamo {

    private int numPag;
    private String categoria;
 
    public Libro(int numPag, String categoria, String titulo, String autor, int año) {
        super(titulo, autor, año);
        this.numPag = numPag;
        this.categoria = categoria;
    }

    Libro(String t, String a, int y, int pag, String cat) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


    @Override
    public void prestar() {
         System.out.println("El libro '" + titulo + "' ha sido prestado.");
    }

    @Override
    public void devolver() {
       System.out.println("El libro '" + titulo + "' ha sido devuelto.");
    }

    @Override
    public double calcularMulta(int dias) {
     double multa = dias * 5;
        System.out.println("Multa total: $" + multa);
        return multa;
    }

    @Override
    public void mostrarInformación() {
        System.out.println("=== LIBRO ===");
        System.out.println("Título: " + getTitulo());
        System.out.println("Autor: " + getAutor());
        System.out.println("Año: " + getAñoPublicacion());
        System.out.println("Páginas: " + numPag);
        System.out.println("Categoría: " + categoria);
    }}
