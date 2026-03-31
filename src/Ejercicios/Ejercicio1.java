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
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner teclado=new Scanner (System.in);    
        System.out.println("Ingrese tu edad");
        int edad=teclado.nextInt();
        if(edad>=18){
        System.out.println("Acceso permitido");
        }else{
        System.out.println("Acceso denegado");
    }
  }
}