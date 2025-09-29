package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Membresía SmartFIT🏋️");
        System.out.println("--------");
        //Objetivo: Crear un software que permita
        // el ingreso de un usuario con nombre y contraseña que solo permita hasta tres intentos
        // y si no logra ingresar correctamente lo bloquea

        //1. simulando los datos de BD
        String nombreGuardadoBD = "dimar0213";
        String contraseñaGuardadaBD = "021019";

        //2. capturando los datos de usuario


        //3. Comparar si lo s datos coinciden o NO
        //4. Contador de opciones (intentos)
        Integer contador = 0;
        while(contador<3){
            Scanner leerTeclado = new Scanner(System.in);
            System.out.println("1. Digita tu usuario: 🧑");
            String nombreDigitado = leerTeclado.nextLine();
            System.out.println("2. Digita tu contaseña 🔐");
            String contraseñaDigitada = leerTeclado.nextLine();
            if (nombreGuardadoBD.equals(nombreDigitado) && contraseñaGuardadaBD.equals(contraseñaDigitada)) {
                System.out.println("Bienvenido");
                break;
            } else {
                System.out.println("No puedes entrar");
                contador++;

            }
        }


    }

}