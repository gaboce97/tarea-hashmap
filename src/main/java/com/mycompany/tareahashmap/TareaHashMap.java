/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareahashmap;
import java.util.HashMap;

/**
 *
 * @author ASUS ROG STRIX
 */
public class TareaHashMap {

    public static void main(String[] args) {
        
        //Crear el mapa
        
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("Nombre ", " Gabriela Ochoa");
        informacionPersonal.put("Edad ", " 28 años");
        informacionPersonal.put("Ciudad ", " Guayaquil");

        // acceder y modificar valores
        
        informacionPersonal.put("Ciudad ", " Santa Rosa");
        informacionPersonal.put("Profesion ", " Productora Audiovisual");
        
        
        // Verificar existencia de claves
        if (!informacionPersonal.containsKey("Telefono ")){
        informacionPersonal.putIfAbsent("Telefono ", " 0985872065");
        }
        
        //Eliminar una clave : edad
        
        informacionPersonal.remove("Edad ");
        
        //Imprimir el resultado
        System.out.println(informacionPersonal);
        
    }
}
