package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String verde="\u001B[32m";
        System.out.println(verde+"EPM");

        Scanner LeerTeclado= new Scanner(System.in);

        String nombreUsuario;
        String ciudad;
        String direccion;
        Integer estrato;
        Integer telefono;
        Integer contrato;

        System.out.println("Bienvenido a EPM");

        System.out.println("Cual es tu nombre 💖:  ");
        nombreUsuario=LeerTeclado.nextLine();

        System.out.println("Cual es la ciudad en donde resides🌎:  ");
        ciudad=LeerTeclado.nextLine();

        System.out.println("Cual es tu direccion🏠:  ");
        direccion=LeerTeclado.nextLine();

        System.out.println("Dime que estrato tienes🤨:" );
        estrato= LeerTeclado.nextInt();

        System.out.println("Digitame tu numero de celular📲:   ");
        telefono= LeerTeclado.nextInt();

        System.out.println("digitame el numero de contrato📃:   ");
        contrato= LeerTeclado.nextInt();

        if (estrato==1){
            System.out.println("Felicidades tienes un descuento del 50%");
        } else if (estrato==2) {
            System.out.println("Felicidades tienes un descuento del 25%");
        } else if (estrato==3) {
            System.out.println("Felicidades tienes un desucento del 10%");
        }else {
            System.out.println("Lo siento no eres beneficiario de los descuentos");
        }
        {

        }

        }
    }
