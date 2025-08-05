package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner LeerTeclado=new Scanner(System.in);

        System.out.println("1: listado de preguntas");
        Boolean peguntaUno= LeerTeclado.nextBoolean();

        System.out.println("2: ¿Alguna vez copiaste un código sin saber nada?");
        Boolean preguntaDos= LeerTeclado.nextBoolean();

        System.out.println("3: ¿Has usado ChaGpt para todas tus tareas?");
        Boolean PreguntaTres= LeerTeclado.nextBoolean();

        System.out.println("4: ¿Cuántas veces has dicho mañana estudio eso?");
        String preguntaCuatro= LeerTeclado.nextLine();

        System.out.println("5: ¿Te has rendido al intentar programas?");
        Boolean preguntaCinco= LeerTeclado.nextBoolean();

        System.out.println("6: ¿Has querido golpear a Juan José?");
        Boolean preguntaSeis= LeerTeclado.nextBoolean();

        System.out.println("7: ¿Te han servido los 0.5 para algo?");
        Boolean preguntaSiete= LeerTeclado.nextBoolean();

        System.out.println("8: ¿Has querido renunciar a la Juanfe?");
        Boolean preguntaOcho= LeerTeclado.nextBoolean();

        System.out.println("9: ¿Le has copiado a alguna compañera?");
        Boolean preguntaNueve= LeerTeclado.nextBoolean();

        System.out.println("10: ¿Te imaginas programando en el futuro?");
        Boolean preguntaDiez= LeerTeclado.nextBoolean();



    }
}