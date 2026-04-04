package com.template;

import java.util.PriorityQueue;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class HospitalJCF {
    public static void main(String[] args) {
        // Usando la implementación de Java Collections Framework
        PriorityQueue<Paciente> colaEmergencia = new PriorityQueue<>();

        File archivo = new File("pacientes.txt");

        try (Scanner sc = new Scanner(archivo)) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                if (!linea.trim().isEmpty()) {
                    String[] datos = linea.split(",");
                    if (datos.length == 3) {
                        colaEmergencia.add(new Paciente(datos[0], datos[1], datos[2]));
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: Asegúrate de que 'pacientes.txt' esté en la raíz.");
            return;
        }

        System.out.println("--- Atendiendo Pacientes (Versión Java Collection Framework) ---");
        while (!colaEmergencia.isEmpty()) {

            System.out.println(colaEmergencia.poll());
        }
    }
}