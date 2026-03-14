package org.example;

import org.example.controladores.controladorEstudiante;
import org.example.vistas.ventanaEstudiantes;


public class Main {
    static void main() {
        try {
            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println(e);
        }
        new controladorEstudiante(new ventanaEstudiantes());
    }
}
