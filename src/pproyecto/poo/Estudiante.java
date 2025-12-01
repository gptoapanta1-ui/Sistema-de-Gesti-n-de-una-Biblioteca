/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pproyecto.poo;

/**
 *
 * @author user
 */


public class Estudiante extends Usuario {

    private String carrera;
    private int semestre;

    public Estudiante(String carrera, int semestre) {
        this.carrera = carrera;
        this.semestre = semestre;
    }

    Estudiante(String ced, String nom) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void consultarMaterial() {
        System.out.println(nombres + "Estudiante consultando material...");
    }

    @Override
    public void solicitarPrestamo() {
        System.out.println("Realizar el préstamo según su estado.");
    }

  
    
}

