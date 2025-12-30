package com.example.miniprojetgestionacademique.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import com.example.miniprojetgestionacademique.dao.impCours;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.miniprojetgestionacademique.dao.impFiliere;

import com.example.miniprojetgestionacademique.model.cours;
import com.example.miniprojetgestionacademique.model.filiere;

public class FiliereController {

    @FXML
    private TableView<filiere> tableFiliere;

    @FXML
    private TableColumn<filiere, Integer> colId;

    @FXML
    private TableColumn<filiere, String> colNom;

    @FXML
    private TableColumn<filiere, Integer> colCode;
    @FXML
    private TableColumn<filiere, String> colDescription;

    @FXML
    private TableColumn<filiere, Void> colAction;

    @FXML
    private TextField idField;
    @FXML
    private TextField NomField;
    @FXML
    private TextField CodeField;
    @FXML
    private TextField DesField;
    @FXML
    private TextField filiereIdField;
    @FXML
    private ListView<Integer> coursListView;


    private impFiliere filiereService = new impFiliere();

    private filiere selectedFiliere = new filiere();

   private Integer selectedCoursId;


    @FXML
    public void initialize() {
        // Lier colonnes ↔ attributs de la classe Filiere
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colCode.setCellValueFactory(new PropertyValueFactory<>("code"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        
        colAction.setCellFactory(param -> new TableCell<>() {

        private final Button btn = new Button("Delete");

        {
            btn.setStyle("""
                -fx-background-color: red;
                -fx-text-fill: white;
                -fx-font-weight: bold;
                -fx-background-radius: 20;
                -fx-cursor: hand;
            """);

            btn.setOnAction(event -> {
                filiere f = getTableView().getItems().get(getIndex());
                deleteFiliere(f.getId());
            });
        }
        
        ObservableList<String> data = FXCollections.observableArrayList();
        @Override
        protected void updateItem(Void item, boolean empty) {
            super.updateItem(item, empty);
            setGraphic(empty ? null : btn);
        }
    });
    tableFiliere.getSelectionModel()
        .selectedItemProperty()
        .addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                selectedFiliere = newSel;
                NomField.setText(newSel.getNom());
                CodeField.setText(String.valueOf(newSel.getCode()));
                DesField.setText(newSel.getDescription());
            }
        });
coursListView.getSelectionModel()
        .selectedItemProperty()
        .addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                 selectedCoursId= newSel;
                 System.out.println("Cours sélectionné ID = " + newSel);
            }
        });
        try {
            List<filiere> filieres = filiereService.getAll();
            ObservableList<filiere> data =
                    FXCollections.observableArrayList(filieres);
            tableFiliere.setItems(data);
             impCours object = new impCours();
             List<cours> list = object.getAll();
             ObservableList<Integer> data2 = FXCollections.observableArrayList();
             
            for(cours c : list){
                data2.add(c.getId());
            }
            coursListView.setItems(data2);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
    @FXML
    public void searchById() {
    try {
        Integer id = Integer.parseInt(idField.getText());

        filiere f = filiereService.getById(id);

        if (f != null) {
            ObservableList<filiere> data =
                    FXCollections.observableArrayList(f);
            tableFiliere.setItems(data);
        } else {
            tableFiliere.getItems().clear();
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
   }

   @FXML
public void createFil() {
    try {
        String nom = NomField.getText();
        Integer code = Integer.parseInt(CodeField.getText());
        String description = DesField.getText();

        filiere f = new filiere();
        f.setNom(nom);
        f.setCode(code);
        f.setDescription(description);

        filiereService.create(f);

        System.out.println("Filière créée avec succès");

    } catch (NumberFormatException e) {
        System.out.println("Code invalide (doit être un nombre)");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
private void deleteFiliere(Integer id) {
    try {
        filiereService.delete(id);
        tableFiliere.getItems().removeIf(f -> f.getId().equals(id));
        System.out.println("Filière supprimée avec succès");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
@FXML
public void updateFil() {
    if (selectedFiliere == null) {
        System.out.println("Veuillez sélectionner une filière");
        return;
    }

    try {
        selectedFiliere.setNom(NomField.getText());
        selectedFiliere.setCode(Integer.parseInt(CodeField.getText()));
        selectedFiliere.setDescription(DesField.getText());

        filiereService.update(selectedFiliere);

        System.out.println("Filière modifiée avec succès");

        // Rafraîchir la table
        tableFiliere.refresh();

    } catch (Exception e) {
        e.printStackTrace();
    }
}


@FXML
public void affecterCours(){
    Integer id_fil = Integer.parseInt(filiereIdField.getText());
   
    try {
        
        

        filiereService.implementation_cours_fil(id_fil,selectedCoursId);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
alert.setTitle("Succès");
alert.setHeaderText(null);
alert.setContentText("Cours affecté à la filière avec succès");
alert.show();


    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}
