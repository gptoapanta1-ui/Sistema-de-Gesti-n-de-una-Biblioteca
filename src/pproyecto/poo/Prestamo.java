/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pproyecto.poo;
/**
 *
 * @author Hp
 */
public class Prestamo{
    
    private String nombreUsuario;
    private String nombreArchivo;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private double multa;

    public Prestamo() {
    }
  
    public Prestamo(String nombreUsuario, String nombreArchivo, String fechaPrestamo, String fechaDevolucion, double multa) {
        this.nombreUsuario = nombreUsuario;
        this.nombreArchivo = nombreArchivo;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.multa = multa;
    }

    Prestamo(String fp, String fd, int r) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

     public void mostrar() {
        System.out.println("=== PRÉSTAMO ===");
        System.out.println("Usuario: " + nombreUsuario);
        System.out.println("Archivo: " + nombreArchivo);
        System.out.println("Fecha préstamo: " + fechaPrestamo);
        System.out.println("Fecha devolución: " + fechaDevolucion);
        System.out.println("Multa: $" + multa);
    
     }
  
}
