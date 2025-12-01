/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pproyecto.poo;
/**
 *
 * @author user
 */
public class Profesor extends Usuario {

    private int maxPrestamos = 5;
    private int prestamosActuales= 0;

    public Profesor(int prestamosActuales) {
        this.prestamosActuales = prestamosActuales;
    }

    @Override
    public void consultarMaterial() {
        System.out.println(nombres  + "Docente consultando material...");
    }

    @Override
    public void solicitarPrestamo() throws Exception {
        if (prestamosActuales >= maxPrestamos)
            throw new Exception("El docente ya llegó al límite de préstamos.");

        prestamosActuales++;
        System.out.println("Préstamo registrado correctamente.");
    }
}

