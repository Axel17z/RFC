package com.mycompany.rfc;

import java.util.Scanner;

public class RFC {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese su Apellido Paterno: ");
        String apellidoPaterno = sc.nextLine().toUpperCase();
        
        System.out.print("Ingrese su Apellido Materno: ");
        String apellidoMaterno = sc.nextLine().toUpperCase();
        
        System.out.print("Ingrese su Primer Nombre: ");
        String nombre = sc.nextLine().toUpperCase();
        
        System.out.print("Ingrese su Año de nacimiento (Ejemplo: 1995): ");
        int año = sc.nextInt();
        
        System.out.print("Ingrese su Mes de nacimiento (En número, ejemplo: 4 = Abril): ");
        int mes = sc.nextInt();
        
        System.out.print("Ingrese su Día de nacimiento (Ejemplo: 7): ");
        int dia = sc.nextInt();
        
        String rfc = generarRFC(apellidoPaterno, apellidoMaterno, nombre, año, mes, dia);
        
        System.out.println("\nTu RFC generado es: " + rfc);
    }
    
    public static String generarRFC(String paterno, String materno, String nombre, int año, int mes, int dia) {
        char primeraLetraPaterno = paterno.charAt(0);
        char primeraVocalPaterno = 'X'; 
        
        for (int i = 1; i < paterno.length(); i++) {
            char c = paterno.charAt(i);
            if ("AEIOU".indexOf(c) != -1) {
                primeraVocalPaterno = c;
                break;
            }
        }
        
        char primeraLetraMaterno = materno.isEmpty() ? 'X' : materno.charAt(0);
        
        char primeraLetraNombre = nombre.charAt(0);
        
        String añoStr = String.valueOf(año);
        String añoDosDigitos = añoStr.substring(añoStr.length() - 2);
        
        String mesStr = String.format("%02d", mes);
        String diaStr = String.format("%02d", dia);
        
        String rfc = "" + primeraLetraPaterno + primeraVocalPaterno + primeraLetraMaterno + primeraLetraNombre
                + añoDosDigitos + mesStr + diaStr;
        
        return rfc;
    }
}
