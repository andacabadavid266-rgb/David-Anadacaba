/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicios;

import java.util.Scanner;

/**
 *
 * @author Estudiante
 */
public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("MENÚ DE OPCIONES");
        System.out.println("1. Ver perfil");
        System.out.println("2. Editar datos");
        System.out.println("3. Cerrar sesión");
        System.out.print("Elija una opción: ");

        int opcion = sc.nextInt();

        switch(opcion) {
            case 1:
                System.out.println("Mostrando perfil...");
                break;
            case 2:
                System.out.println("Editando datos...");
                break;
            case 3:
                System.out.println("Cerrando sesión...");
                break;
            default:
                System.out.println("Opción inválida");
        }
    }
}
    
