/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rafprueba2;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class RAFPrueba2 {
//private static final String arc_tarea= "tarea.txt";
   
    public static void main(String[] args) {
        //ola
        Scanner scn = new Scanner(System.in);
        
        RAFlogica ola = new RAFlogica();
        int op = 4;

        do{
            
            System.out.println("======Gestor de tareas======");
            System.out.println("1. agregar tarea");
            System.out.println("2. Mostrar tarea");
            System.out.println("3. Completar tarea");
            System.out.println("4. Salir");
            System.out.print("\nseleccione una opcion");
            System.out.print(":");
            
            op = scn.nextInt();
            
            
            
            
            
            switch(op){
                case 1:
                    
                     System.out.print("Ingresa la nueva tarea: ");
                    String nuevaTarea = scn.nextLine();
                   RAFlogica.agregartarea(nuevaTarea);
                    break;
                case 2:
                     RAFlogica.mostrarTarea();
                    break;
                case 3:
                    
                    System.out.println("ingrese el numero de tarea a completar");
                    int NumTarea= scn.nextInt();
                    
                    RAFlogica.completarTarea(NumTarea);
                    break;
                case 4:
                    
                    System.out.println("saliendo del programa ");
                    break;
                default: 
                    System.out.println("Selecciome una opcion valida :c");
            }
        }while(op!=0);
    }
    
}
