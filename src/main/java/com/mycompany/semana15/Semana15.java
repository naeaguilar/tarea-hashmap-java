/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana15;

/**
 *
 * @author INSPIRON 15
 */
import java.util.HashMap; 

public class Semana15 {
    
    public static void main(String[] args) {

        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Laura López");
        informacionPersonal.put("edad", 25);
        informacionPersonal.put("ciudad", "Machala");

        informacionPersonal.put("ciudad", "Zaruma");
        informacionPersonal.put("profesion", "Ingeniera en Tecnologias");

        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono", "0993069395");
        }

        informacionPersonal.remove("edad");

        System.out.println("Información final:");
        for (String clave : informacionPersonal.keySet()) {
            System.out.println(clave + " -> " + informacionPersonal.get(clave));
        }
    }
}

