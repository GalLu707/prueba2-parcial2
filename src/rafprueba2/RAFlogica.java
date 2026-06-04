/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rafprueba2;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author USER
 */
public class RAFlogica {
  private static final String arc_tarea= "tarea.txt";


 public static void agregartarea(String tarea){
     try{
         File arch = new File(arc_tarea);
         
         FileWriter escri = new FileWriter(arch , true);
         
         escri.write("[ ] " + tarea + "\n");
         escri.close();
         
         System.out.println("\n tarea agregada: " + tarea);
     }catch(IOException e){
         System.out.println("error al agregar la tarea " + e.getMessage());
     }
 }
 
 public static void mostrarTarea(){
            System.out.println("====lista de tareas====");
            System.out.println("=======================");
            
            File arch = new File(arc_tarea);
            
            if(!arch.exists() || arch.length()==0){
                System.out.println("no hay tareas registradas");
                return;
                
            }
            
            try{
                FileReader lec = new FileReader(arch);
                
                int carac;
                String linea= "";
                int contador = 1;
                
                
                while((carac = lec.read()) != -1){
                    if(carac== '\n'){
//                        System.out.println(contador+ ". "+ linea);
//                        contador++;
//                        linea="";
                        System.out.println(contador + ". " + linea.trim());
                        contador++;
                        linea = "";


                        
                    }else{
                        linea += (char) carac;
                    }
                    
                } 
                if(!linea.isEmpty()){
                    System.out.println(contador + ". " + linea);
                    
                }
                lec.close();
            }catch(IOException e){
                System.out.println("Error al leer las tareas " + e.getMessage());
            }
            
            
            
            
 }
 
 public static void completarTarea(int numeroTarea){
     File arch = new File(arc_tarea);
     
     if(!arch.exists()){
         System.out.println("no hay tareas para completar.");
         return; 
         
     }
     
     
     
     
     
     try{
         FileReader lec = new FileReader(arch);
         
         int caract;
          String contenidoCompleto = "";
          
            while ((caract = lec.read()) != -1) {
                contenidoCompleto += (char) caract;
            }
         lec.close();
         
         String[] lineas = contenidoCompleto.split("\n");
         
         if(numeroTarea < 1 || numeroTarea> lineas.length){
             System.out.println("numero de tarea invalido");
             return;
         }
         
         String tareaCompeOri ="";
         
         
         int indice = numeroTarea -1;
         
          String lineaLimpia = lineas[indice].trim();
         
         if (lineaLimpia.startsWith("[ ]")){
               lineas[indice] = "[✓]" + lineaLimpia.substring(3);
                tareaCompeOri = lineaLimpia.substring(4);
             
//             lineas[indice] = "[✓]" + lineas[indice].substring(3);
//                tareaCompeOri = lineas[indice].substring(4);
         }else{
             System.out.println("la tarea ya estaba completada");
             return;
         }
         
         FileWriter escr = new FileWriter(arch, false);
         
         for(String l : lineas){
             if (!l.trim().isEmpty()) {
                 escr.write(l + "\n");
                 escr.write(l.trim() + "\n");
             }
         }
         escr.close();
         System.out.println("\n✓ Tarea # "+ numeroTarea + " completada " + tareaCompeOri);
     }catch (IOException e){
         System.out.println("Error al completar la tarea: " +e.getMessage());
     }
 }
 
 
   
}
