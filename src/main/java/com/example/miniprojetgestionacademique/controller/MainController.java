package com.example.miniprojetgestionacademique.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.Node;

import java.io.IOException;

public class MainController {

    @FXML
    private BorderPane root;

    @FXML private VBox centerContent;

@FXML
public void openFiliere() {
    try {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/com/example/miniprojetgestionacademique/filiere.fxml")
        );

        Node view = loader.load();   // ← cast explicite
        centerContent.getChildren().setAll(view);

    } catch (IOException e) {
        e.printStackTrace();
    }
}


    
    @FXML
    public void openEleve() {
        
        try {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/com/example/miniprojetgestionacademique/eleve.fxml")
        );

        Node view = loader.load();   // ← cast explicite
        centerContent.getChildren().setAll(view);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    @FXML
    public void openCours() {
        
        try {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/com/example/miniprojetgestionacademique/cours.fxml")
        );

        Node view = loader.load();   // ← cast explicite
        centerContent.getChildren().setAll(view);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
    
    @FXML
    public void openDossier() {
        
        try {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/com/example/miniprojetgestionacademique/dossier.fxml")
        );

        Node view = loader.load();   // ← cast explicite
        centerContent.getChildren().setAll(view);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
}
