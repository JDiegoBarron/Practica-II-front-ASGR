package org.example.controladores;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.example.models.Estudiante;
import org.example.vistas.ventanaEstudiantes;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

public class controladorEstudiante implements ActionListener {
    private final ventanaEstudiantes vista;
    private final String render = "https://practica-ii-asgr.onrender.com/estudiantes";

    public controladorEstudiante(ventanaEstudiantes vista) {
        this.vista = vista;
        iniciarEventos();
    }

    private void iniciarEventos(){
        vista.btn_mostrar.addActionListener(this);
        vista.btn_actualizar.addActionListener(this);
        vista.btn_crear.addActionListener(this);
        vista.btn_eliminar.addActionListener(this);
        vista.btn_limpiar.addActionListener(this);

        vista.tablaEstudiantes.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e){
                try {
                    llenarCamposDeTexto();
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }

    private void llenarCamposDeTexto() throws Exception {
        int renglonSeleccionado = vista.tablaEstudiantes.getSelectedRow();

        if(renglonSeleccionado != -1){
            Estudiante estudiante = json2list().get(renglonSeleccionado);

            vista.fieldId.setText(String.valueOf(estudiante.getId()));
            vista.fieldNombre.setText(estudiante.getNombre());
            vista.fieldEdad.setText(String.valueOf(estudiante.getEdad()));
            vista.fieldCarrera.setText(estudiante.getCarrera());
            vista.fieldCorreo.setText(estudiante.getCorreo());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == vista.btn_mostrar){
            rellenarTabla();
        }
        else if(e.getSource() == vista.btn_crear){
            try {
                POST();
            } catch (IOException | InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if(e.getSource() == vista.btn_actualizar){
            try {
                PUT();
            } catch (IOException | InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if(e.getSource() == vista.btn_eliminar){
            try {
                DELETE();
            } catch (IOException | InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if(e.getSource() == vista.btn_limpiar){
            limpiar();
        }
    }

    private void limpiar() {
        vista.fieldId.setText("");
        vista.fieldNombre.setText("");
        vista.fieldEdad.setText("");
        vista.fieldCarrera.setText("");
        vista.fieldCorreo.setText("");
    }

    public void POST() throws IOException, InterruptedException {
        Estudiante estudiante = new Estudiante();
        estudiante.setNombre(vista.fieldNombre.getText());
        estudiante.setEdad(Integer.parseInt(vista.fieldEdad.getText()));
        estudiante.setCarrera(vista.fieldCarrera.getText());
        estudiante.setCorreo(vista.fieldCorreo.getText());

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        String json = "{"
                + "\"nombre\": \"" + estudiante.getNombre() + "\","
                + "\"edad\": " + estudiante.getEdad() + ","
                + "\"carrera\": \"" + estudiante.getCarrera() + "\","
                + "\"correo\": \"" + estudiante.getCorreo() + "\""
                + "}";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(render))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Código de estado: " + response.statusCode());
        System.out.println("Respuesta del servidor: " + response.body());
        JOptionPane.showMessageDialog(vista, "Estudiante agregado exitosamente");
    }

    public String GET() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(render))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    private List<Estudiante> json2list() throws Exception {
        String json = GET();

        Gson gson = new Gson();
        return gson.fromJson(json, new TypeToken<List<Estudiante>>(){}.getType());
    }

    public void rellenarTabla() {
        try {
            List<Estudiante> lista = json2list();

            DefaultTableModel modelo = (DefaultTableModel) vista.tablaEstudiantes.getModel();
            modelo.setRowCount(0);

            for (Estudiante e : lista) {
                Object[] fila = { e.getId(), e.getNombre(), e.getEdad(), e.getCarrera(), e.getCorreo() };
                modelo.addRow(fila);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void PUT() throws IOException, InterruptedException {
        Estudiante estudiante = new Estudiante();
        estudiante.setId(Integer.parseInt(vista.fieldId.getText()));
        estudiante.setNombre(vista.fieldNombre.getText());
        estudiante.setEdad(Integer.parseInt(vista.fieldEdad.getText()));
        estudiante.setCarrera(vista.fieldCarrera.getText());
        estudiante.setCorreo(vista.fieldCorreo.getText());

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        String json = "{"
                + "\"nombre\": \"" + estudiante.getNombre() + "\","
                + "\"edad\": " + estudiante.getEdad() + ","
                + "\"carrera\": \"" + estudiante.getCarrera() + "\","
                + "\"correo\": \"" + estudiante.getCorreo() + "\""
                + "}";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(render+"/"+estudiante.getId()))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Código de estado: " + response.statusCode());
        JOptionPane.showMessageDialog(vista, "Estudiante actualizado exitosamente");
    }

    public void DELETE() throws IOException, InterruptedException {
        Estudiante estudiante = new Estudiante();
        estudiante.setId(Integer.parseInt(vista.fieldId.getText()));

        try {
            HttpClient client = HttpClient.newHttpClient();
            String url = render +"/"+ estudiante.getId();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .DELETE()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200 || response.statusCode() == 204) {
                JOptionPane.showMessageDialog(null, "Estudiante " + estudiante.getId() + " eliminado");
                rellenarTabla();
            } else {
                System.err.println("codigo" + response.statusCode());
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error de conexión" + e.getMessage());
        }
    }
}
