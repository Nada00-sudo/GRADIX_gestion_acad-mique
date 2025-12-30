package com.example.miniprojetgestionacademique.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.List;

import com.example.miniprojetgestionacademique.dao.impCours;
import com.example.miniprojetgestionacademique.model.cours;

public class CoursController {

    // ===== TABLE =====
    @FXML
    private TableView<cours> tableCours;

    @FXML
    private TableColumn<cours, Integer> colId;

    @FXML
    private TableColumn<cours, Integer> colCode;

    @FXML
    private TableColumn<cours, String> colIntitule;

    @FXML
    private TableColumn<cours, Void> colAction;

    // ===== FORM =====
    @FXML
    private TextField idField;

    @FXML
    private TextField codeField;

    @FXML
    private TextField intituleField;

   private impCours coursService;


    private cours selectedCours = null;

    // ===== INITIALISATION =====
    @FXML
    public void initialize() {
       try {
        coursService = new impCours();
    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("Erreur connexion DB (Cours)");
        return;
    }
        // Liaison colonnes ↔ attributs Cours
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCode.setCellValueFactory(new PropertyValueFactory<>("code"));
        colIntitule.setCellValueFactory(new PropertyValueFactory<>("intitule"));

        // Bouton DELETE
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
                    cours c = getTableView().getItems().get(getIndex());
                    deleteCours(c.getId());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        // Sélection ligne → formulaire
        tableCours.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldSel, newSel) -> {
                    if (newSel != null) {
                        selectedCours = newSel;
                        codeField.setText(String.valueOf(newSel.getCode()));
                        intituleField.setText(newSel.getIntitule());
                    }
                });

        // Charger les données
        loadCours();
    }

    // ===== LOAD =====
    private void loadCours() {
        try {
            List<cours> coursList = coursService.getAll();
            ObservableList<cours> data = FXCollections.observableArrayList(coursList);
            tableCours.setItems(data);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===== SEARCH =====
    @FXML
    public void searchById() {
        try {
            Integer id = Integer.parseInt(idField.getText());
            cours c = coursService.getById(id);

            if (c != null) {
                tableCours.setItems(FXCollections.observableArrayList(c));
            } else {
                tableCours.getItems().clear();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== CREATE =====
    @FXML
    public void createCours() {
        try {
            cours c = new cours();
            c.setCode(Integer.parseInt(codeField.getText()));
            c.setIntitule(intituleField.getText());

            coursService.create(c);

            loadCours();
            clearForm();

            System.out.println("Cours créé avec succès");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== UPDATE =====
    @FXML
    public void updateCours() {
        if (selectedCours == null) {
            System.out.println("Veuillez sélectionner un cours");
            return;
        }

        try {
            selectedCours.setCode(Integer.parseInt(codeField.getText()));
            selectedCours.setIntitule(intituleField.getText());

            coursService.update(selectedCours);

            tableCours.refresh();
            clearForm();

            System.out.println("Cours modifié avec succès");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== DELETE =====
    private void deleteCours(Integer id) {
        try {
            coursService.delete(id);
            tableCours.getItems().removeIf(c -> c.getId() == id);
            System.out.println("Cours supprimé avec succès");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===== CLEAR FORM =====
    private void clearForm() {
        codeField.clear();
        intituleField.clear();
        selectedCours = null;
    }
}
