/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pproyecto.poo;

import java.util.ArrayList;

/**
 *
 * @author Hp
 */
public class Biblioteca {

    ArrayList<Usuario> usuarios = new ArrayList<>();
    ArrayList<ArchivosBiblioteca> archivos = new ArrayList<>();
    ArrayList<Prestamo> prestamos = new ArrayList<>();

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(ArrayList<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public ArrayList<ArchivosBiblioteca> getArchivos() {
        return archivos;
    }

    public void setArchivos(ArrayList<ArchivosBiblioteca> archivos) {
        this.archivos = archivos;
    }

    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(ArrayList<Prestamo> prestamos) {
        this.prestamos = prestamos;
    }
    

    public void agregarUsuario(Usuario u) {
        usuarios.add(u);
    }

    public void agregarArchivo(ArchivosBiblioteca a) {
        archivos.add(a);
    }

    public void registrarPrestamo(Prestamo p) {
        prestamos.add(p);
    }

    public void verPrestamos() {
        for (Prestamo p : prestamos) {
            p.mostrar();
        }
    }

    public void verArchivos() {
        for (ArchivosBiblioteca a : archivos) {
            a.mostrarInformación();
        }
    }
}

