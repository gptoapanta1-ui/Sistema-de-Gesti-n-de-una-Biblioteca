/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pproyecto.poo;
import java.util.Scanner;
/**
 *
 * @author user
 */
public class PproyectoPOO {
    public static void main(String[] args) {

        Biblioteca b = new Biblioteca();
        Scanner sc = new Scanner(System.in);

        int opcion = 0;

        do {
            System.out.println("\n=== MENÚ BIBLIOTECA ===");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Registrar material");
            System.out.println("3. Registrar préstamo");
            System.out.println("4. Ver archivos");
            System.out.println("5. Ver préstamos");
            System.out.println("6. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Cédula: ");
                    String ced = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nom = sc.nextLine();
                    b.agregarUsuario(new Estudiante(ced,nom));
                    break;

                case 2:
                    System.out.println("1. Libro  2. Revista  3. Tesis");
                    int tipo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Título: ");
                    String t = sc.nextLine();
                    System.out.print("Autor: ");
                    String a = sc.nextLine();
                    System.out.print("Año: ");
                    int y = sc.nextInt();
                    sc.nextLine();

                    if (tipo == 1) {
                        System.out.print("Páginas: ");
                        int pag = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Categoría: ");
                        String cat = sc.nextLine();
                        b.agregarArchivo(new Libro(t, a, y, pag, cat));
                    } else if (tipo == 2) {
                        System.out.print("Edición: ");
                        int ed = sc.nextInt();
                        b.agregarArchivo(new Revista(t, a, y, ed));
                    } else {
                        System.out.print("Carrera: ");
                        String c = sc.nextLine();
                        System.out.print("Tutor: ");
                        String tut = sc.nextLine();
                        b.agregarArchivo(new Tesis(t, a, y, c, tut));
                    }break;



                case 3:

    // Elegir usuario
    System.out.println("Seleccione un usuario:");
    for (int i = 0; i < b.usuarios.size(); i++) {
        System.out.println(i + ". " + b.usuarios.get(i).getNombres());
    }
    System.out.print("Ingrese número: ");
    int uIndex = sc.nextInt();
    sc.nextLine();

    // Elegir archivo
    System.out.println("Seleccione un archivo:");
    for (int i = 0; i < b.archivos.size(); i++) {
        System.out.println(i + ". " + b.archivos.get(i).getTitulo());
    }
    System.out.print("Ingrese número: ");
    int aIndex = sc.nextInt();
    sc.nextLine();

    // Pedir fechas
    System.out.print("Fecha préstamo: ");
    String fp = sc.nextLine();
    System.out.print("Fecha devolución: ");
    String fd = sc.nextLine();
    System.out.print("Días de retraso: ");
    int r = sc.nextInt();
    sc.nextLine();

    // Crear préstamo correctamente
    b.registrarPrestamo(new Prestamo(
            b.usuarios.get(uIndex).getNombres(),
            b.archivos.get(aIndex).getTitulo(),
            fp,
            fd,
            r
    ));

    System.out.println("Préstamo registrado correctamente.");
    break;


                case 4:
                    b.verArchivos();
                    break;

                case 5:
                    b.verPrestamos();
                    break;

            }

        } while (opcion != 6);

        System.out.println("Saliendo...");
    }
}

