package com.mycompany.school;

import com.mycompany.facade.SchoolFacade;
import com.mycompany.modelo.Curso;
import com.mycompany.modelo.Estudiante;
import com.school.model.Profesor;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    private final SchoolFacade facade = new SchoolFacade();

    @Override
    public void start(Stage primaryStage) {
        TabPane tabPane = new TabPane();

        // ----- TAB CREAR ESTUDIANTE -----
        VBox estudianteBox = new VBox(10);
        estudianteBox.setPadding(new Insets(10));
        TextField txtNombreEst = new TextField();
        txtNombreEst.setPromptText("Nombre del estudiante");
        Button btnAddEst = new Button("Agregar Estudiante");
        TextArea txtEstList = new TextArea();
        txtEstList.setEditable(false);

        btnAddEst.setOnAction(e -> {
            Estudiante nuevo = new Estudiante(txtNombreEst.getText());
            facade.agregarEstudiante(nuevo);
            txtNombreEst.clear();
            actualizarEstudiantes(txtEstList);
        });

        estudianteBox.getChildren().addAll(txtNombreEst, btnAddEst, txtEstList);
        tabPane.getTabs().add(new Tab("Estudiantes", estudianteBox));

        // ----- TAB CREAR PROFESOR -----
        VBox profesorBox = new VBox(10);
        profesorBox.setPadding(new Insets(10));
        TextField txtNombreProf = new TextField();
        txtNombreProf.setPromptText("Nombre del profesor");
        Button btnAddProf = new Button("Agregar Profesor");
        TextArea txtProfList = new TextArea();
        txtProfList.setEditable(false);

        btnAddProf.setOnAction(e -> {
            Profesor nuevo = new Profesor(txtNombreProf.getText());
            facade.agregarProfesor(nuevo);
            txtNombreProf.clear();
            actualizarProfesores(txtProfList);
        });

        profesorBox.getChildren().addAll(txtNombreProf, btnAddProf, txtProfList);
        tabPane.getTabs().add(new Tab("Profesores", profesorBox));

        // ----- TAB CREAR CURSO -----
        VBox cursoBox = new VBox(10);
        cursoBox.setPadding(new Insets(10));
        TextField txtNombreCurso = new TextField();
        txtNombreCurso.setPromptText("Nombre del curso");
        TextField txtIdProfesor = new TextField();
        txtIdProfesor.setPromptText("ID del profesor");
        Button btnAddCurso = new Button("Agregar Curso");
        TextArea txtCursoList = new TextArea();
        txtCursoList.setEditable(false);

        btnAddCurso.setOnAction(e -> {
            try {
                int idProf = Integer.parseInt(txtIdProfesor.getText());
                Profesor profesor = facade.obtenerProfesorPorId(idProf);
                if (profesor != null) {
                    Curso nuevo = new Curso(txtNombreCurso.getText(), profesor);
                    facade.agregarCurso(nuevo);
                    txtNombreCurso.clear();
                    txtIdProfesor.clear();
                    actualizarCursos(txtCursoList);
                } else {
                    txtCursoList.setText("⚠ Profesor no encontrado con ID " + idProf);
                }
            } catch (NumberFormatException ex) {
                txtCursoList.setText("⚠ ID Profesor debe ser numérico");
            }
        });

        cursoBox.getChildren().addAll(txtNombreCurso, txtIdProfesor, btnAddCurso, txtCursoList);
        tabPane.getTabs().add(new Tab("Cursos", cursoBox));

        // ----- TAB ASIGNAR ESTUDIANTES -----
        VBox asignarBox = new VBox(10);
        asignarBox.setPadding(new Insets(10));

        ComboBox<Curso> comboCurso = new ComboBox<>(FXCollections.observableArrayList(facade.listarCursos()));
        ComboBox<Estudiante> comboEstudiante = new ComboBox<>(FXCollections.observableArrayList(facade.listarEstudiantes()));

        TextField txtNota = new TextField();
        txtNota.setPromptText("Nota del estudiante (ej: 4.5)");

        Button btnAsignar = new Button("Asignar Estudiante con Nota");
        Label lblAsignar = new Label();

        btnAsignar.setOnAction(e -> {
            Curso curso = comboCurso.getValue();
            Estudiante est = comboEstudiante.getValue();
            try {
                double nota = Double.parseDouble(txtNota.getText());
                if (curso != null && est != null) {
                    facade.asignarEstudianteACurso(curso, est, nota);
                    lblAsignar.setText("Asignado " + est.getNombre() +
                            " con nota " + nota + " al curso " + curso.getNombre());
                    txtNota.clear();
                }
            } catch (NumberFormatException ex) {
                lblAsignar.setText("⚠ La nota debe ser un número");
            }
        });

        asignarBox.getChildren().addAll(
                new Label("Curso"), comboCurso,
                new Label("Estudiante"), comboEstudiante,
                txtNota, btnAsignar, lblAsignar
        );
        tabPane.getTabs().add(new Tab("Asignar Estudiantes", asignarBox));

        // ----- ESCENA PRINCIPAL -----
        Scene scene = new Scene(tabPane, 600, 400);
        primaryStage.setTitle("School Platform");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Inicializamos listas
        actualizarEstudiantes(txtEstList);
        actualizarProfesores(txtProfList);
        actualizarCursos(txtCursoList);
    }

    private void actualizarEstudiantes(TextArea area) {
        StringBuilder sb = new StringBuilder();
        for (Estudiante e : facade.listarEstudiantes()) {
            sb.append("ID: ").append(e.getId())
              .append(" | Nombre: ").append(e.getNombre())
              .append("\n");
        }
        area.setText(sb.toString());
    }

    private void actualizarProfesores(TextArea area) {
        StringBuilder sb = new StringBuilder();
        for (Profesor p : facade.listarProfesores()) {
            sb.append("ID: ").append(p.getId())
              .append(" | Nombre: ").append(p.getNombre())
              .append("\n");
        }
        area.setText(sb.toString());
    }

    private void actualizarCursos(TextArea area) {
        StringBuilder sb = new StringBuilder();
        for (Curso c : facade.listarCursos()) {
            sb.append("ID: ").append(c.getId())
              .append(" | Nombre: ").append(c.getNombre())
              .append(" | Profesor: ").append(c.getProfesor().getNombre())
              .append("\n");
        }
        area.setText(sb.toString());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
