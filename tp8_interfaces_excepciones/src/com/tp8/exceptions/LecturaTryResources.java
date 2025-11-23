package com.tp8.exceptions;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LecturaTryResources {
    public static void ejecutar() {
        try (BufferedReader br = new BufferedReader(new FileReader("archivo.txt"))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }
}
