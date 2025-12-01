/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pproyecto.poo;
/**
 *
 * @author user
 */

public class Tesis extends ArchivosBiblioteca {

    private String carrera;
    private String tutor;
    
 // Constructor 
    public Tesis(String carrera, String tutor, String titulo, String autor, int año) {
        super(titulo, autor, año);
        this.carrera = carrera;
        this.tutor = tutor;
    }

    Tesis(String t, String a, int y, String c, String tut) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mostrarInformación() {
         System.out.println("=== TESIS ===");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año: " + añoPublicacion);
        System.out.println("Carrera: " + carrera);
        System.out.println("Tutor: " + tutor);
        System.out.println("Nota: Las tesis no se prestan por política de biblioteca.");
    }

    @Override
    public double calcularMulta(int dias) {
        System.out.print("Ingrese días de atraso de la tesis: ");
        dias = sc.nextInt();

        double multa = dias * 15; 
       return multa;
}
}