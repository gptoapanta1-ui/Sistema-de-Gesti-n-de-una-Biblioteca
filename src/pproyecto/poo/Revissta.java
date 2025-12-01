/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pproyecto.poo;

/**
 *
 * @author user
 */

public class Revissta extends ArchivosBiblioteca implements IPrestamo{

    private int numeroEdicion;
    // Constructor
    public Revissta(int numeroEdicion, String titulo, String autor, int año) {
        super(titulo, autor, año);
        this.numeroEdicion = numeroEdicion;
    }

    Revissta(String t, String a, int y, int ed) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

        @Override
        public void mostrarInformación() {
        System.out.println("=== REVISTA ===");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año: " + añoPublicacion);
        System.out.println("Edición Nº: " + numeroEdicion);
    }

        @Override
        public void prestar() {
             System.out.println("La revista ha sido prestada."+titulo);
        }

        @Override
        public void devolver() {
             System.out.println("La revista ha sido devuelta."+titulo);
        }

    @Override
    public double calcularMulta(int dias) {
         System.out.print("Ingrese días de atraso de la revista: ");
        dias = sc.nextInt();

        double multa = dias * 10; // Valor de multa específico
       return multa;
    }
    }