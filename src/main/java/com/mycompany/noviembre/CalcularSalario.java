/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.noviembre;

/**
 *
 * @author rcg
 */
import java.util.Scanner;
public class CalcularSalario {
    public static void main(String args[]) {
        Scanner scan = new Scanner (System.in);
        String respuesta;
        char claseEmpleado;
        int tipoEmpleado, horasTrabajadas, horasExtras = 0;
        double salarioPorHora = 0, salarioPorHoraExtra = 0, salarioSemanal;
        final double HORA_NORMAL_A1 = 20, HORA_NORMAL_A2 = 18, HORA_NORMAL_A3 = 16, HORA_NORMAL_O1 = 12, HORA_NORMAL_O2 = 10, HORA_EXTRA_A1 = 10, HORA_EXTRA_A2 = 8, HORA_EXTRA_A3 = 6, HORA_EXTRA_O1 = 6, HORA_EXTRA_O2 = 4;
        System.out.println("Ingrese el número de horas que trabajó esta semana");
        horasTrabajadas = scan.nextInt();
        System.out.println("Ingrese su clase");
        System.out.println("A");
        System.out.println("O");
        respuesta = scan.next();
        claseEmpleado = respuesta.charAt(0);
        if ((claseEmpleado == 'a')||(claseEmpleado == 'A')) {
            System.out.println("Ingrese su tipo de empleado");
            System.out.println("1");
            System.out.println("2");
            System.out.println("3");
            tipoEmpleado = scan.nextInt();
            if (tipoEmpleado == 1) {
                salarioPorHora = HORA_NORMAL_A1;
                salarioPorHoraExtra = HORA_EXTRA_A1;
            } else if (tipoEmpleado == 2) {
                salarioPorHora = HORA_NORMAL_A2;
                salarioPorHoraExtra = HORA_EXTRA_A2;
            } else if (tipoEmpleado == 3) {
                salarioPorHora = HORA_NORMAL_A3;
                salarioPorHoraExtra = HORA_EXTRA_A3;
            } else {
                System.out.println("Opción inválida");
            }
        } else if ((claseEmpleado == 'o')||(claseEmpleado == 'O')) {
            System.out.println("Ingrese su tipo de empleado");
            System.out.println("1");
            System.out.println("2");
            tipoEmpleado = scan.nextInt();
            if (tipoEmpleado == 1) {
                salarioPorHora = HORA_NORMAL_O1;
                salarioPorHoraExtra = HORA_EXTRA_O1;
            } else if (tipoEmpleado == 2) {
                salarioPorHora = HORA_NORMAL_O2;
                salarioPorHoraExtra = HORA_EXTRA_O2;
            } else {
                System.out.println("Opción inválida");
            }
        } else {
            System.out.println("Opción inválida");
        }
        if (horasTrabajadas <= 40) {
            salarioSemanal = horasTrabajadas * salarioPorHora;
        } else {
            salarioSemanal = (40 * salarioPorHora) + ((horasTrabajadas - 40) * salarioPorHoraExtra);
        }
        System.out.println("Su salario de esta semana es de $"+salarioSemanal);
    }
}
